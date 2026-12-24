package com.example.data.network

import com.example.BuildConfig
import com.squareup.moshi.Moshi
import com.squareup.moshi.kotlin.reflect.KotlinJsonAdapterFactory
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import okhttp3.OkHttpClient
import okhttp3.logging.HttpLoggingInterceptor
import retrofit2.Retrofit
import retrofit2.converter.moshi.MoshiConverterFactory
import java.io.IOException
import java.text.NumberFormat
import java.util.Locale
import java.util.concurrent.TimeUnit

sealed interface TheirStackResult {
    data class Success(
        val jobs: List<LiveJobListing>,
        val creditsRemaining: Int?,
    ) : TheirStackResult

    data object MissingApiKey : TheirStackResult

    data class Error(val kind: TheirStackErrorKind) : TheirStackResult
}

enum class TheirStackErrorKind {
    AUTH,
    CREDITS,
    RATE_LIMIT,
    NETWORK,
    SERVER,
}

class TheirStackRepository(
    private val apiKeyProvider: () -> String = { BuildConfig.THEIRSTACK_API_KEY },
) {
    private val moshi: Moshi = Moshi.Builder()
        .addLast(KotlinJsonAdapterFactory())
        .build()

    private val okHttpClient: OkHttpClient = OkHttpClient.Builder()
        .connectTimeout(15, TimeUnit.SECONDS)
        .readTimeout(25, TimeUnit.SECONDS)
        .writeTimeout(15, TimeUnit.SECONDS)
        .apply {
            if (BuildConfig.DEBUG) {
                val logger = HttpLoggingInterceptor().apply {
                    level = HttpLoggingInterceptor.Level.BASIC
                    redactHeader("Authorization")
                }
                addInterceptor(logger)
            }
        }
        .build()

    private val service: TheirStackApiService = Retrofit.Builder()
        .baseUrl("https://api.theirstack.com/")
        .client(okHttpClient)
        .addConverterFactory(MoshiConverterFactory.create(moshi))
        .build()
        .create(TheirStackApiService::class.java)

    fun isConfigured(): Boolean {
        val key = apiKeyProvider().trim()
        return key.isNotEmpty() && key != PLACEHOLDER_KEY
    }

    suspend fun searchJobs(
        query: String,
        location: String,
        remoteOnly: Boolean,
        limit: Int = 10,
    ): TheirStackResult = withContext(Dispatchers.IO) {
        val apiKey = apiKeyProvider().trim()
        if (apiKey.isEmpty() || apiKey == PLACEHOLDER_KEY) {
            return@withContext TheirStackResult.MissingApiKey
        }

        val cleanQuery = query.trim()
        val cleanLocation = location.trim()
        val request = TheirStackJobSearchRequest(
            page = 0,
            limit = limit.coerceIn(1, 25),
            postedAtMaxAgeDays = 30,
            jobCountryCodeOr = listOf("US"),
            jobTitleOr = cleanQuery.takeIf { it.isNotEmpty() }?.let { listOf(it) },
            jobLocationPatternOr = if (!remoteOnly && cleanLocation.isNotEmpty()) {
                listOf(cleanLocation)
            } else {
                null
            },
            remote = if (remoteOnly) true else null,
            includeTotalResults = false,
        )

        try {
            val response = service.searchJobs(
                authorization = "Bearer $apiKey",
                request = request,
            )

            if (!response.isSuccessful) {
                return@withContext when (response.code()) {
                    401, 403 -> TheirStackResult.Error(TheirStackErrorKind.AUTH)
                    402 -> TheirStackResult.Error(TheirStackErrorKind.CREDITS)
                    429 -> TheirStackResult.Error(TheirStackErrorKind.RATE_LIMIT)
                    else -> TheirStackResult.Error(TheirStackErrorKind.SERVER)
                }
            }

            val creditsRemaining = response.headers()["X-Credits-Remaining"]?.toIntOrNull()
            val listings = response.body()?.data.orEmpty().mapIndexed { index, dto ->
                dto.toLiveJobListing(fallbackId = "${index}_${dto.jobTitle.orEmpty()}")
            }
            TheirStackResult.Success(
                jobs = listings,
                creditsRemaining = creditsRemaining,
            )
        } catch (_: IOException) {
            TheirStackResult.Error(TheirStackErrorKind.NETWORK)
        } catch (_: Exception) {
            TheirStackResult.Error(TheirStackErrorKind.SERVER)
        }
    }

    private fun TheirStackJobDto.toLiveJobListing(fallbackId: String): LiveJobListing {
        val companyNameValue = companyObject?.name?.takeIf { it.isNotBlank() }
            ?: company?.takeIf { it.isNotBlank() }
            ?: "Unknown Employer"
        val loc = shortLocation?.takeIf { it.isNotBlank() }
            ?: location?.takeIf { it.isNotBlank() }
            ?: if (remote == true) "Remote (US)" else "United States"

        val formattedSalary = salaryString?.takeIf { it.isNotBlank() }
            ?: formatSalaryRange(minAnnualSalaryUsd, maxAnnualSalaryUsd)

        val candidateUrl = finalUrl?.takeIf { it.isNotBlank() } ?: url?.takeIf { it.isNotBlank() }
        val safeUrl = candidateUrl?.takeIf {
            it.startsWith("https://", ignoreCase = true) ||
                it.startsWith("http://", ignoreCase = true)
        }

        return LiveJobListing(
            id = id?.toString() ?: fallbackId,
            title = jobTitle?.takeIf { it.isNotBlank() } ?: "Untitled Role",
            companyName = companyNameValue,
            companyDomain = companyObject?.domain ?: companyDomain,
            industry = companyObject?.industry,
            location = loc,
            isRemote = remote == true,
            salaryDisplay = formattedSalary,
            datePosted = datePosted?.take(10),
            seniority = seniority?.replaceFirstChar { it.uppercase(Locale.US) },
            skills = technologySlugs.orEmpty().take(5),
            postingUrl = safeUrl,
        )
    }

    private fun formatSalaryRange(minUsd: Double?, maxUsd: Double?): String? {
        if (minUsd == null && maxUsd == null) return null
        val formatter = NumberFormat.getCurrencyInstance(Locale.US).apply {
            maximumFractionDigits = 0
        }
        return when {
            minUsd != null && maxUsd != null -> "${formatter.format(minUsd)} - ${formatter.format(maxUsd)}/yr"
            minUsd != null -> "${formatter.format(minUsd)}+/yr"
            maxUsd != null -> "Up to ${formatter.format(maxUsd)}/yr"
            else -> null
        }
    }

    companion object {
        const val PLACEHOLDER_KEY = "MY_THEIRSTACK_API_KEY"
    }
}

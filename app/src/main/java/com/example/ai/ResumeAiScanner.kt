package com.example.ai

import android.util.Log
import com.example.data.CareerCatalog
import com.example.model.CareerPath
import com.example.model.RecommendedCareer
import com.example.model.RecommendedField
import com.example.model.ResumeScanResult
import com.google.firebase.Firebase
import com.google.firebase.ai.GenerativeModel
import com.google.firebase.ai.ai
import com.google.firebase.ai.type.QuotaExceededException
import com.google.firebase.ai.type.RequestTimeoutException
import com.google.firebase.ai.type.Schema
import com.google.firebase.ai.type.ServerException
import com.google.firebase.ai.type.ThinkingLevel
import com.google.firebase.ai.type.content
import com.google.firebase.ai.type.generationConfig
import com.google.firebase.ai.type.thinkingConfig
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.TimeoutCancellationException
import kotlinx.coroutines.currentCoroutineContext
import kotlinx.coroutines.ensureActive
import kotlinx.coroutines.withContext
import kotlinx.coroutines.withTimeout
import org.json.JSONArray
import org.json.JSONObject
import org.xmlpull.v1.XmlPullParser
import org.xmlpull.v1.XmlPullParserFactory
import java.io.ByteArrayInputStream
import java.io.File
import java.io.InputStreamReader
import java.util.Locale
import java.util.zip.ZipInputStream

private const val TAG = "ResumeAiScanner"
private const val PRIMARY_TIMEOUT_MS = 25_000L
private const val FALLBACK_TIMEOUT_MS = 35_000L
private const val MAX_INLINE_BYTES = 15 * 1024 * 1024

private val TRANSIENT_HTTP_STATUS_REGEX = Regex("\\b(?:429|503|504)\\b")
private val NON_TRANSIENT_HTTP_STATUS_REGEX = Regex("\\b(?:400|401|403)\\b")
private val TRANSIENT_SERVER_ERROR_PHRASES = listOf(
    "unavailable",
    "overloaded",
    "high demand",
    "resource exhausted",
    "resource_exhausted",
    "quota",
    "rate limit",
    "too many requests",
    "deadline exceeded",
)

sealed interface ResumeScanOutcome {
    data class Success(val result: ResumeScanResult) : ResumeScanOutcome
    data class Failure(val message: String) : ResumeScanOutcome
}

class ResumeAiScanner {

    private val resumeScanSchema = Schema.obj(
        properties = mapOf(
            "summary" to Schema.string(
                description = "A concise 1-2 sentence summary of the candidate's strengths and background"
            ),
            "experienceLevel" to Schema.enumeration(
                values = listOf("Student / Starter", "Entry-Level", "Mid-Level", "Senior / Lead"),
                description = "Estimated experience level based on the resume"
            ),
            "detectedSkills" to Schema.array(
                items = Schema.string(),
                description = "Up to 15 concrete hard and soft skills found in the resume"
            ),
            "recommendedFields" to Schema.array(
                items = Schema.obj(
                    properties = mapOf(
                        "fieldName" to Schema.string(
                            description = "Exact career field name from the provided catalog"
                        ),
                        "matchPercent" to Schema.integer(
                            description = "Fit score from 0 to 100"
                        ),
                        "reason" to Schema.string(
                            description = "Short explanation connecting resume skills to this field"
                        ),
                    )
                ),
                description = "Top 4 best-fitting career fields sorted from highest to lowest matchPercent"
            ),
            "recommendedCareers" to Schema.array(
                items = Schema.obj(
                    properties = mapOf(
                        "careerId" to Schema.string(
                            description = "Exact career id from the provided catalog list"
                        ),
                        "matchPercent" to Schema.integer(
                            description = "Fit score from 0 to 100"
                        ),
                        "reason" to Schema.string(
                            description = "One concise sentence explaining why this role fits the candidate"
                        ),
                        "matchedSkills" to Schema.array(
                            items = Schema.string(),
                            description = "Skills from the resume that directly apply to this role"
                        ),
                        "skillsToBuild" to Schema.array(
                            items = Schema.string(),
                            description = "1 to 3 key skills or certifications that would unlock or strengthen this role"
                        ),
                    )
                ),
                description = "Top 6 best-fitting career paths from the catalog sorted highest to lowest matchPercent"
            ),
        )
    )

    private val systemInstructionContent = content {
        text(
            "You are a practical career advisor inside PathFind. Analyze the attached resume " +
                "to extract real, evidence-backed skills and recommend the best-matching career " +
                "fields and specific career paths strictly from the provided age-eligible catalog. " +
                "Use exact careerId and fieldName values from the catalog. Be encouraging, specific, " +
                "and realistic about transferable skills."
        )
    }

    private fun buildGenerationConfig(level: ThinkingLevel) = generationConfig {
        responseMimeType = "application/json"
        responseSchema = resumeScanSchema
        maxOutputTokens = 8192
        thinkingConfig = thinkingConfig {
            thinkingLevel = level
        }
    }

    private val primaryModel by lazy {
        Firebase.ai.generativeModel(
            modelName = "gemini-4-hydrogen",
            generationConfig = buildGenerationConfig(ThinkingLevel.LOW),
            systemInstruction = systemInstructionContent,
        )
    }

    private val fallbackModel by lazy {
        Firebase.ai.generativeModel(
            modelName = "gemini-3.5-flash-lite",
            generationConfig = buildGenerationConfig(ThinkingLevel.MINIMAL),
            systemInstruction = systemInstructionContent,
        )
    }

    suspend fun scanResume(
        filePath: String,
        fileName: String,
        mimeType: String,
        userAge: Int,
    ): ResumeScanOutcome = withContext(Dispatchers.IO) {
        val file = File(filePath)
        if (!file.exists() || file.length() == 0L) {
            return@withContext ResumeScanOutcome.Failure("Resume file could not be read.")
        }
        if (file.length() > MAX_INLINE_BYTES) {
            return@withContext ResumeScanOutcome.Failure("Resume file is too large to scan (max 15 MB).")
        }

        val eligibleCareers = CareerCatalog.careers.filter { userAge >= it.minAge }
        if (eligibleCareers.isEmpty()) {
            return@withContext ResumeScanOutcome.Failure(
                "No job paths unlocked for your age bracket yet—explore free learning resources first."
            )
        }

        val catalogSummary = buildCatalogPromptBlock(eligibleCareers)
        val instructionPrompt =
            "Scan this resume for skills and experience. Then rank the top 4 career fields and " +
                "top 6 career paths from the age-eligible PathFind catalog below.\n\n" +
                "CATALOG (id | field | title | barrier):\n$catalogSummary"

        val ext = fileName.substringAfterLast('.', "").lowercase(Locale.US)
        val isPdf = mimeType.equals("application/pdf", ignoreCase = true) || ext == "pdf"
        val isDocx = mimeType.contains("wordprocessingml", ignoreCase = true) || ext == "docx"

        val inputContent = try {
            if (isPdf) {
                val bytes = file.readBytes()
                content {
                    inlineData(bytes = bytes, mimeType = "application/pdf")
                    text(instructionPrompt)
                }
            } else if (isDocx) {
                val extracted = extractTextFromDocx(file.readBytes())
                if (extracted.isBlank()) {
                    return@withContext ResumeScanOutcome.Failure(
                        "Could not extract readable text from this DOCX file. Try saving it as PDF."
                    )
                }
                content {
                    text("RESUME CONTENT ($fileName):\n${extracted.take(28_000)}\n\n$instructionPrompt")
                }
            } else {
                val textBody = extractReadableText(file.readBytes())
                if (textBody.isBlank()) {
                    return@withContext ResumeScanOutcome.Failure(
                        "Could not read text from this file format. Please upload a PDF, DOCX, or TXT resume."
                    )
                }
                content {
                    text("RESUME CONTENT ($fileName):\n${textBody.take(28_000)}\n\n$instructionPrompt")
                }
            }
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            Log.e(TAG, "Failed preparing resume content for scan", e)
            return@withContext ResumeScanOutcome.Failure(
                e.localizedMessage ?: "Failed to read resume file."
            )
        }

        try {
            val jsonString = runWithFallback { model ->
                val buffer = StringBuilder()
                model.generateContentStream(inputContent).collect { chunk ->
                    val delta = chunk.text
                    if (!delta.isNullOrEmpty()) {
                        buffer.append(delta)
                    }
                }
                buffer.toString()
            }

            if (jsonString.isBlank()) {
                return@withContext ResumeScanOutcome.Failure("AI returned an empty analysis. Please try again.")
            }

            val parsed = parseScanJson(jsonString, eligibleCareers)
            ResumeScanOutcome.Success(parsed)
        } catch (e: TimeoutCancellationException) {
            Log.e(TAG, "Resume scan timed out after fallback attempt", e)
            ResumeScanOutcome.Failure("Resume scan timed out. Please try again.")
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            Log.e(TAG, "Resume scan failed", e)
            val rawMessage = e.localizedMessage ?: "Failed to analyze resume. Please try again."
            val displayMessage = if (rawMessage.contains("app check", ignoreCase = true)) {
                "$rawMessage\nPlease reinstall the latest PathFind APK, make sure Google Play services is up to date, and tap Retry Scan."
            } else {
                rawMessage
            }
            ResumeScanOutcome.Failure(displayMessage)
        }
    }

    private fun buildCatalogPromptBlock(careers: List<CareerPath>): String =
        careers.joinToString(separator = "\n") { c ->
            "${c.id} | ${c.field} | ${c.title} | ${c.barrier}"
        }

    private fun parseScanJson(
        rawJson: String,
        eligibleCareers: List<CareerPath>,
    ): ResumeScanResult {
        val byId = eligibleCareers.associateBy { it.id }
        val allowedFields = eligibleCareers.map { it.field }.toSet()
        val root = JSONObject(rawJson)

        val skillsArr = root.optJSONArray("detectedSkills") ?: JSONArray()
        val detectedSkills = (0 until skillsArr.length())
            .mapNotNull { idx -> skillsArr.optString(idx).trim().takeIf { it.isNotEmpty() } }
            .distinct()
            .take(15)

        val fieldsArr = root.optJSONArray("recommendedFields") ?: JSONArray()
        val recommendedFields = (0 until fieldsArr.length())
            .mapNotNull { idx ->
                val obj = fieldsArr.optJSONObject(idx) ?: return@mapNotNull null
                val fieldName = obj.optString("fieldName").trim()
                if (fieldName.isEmpty() || fieldName !in allowedFields) return@mapNotNull null
                RecommendedField(
                    fieldName = fieldName,
                    matchPercent = obj.optInt("matchPercent", 0).coerceIn(0, 100),
                    reason = obj.optString("reason", "").trim(),
                )
            }
            .distinctBy { it.fieldName }
            .sortedByDescending { it.matchPercent }
            .take(4)

        val careersArr = root.optJSONArray("recommendedCareers") ?: JSONArray()
        val recommendedCareers = (0 until careersArr.length())
            .mapNotNull { idx ->
                val obj = careersArr.optJSONObject(idx) ?: return@mapNotNull null
                val careerId = obj.optString("careerId").trim()
                val matchedCatalogItem = byId[careerId] ?: return@mapNotNull null
                val matchedSkillsArr = obj.optJSONArray("matchedSkills") ?: JSONArray()
                val buildSkillsArr = obj.optJSONArray("skillsToBuild") ?: JSONArray()
                RecommendedCareer(
                    careerId = matchedCatalogItem.id,
                    title = matchedCatalogItem.title,
                    field = matchedCatalogItem.field,
                    matchPercent = obj.optInt("matchPercent", 0).coerceIn(0, 100),
                    reason = obj.optString("reason", "").trim(),
                    matchedSkills = (0 until matchedSkillsArr.length())
                        .mapNotNull { j -> matchedSkillsArr.optString(j).trim().takeIf { it.isNotEmpty() } }
                        .take(6),
                    skillsToBuild = (0 until buildSkillsArr.length())
                        .mapNotNull { j -> buildSkillsArr.optString(j).trim().takeIf { it.isNotEmpty() } }
                        .take(3),
                )
            }
            .distinctBy { it.careerId }
            .sortedByDescending { it.matchPercent }
            .take(6)

        return ResumeScanResult(
            summary = root.optString("summary", "").trim(),
            experienceLevel = root.optString("experienceLevel", "Entry-Level").trim(),
            detectedSkills = detectedSkills,
            recommendedFields = recommendedFields,
            recommendedCareers = recommendedCareers,
            scannedAt = System.currentTimeMillis(),
        )
    }

    private fun extractTextFromDocx(bytes: ByteArray): String {
        val sb = StringBuilder()
        ZipInputStream(ByteArrayInputStream(bytes)).use { zis ->
            var entry = zis.nextEntry
            while (entry != null) {
                if (entry.name == "word/document.xml") {
                    val factory = XmlPullParserFactory.newInstance()
                    factory.isNamespaceAware = true
                    val parser = factory.newPullParser()
                    parser.setInput(InputStreamReader(zis, Charsets.UTF_8))
                    var eventType = parser.eventType
                    var insideText = false
                    while (eventType != XmlPullParser.END_DOCUMENT) {
                        when (eventType) {
                            XmlPullParser.START_TAG -> {
                                when (parser.name) {
                                    "t" -> insideText = true
                                    "br", "p" -> sb.append('\n')
                                    "tab" -> sb.append(' ')
                                }
                            }
                            XmlPullParser.TEXT -> {
                                if (insideText) sb.append(parser.text)
                            }
                            XmlPullParser.END_TAG -> {
                                if (parser.name == "t") insideText = false
                            }
                        }
                        eventType = parser.next()
                    }
                    break
                }
                entry = zis.nextEntry
            }
        }
        return sb.toString().replace(Regex("\n{3,}"), "\n\n").trim()
    }

    private fun extractReadableText(bytes: ByteArray): String {
        val raw = String(bytes, Charsets.UTF_8)
        // Filter non-printable control characters so legacy binary files stay clean
        val cleaned = raw.replace(Regex("[\\x00-\\x08\\x0B\\x0C\\x0E-\\x1F\\uFFFD]"), " ")
            .replace(Regex(" {2,}"), " ")
            .trim()
        return cleaned
    }

    private fun isTransientAiFailure(e: Exception): Boolean {
        if (e is RequestTimeoutException || e is QuotaExceededException) {
            return true
        }
        if (e is ServerException) {
            val message = e.message.orEmpty().lowercase(Locale.US)
            if ("app check" in message || NON_TRANSIENT_HTTP_STATUS_REGEX.containsMatchIn(message)) {
                return false
            }
            return TRANSIENT_HTTP_STATUS_REGEX.containsMatchIn(message) ||
                TRANSIENT_SERVER_ERROR_PHRASES.any { phrase -> phrase in message }
        }
        return false
    }

    private suspend fun <T> runWithFallback(
        block: suspend (GenerativeModel) -> T,
    ): T {
        try {
            return withTimeout(PRIMARY_TIMEOUT_MS) { block(primaryModel) }
        } catch (e: TimeoutCancellationException) {
            currentCoroutineContext().ensureActive()
            Log.w(TAG, "Primary model timed out after ${PRIMARY_TIMEOUT_MS}ms; falling back", e)
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            if (!isTransientAiFailure(e)) {
                throw e
            }
            Log.w(TAG, "Primary model hit transient error; falling back", e)
        }
        return withTimeout(FALLBACK_TIMEOUT_MS) { block(fallbackModel) }
    }
}

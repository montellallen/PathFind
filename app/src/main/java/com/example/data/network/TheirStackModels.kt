package com.example.data.network

import com.squareup.moshi.Json

data class TheirStackJobSearchRequest(
    @Json(name = "page") val page: Int = 0,
    @Json(name = "limit") val limit: Int = 10,
    @Json(name = "posted_at_max_age_days") val postedAtMaxAgeDays: Int = 30,
    @Json(name = "job_country_code_or") val jobCountryCodeOr: List<String> = listOf("US"),
    @Json(name = "job_title_or") val jobTitleOr: List<String>? = null,
    @Json(name = "job_location_pattern_or") val jobLocationPatternOr: List<String>? = null,
    @Json(name = "remote") val remote: Boolean? = null,
    @Json(name = "include_total_results") val includeTotalResults: Boolean = false,
)

data class TheirStackJobSearchResponse(
    @Json(name = "data") val data: List<TheirStackJobDto> = emptyList(),
    @Json(name = "total_results") val totalResults: Int? = null,
)

data class TheirStackJobDto(
    @Json(name = "id") val id: Long? = null,
    @Json(name = "job_title") val jobTitle: String? = null,
    @Json(name = "url") val url: String? = null,
    @Json(name = "final_url") val finalUrl: String? = null,
    @Json(name = "date_posted") val datePosted: String? = null,
    @Json(name = "company") val company: String? = null,
    @Json(name = "company_domain") val companyDomain: String? = null,
    @Json(name = "company_object") val companyObject: TheirStackCompanyDto? = null,
    @Json(name = "short_location") val shortLocation: String? = null,
    @Json(name = "location") val location: String? = null,
    @Json(name = "remote") val remote: Boolean? = null,
    @Json(name = "salary_string") val salaryString: String? = null,
    @Json(name = "min_annual_salary_usd") val minAnnualSalaryUsd: Double? = null,
    @Json(name = "max_annual_salary_usd") val maxAnnualSalaryUsd: Double? = null,
    @Json(name = "seniority") val seniority: String? = null,
    @Json(name = "technology_slugs") val technologySlugs: List<String>? = null,
    @Json(name = "description") val description: String? = null,
)

data class TheirStackCompanyDto(
    @Json(name = "name") val name: String? = null,
    @Json(name = "domain") val domain: String? = null,
    @Json(name = "industry") val industry: String? = null,
    @Json(name = "employee_count") val employeeCount: Int? = null,
)

data class LiveJobListing(
    val id: String,
    val title: String,
    val companyName: String,
    val companyDomain: String?,
    val industry: String?,
    val location: String,
    val isRemote: Boolean,
    val salaryDisplay: String?,
    val datePosted: String?,
    val seniority: String?,
    val skills: List<String>,
    val postingUrl: String?,
)

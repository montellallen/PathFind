package com.example.domain

import com.example.model.CareerPath
import com.example.model.ResumeScanResult

enum class SalaryFilter(val label: String) {
    ANY("Any Pay"),
    UNDER_45K("Under $45k"),
    AT_LEAST_45K("$45k+"),
    AT_LEAST_65K("$65k+"),
    AT_LEAST_85K("$85k+"),
    AT_LEAST_100K("$100k+"),
}

enum class CareerSortOption(val label: String) {
    SKILL_RELEVANCE("Relevant to skills"),
    SALARY_LOW_TO_HIGH("Salary: Low to high"),
    SALARY_HIGH_TO_LOW("Salary: High to low"),
}

data class SalaryBounds(
    val minAnnual: Int,
    val maxAnnual: Int,
) {
    val midpointAnnual: Int
        get() = (minAnnual + maxAnnual) / 2
}

object CareerFilterSort {
    private val SALARY_K_REGEX = Regex("\\$(\\d+(?:\\.\\d+)?)\\s*k", RegexOption.IGNORE_CASE)

    fun parseSalaryBounds(salaryRange: String): SalaryBounds {
        val values = SALARY_K_REGEX.findAll(salaryRange)
            .mapNotNull { match -> match.groupValues.getOrNull(1)?.toDoubleOrNull() }
            .map { (it * 1000).toInt() }
            .toList()
        return when {
            values.size >= 2 -> SalaryBounds(minAnnual = values.min(), maxAnnual = values.max())
            values.size == 1 -> SalaryBounds(minAnnual = values.first(), maxAnnual = values.first())
            else -> SalaryBounds(minAnnual = 0, maxAnnual = 0)
        }
    }

    fun matchesSalaryFilter(career: CareerPath, filter: SalaryFilter): Boolean {
        if (filter == SalaryFilter.ANY) return true
        val bounds = parseSalaryBounds(career.salaryRange)
        return when (filter) {
            SalaryFilter.ANY -> true
            SalaryFilter.UNDER_45K -> bounds.minAnnual < 45_000
            SalaryFilter.AT_LEAST_45K -> bounds.maxAnnual >= 45_000
            SalaryFilter.AT_LEAST_65K -> bounds.maxAnnual >= 65_000
            SalaryFilter.AT_LEAST_85K -> bounds.maxAnnual >= 85_000
            SalaryFilter.AT_LEAST_100K -> bounds.maxAnnual >= 100_000
        }
    }

    fun sortCareers(
        careers: List<CareerPath>,
        sortOption: CareerSortOption,
        scanResult: ResumeScanResult?,
    ): List<CareerPath> {
        return when (sortOption) {
            CareerSortOption.SALARY_LOW_TO_HIGH -> {
                careers.sortedWith(
                    compareBy<CareerPath> { parseSalaryBounds(it.salaryRange).midpointAnnual }
                        .thenBy { parseSalaryBounds(it.salaryRange).minAnnual }
                        .thenBy { it.title }
                )
            }
            CareerSortOption.SALARY_HIGH_TO_LOW -> {
                careers.sortedWith(
                    compareByDescending<CareerPath> { parseSalaryBounds(it.salaryRange).midpointAnnual }
                        .thenByDescending { parseSalaryBounds(it.salaryRange).maxAnnual }
                        .thenBy { it.title }
                )
            }
            CareerSortOption.SKILL_RELEVANCE -> {
                if (scanResult == null) {
                    careers
                } else {
                    val careerScoreById = scanResult.recommendedCareers
                        .associate { it.careerId to it.matchPercent }
                    val fieldScoreByName = scanResult.recommendedFields
                        .associate { it.fieldName to it.matchPercent }
                    careers.sortedWith(
                        compareByDescending<CareerPath> { careerScoreById[it.id] ?: -1 }
                            .thenByDescending { fieldScoreByName[it.field] ?: -1 }
                    )
                }
            }
        }
    }
}

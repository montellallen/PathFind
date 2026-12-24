package com.example

import com.example.data.CareerCatalog
import com.example.domain.FloridaLaborRules
import com.example.domain.LaborRuleSeverity
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Test
import java.util.Calendar

class FloridaLaborRulesTest {

    @Test
    fun calculateAge_handlesBirthdayBoundary() {
        val ref = Calendar.getInstance().apply {
            clear()
            set(2026, Calendar.DECEMBER, 16)
        }
        assertEquals(18, FloridaLaborRules.calculateAge(2008, 12, 16, ref))
        assertEquals(17, FloridaLaborRules.calculateAge(2008, 12, 17, ref))
    }

    @Test
    fun calculateAge_rejectsInvalidDates() {
        val ref = Calendar.getInstance().apply {
            clear()
            set(2026, Calendar.DECEMBER, 16)
        }
        assertNull(FloridaLaborRules.calculateAge(2005, 2, 30, ref))
        assertNull(FloridaLaborRules.calculateAge(2005, 13, 1, ref))
        assertNull(FloridaLaborRules.calculateAge(2025, 1, 1, ref)) // age 1 < 10
    }

    @Test
    fun getLaborRule_matchesFloridaAgeBrackets() {
        assertEquals(LaborRuleSeverity.UNDERAGE, FloridaLaborRules.getLaborRule(13).severity)
        assertEquals(LaborRuleSeverity.MINOR_14_15, FloridaLaborRules.getLaborRule(15).severity)
        assertEquals(LaborRuleSeverity.MINOR_16_17, FloridaLaborRules.getLaborRule(17).severity)
        assertEquals(LaborRuleSeverity.ADULT, FloridaLaborRules.getLaborRule(18).severity)
    }

    @Test
    fun careerAgeGate_filtersByMinAge() {
        val allCareers = CareerCatalog.careers
        val distinctIds = allCareers.map { it.id }.toSet()
        org.junit.Assert.assertEquals("Career IDs must be unique", allCareers.size, distinctIds.size)
        org.junit.Assert.assertTrue("Expected at least 14 career fields", CareerCatalog.allFields.size >= 14)

        val age15Careers = allCareers.filter { 15 >= it.minAge }
        org.junit.Assert.assertTrue(age15Careers.any { it.id == "retail_youth" })

        val age18Careers = allCareers.filter { 18 >= it.minAge }
        org.junit.Assert.assertTrue(age18Careers.size > age15Careers.size)
        org.junit.Assert.assertTrue(age18Careers.none { it.id == "armed_security" || it.id == "cdl_driver" })

        val age21Careers = allCareers.filter { 21 >= it.minAge }
        org.junit.Assert.assertTrue(age21Careers.size > age18Careers.size)
        assertEquals(allCareers.size, age21Careers.size)
    }

    @Test
    fun allCareerPaths_haveCompleteRoadmaps() {
        val allCareers = CareerCatalog.careers
        org.junit.Assert.assertTrue(allCareers.isNotEmpty())
        allCareers.forEach { career ->
            val roadmap = com.example.data.CareerRoadmapRepository.getRoadmap(career)
            org.junit.Assert.assertNotNull("Missing roadmap for ${career.id}", roadmap)
            roadmap!!
            org.junit.Assert.assertTrue("Overview blank for ${career.id}", roadmap.overview.isNotBlank())
            org.junit.Assert.assertTrue("Need barriers for ${career.id}", roadmap.barriers.isNotEmpty())
            org.junit.Assert.assertTrue("Need certs for ${career.id}", roadmap.certifications.isNotEmpty())
            roadmap.certifications.forEach { cert ->
                org.junit.Assert.assertTrue(
                    "Cert '${cert.name}' in ${career.id} needs at least one course",
                    cert.courses.isNotEmpty(),
                )
            }
            org.junit.Assert.assertTrue(
                "Education verdict headline blank for ${career.id}",
                roadmap.educationVerdict.headline.isNotBlank(),
            )
            org.junit.Assert.assertTrue(
                "College option blank for ${career.id}",
                roadmap.educationVerdict.collegeOption.isNotBlank(),
            )
            org.junit.Assert.assertTrue(
                "University option blank for ${career.id}",
                roadmap.educationVerdict.universityOption.isNotBlank(),
            )
        }
    }

    @Test
    fun salaryFilterAndSort_handlesAllCatalogPathsAndModes() {
        val allCareers = CareerCatalog.careers
        // Every path must parse positive salary bounds
        allCareers.forEach { career ->
            val bounds = com.example.domain.CareerFilterSort.parseSalaryBounds(career.salaryRange)
            org.junit.Assert.assertTrue("Invalid min salary for ${career.id}: ${career.salaryRange}", bounds.minAnnual > 0)
            org.junit.Assert.assertTrue("Invalid max salary for ${career.id}: ${career.salaryRange}", bounds.maxAnnual >= bounds.minAnnual)
        }

        val under45k = allCareers.filter {
            com.example.domain.CareerFilterSort.matchesSalaryFilter(it, com.example.domain.SalaryFilter.UNDER_45K)
        }
        val over100k = allCareers.filter {
            com.example.domain.CareerFilterSort.matchesSalaryFilter(it, com.example.domain.SalaryFilter.AT_LEAST_100K)
        }
        org.junit.Assert.assertTrue(under45k.isNotEmpty())
        org.junit.Assert.assertTrue(over100k.isNotEmpty())
        org.junit.Assert.assertTrue(over100k.none { it.id == "retail_youth" })

        val lowToHigh = com.example.domain.CareerFilterSort.sortCareers(
            careers = allCareers,
            sortOption = com.example.domain.CareerSortOption.SALARY_LOW_TO_HIGH,
            scanResult = null,
        )
        val highToLow = com.example.domain.CareerFilterSort.sortCareers(
            careers = allCareers,
            sortOption = com.example.domain.CareerSortOption.SALARY_HIGH_TO_LOW,
            scanResult = null,
        )
        org.junit.Assert.assertTrue(
            com.example.domain.CareerFilterSort.parseSalaryBounds(lowToHigh.first().salaryRange).midpointAnnual <=
                com.example.domain.CareerFilterSort.parseSalaryBounds(lowToHigh.last().salaryRange).midpointAnnual
        )
        org.junit.Assert.assertTrue(
            com.example.domain.CareerFilterSort.parseSalaryBounds(highToLow.first().salaryRange).midpointAnnual >=
                com.example.domain.CareerFilterSort.parseSalaryBounds(highToLow.last().salaryRange).midpointAnnual
        )

        val mockScan = com.example.model.ResumeScanResult(
            summary = "Test",
            experienceLevel = "Entry-Level",
            detectedSkills = listOf("SQL"),
            recommendedFields = listOf(
                com.example.model.RecommendedField(fieldName = "Healthcare", matchPercent = 82, reason = "Fit")
            ),
            recommendedCareers = listOf(
                com.example.model.RecommendedCareer(
                    careerId = "data_analyst",
                    title = "Data Analyst",
                    field = "I.T. & Tech",
                    matchPercent = 95,
                    reason = "SQL match",
                    matchedSkills = listOf("SQL"),
                    skillsToBuild = emptyList(),
                )
            ),
            scannedAt = 1L,
        )
        val bySkills = com.example.domain.CareerFilterSort.sortCareers(
            careers = allCareers,
            sortOption = com.example.domain.CareerSortOption.SKILL_RELEVANCE,
            scanResult = mockScan,
        )
        assertEquals("data_analyst", bySkills.first().id)
        assertEquals("Healthcare", bySkills[1].field)
    }
}

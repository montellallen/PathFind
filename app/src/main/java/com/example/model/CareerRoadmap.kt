package com.example.model

enum class EducationRecommendation {
    TRADE_OR_CERT,
    COMMUNITY_COLLEGE,
    UNIVERSITY,
    EITHER_PATH,
}

data class EntryBarrier(
    val title: String,
    val detail: String,
    val severity: String, // "Low", "Medium", "High"
)

data class CertificationCourse(
    val name: String,
    val provider: String,
    val duration: String,
    val estimatedCost: String,
)

data class CertificationRoadmap(
    val name: String,
    val issuer: String,
    val isRequired: Boolean,
    val estimatedCost: String,
    val timeToEarn: String,
    val courses: List<CertificationCourse>,
)

data class EducationVerdict(
    val recommendation: EducationRecommendation,
    val headline: String,
    val rationale: String,
    val collegeOption: String,
    val universityOption: String,
    val estimatedTime: String,
)

data class CareerRoadmap(
    val careerId: String,
    val overview: String,
    val typicalEntryTimeline: String,
    val barriers: List<EntryBarrier>,
    val certifications: List<CertificationRoadmap>,
    val educationVerdict: EducationVerdict,
)

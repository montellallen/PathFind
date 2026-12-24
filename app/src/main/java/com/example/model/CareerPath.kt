package com.example.model

enum class SurvivabilityTier {
    THRIVING,
    MODERATE,
    BURDENED,
    LOW,
}

data class CareerPath(
    val id: String,
    val field: String,
    val title: String,
    val minAge: Int,
    val salaryRange: String,
    val hourly: String,
    val barrier: String,
    val danger: Int,
    val stress: Int,
    val survivability: String,
    val survivabilityTier: SurvivabilityTier,
    val nextStep: String,
    val localResource: String,
)

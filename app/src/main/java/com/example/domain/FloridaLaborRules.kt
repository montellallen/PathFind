package com.example.domain

import java.util.Calendar

enum class LaborRuleSeverity {
    UNDERAGE,
    MINOR_14_15,
    MINOR_16_17,
    ADULT,
}

data class LaborRuleNotice(
    val badge: String,
    val message: String,
    val severity: LaborRuleSeverity,
)

object FloridaLaborRules {

    fun calculateAge(
        birthYear: Int,
        birthMonth: Int,
        birthDay: Int,
        referenceCalendar: Calendar = Calendar.getInstance(),
    ): Int? {
        if (birthYear < 1900 || birthMonth !in 1..12 || birthDay !in 1..31) {
            return null
        }
        val dob = Calendar.getInstance().apply {
            isLenient = false
            clear()
            set(Calendar.YEAR, birthYear)
            set(Calendar.MONTH, birthMonth - 1)
            set(Calendar.DAY_OF_MONTH, birthDay)
        }
        try {
            // Triggers validation of calendar fields (e.g., rejects Feb 30)
            dob.timeInMillis
        } catch (_: IllegalArgumentException) {
            return null
        }

        if (dob.after(referenceCalendar)) {
            return null
        }

        val todayYear = referenceCalendar.get(Calendar.YEAR)
        val todayMonth = referenceCalendar.get(Calendar.MONTH) + 1
        val todayDay = referenceCalendar.get(Calendar.DAY_OF_MONTH)

        var age = todayYear - birthYear
        if (todayMonth < birthMonth || (todayMonth == birthMonth && todayDay < birthDay)) {
            age -= 1
        }
        return if (age in 10..110) age else null
    }

    fun getLaborRule(age: Int): LaborRuleNotice = when {
        age < 14 -> LaborRuleNotice(
            badge = "Under 14 · Learning Mode",
            message = "Under 14: Too young for most standard jobs. Explore free learning paths!",
            severity = LaborRuleSeverity.UNDERAGE,
        )
        age <= 15 -> LaborRuleNotice(
            badge = "FL Minor Law · Ages 14–15",
            message = "FL Law (14-15): Max 15 hrs/wk during school. Non-hazardous roles only.",
            severity = LaborRuleSeverity.MINOR_14_15,
        )
        age <= 17 -> LaborRuleNotice(
            badge = "FL Minor Law · Ages 16–17",
            message = "FL Law (16-17): Max 30 hrs/wk during school (unless Parental Waiver signed).",
            severity = LaborRuleSeverity.MINOR_16_17,
        )
        else -> LaborRuleNotice(
            badge = if (age < 21) "18+ Adult · Some 21+ Licensure Gates" else "21+ Adult · Full Access",
            message = "18+ Adult: Full-time hours unlocked. All career ladders available.",
            severity = LaborRuleSeverity.ADULT,
        )
    }
}

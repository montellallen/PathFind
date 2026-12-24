package com.example.model

import org.json.JSONArray
import org.json.JSONObject

data class RecommendedField(
    val fieldName: String,
    val matchPercent: Int,
    val reason: String,
)

data class RecommendedCareer(
    val careerId: String,
    val title: String,
    val field: String,
    val matchPercent: Int,
    val reason: String,
    val matchedSkills: List<String>,
    val skillsToBuild: List<String>,
)

data class ResumeScanResult(
    val summary: String,
    val experienceLevel: String,
    val detectedSkills: List<String>,
    val recommendedFields: List<RecommendedField>,
    val recommendedCareers: List<RecommendedCareer>,
    val scannedAt: Long,
) {
    fun matchForCareer(careerId: String): RecommendedCareer? =
        recommendedCareers.firstOrNull { it.careerId == careerId }

    fun toJsonString(): String {
        val root = JSONObject().apply {
            put("summary", summary)
            put("experienceLevel", experienceLevel)
            put("scannedAt", scannedAt)
            put("detectedSkills", JSONArray(detectedSkills))
            put(
                "recommendedFields",
                JSONArray().apply {
                    recommendedFields.forEach { field ->
                        put(
                            JSONObject().apply {
                                put("fieldName", field.fieldName)
                                put("matchPercent", field.matchPercent)
                                put("reason", field.reason)
                            }
                        )
                    }
                }
            )
            put(
                "recommendedCareers",
                JSONArray().apply {
                    recommendedCareers.forEach { career ->
                        put(
                            JSONObject().apply {
                                put("careerId", career.careerId)
                                put("title", career.title)
                                put("field", career.field)
                                put("matchPercent", career.matchPercent)
                                put("reason", career.reason)
                                put("matchedSkills", JSONArray(career.matchedSkills))
                                put("skillsToBuild", JSONArray(career.skillsToBuild))
                            }
                        )
                    }
                }
            )
        }
        return root.toString()
    }

    companion object {
        fun fromJsonString(raw: String): ResumeScanResult? {
            return try {
                val root = JSONObject(raw)
                val skillsArr = root.optJSONArray("detectedSkills") ?: JSONArray()
                val fieldsArr = root.optJSONArray("recommendedFields") ?: JSONArray()
                val careersArr = root.optJSONArray("recommendedCareers") ?: JSONArray()

                val skills = (0 until skillsArr.length()).mapNotNull { i ->
                    skillsArr.optString(i).takeIf { it.isNotBlank() }
                }

                val fields = (0 until fieldsArr.length()).mapNotNull { i ->
                    val obj = fieldsArr.optJSONObject(i) ?: return@mapNotNull null
                    val name = obj.optString("fieldName").takeIf { it.isNotBlank() } ?: return@mapNotNull null
                    RecommendedField(
                        fieldName = name,
                        matchPercent = obj.optInt("matchPercent", 0).coerceIn(0, 100),
                        reason = obj.optString("reason", ""),
                    )
                }

                val careers = (0 until careersArr.length()).mapNotNull { i ->
                    val obj = careersArr.optJSONObject(i) ?: return@mapNotNull null
                    val id = obj.optString("careerId").takeIf { it.isNotBlank() } ?: return@mapNotNull null
                    val title = obj.optString("title").takeIf { it.isNotBlank() } ?: return@mapNotNull null
                    val matchedArr = obj.optJSONArray("matchedSkills") ?: JSONArray()
                    val buildArr = obj.optJSONArray("skillsToBuild") ?: JSONArray()
                    RecommendedCareer(
                        careerId = id,
                        title = title,
                        field = obj.optString("field", ""),
                        matchPercent = obj.optInt("matchPercent", 0).coerceIn(0, 100),
                        reason = obj.optString("reason", ""),
                        matchedSkills = (0 until matchedArr.length()).mapNotNull { j ->
                            matchedArr.optString(j).takeIf { it.isNotBlank() }
                        },
                        skillsToBuild = (0 until buildArr.length()).mapNotNull { j ->
                            buildArr.optString(j).takeIf { it.isNotBlank() }
                        },
                    )
                }

                ResumeScanResult(
                    summary = root.optString("summary", ""),
                    experienceLevel = root.optString("experienceLevel", "Entry-Level"),
                    detectedSkills = skills,
                    recommendedFields = fields,
                    recommendedCareers = careers,
                    scannedAt = root.optLong("scannedAt", 0L),
                )
            } catch (_: Exception) {
                null
            }
        }
    }
}

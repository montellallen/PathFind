package com.example.data

import com.example.model.CareerPath
import com.example.model.CareerRoadmap

object CareerRoadmapRepository {
    private val roadmapsById: Map<String, CareerRoadmap> by lazy {
        (CareerRoadmapsA.entries + CareerRoadmapsB.entries + CareerRoadmapsC.entries)
            .associateBy { it.careerId }
    }

    fun getRoadmap(career: CareerPath): CareerRoadmap? = roadmapsById[career.id]

    fun hasRoadmap(careerId: String): Boolean = roadmapsById.containsKey(careerId)

    val allRoadmaps: Collection<CareerRoadmap>
        get() = roadmapsById.values
}

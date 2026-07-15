package com.project.healthconnect.data.health.domain.model

import java.time.Instant

/** Cumulative metrics for a period, sourced via aggregate() to avoid double-counting. */
data class AggregateSummary(
    val periodStart: Instant,
    val periodEnd: Instant,
    val totalSteps: Long?,
    val totalDistanceMeters: Double?,
    val totalCaloriesBurned: Double?,
    val totalActiveCaloriesBurned: Double?
)

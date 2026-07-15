package com.project.healthconnect.data.health.domain.model

import java.time.Instant

data class HealthMetric(
    val id: String,
    val startTime: Instant,
    val endTime: Instant?,
    val type: MetricType,
    val value: Double,
    val unit: String,
    val source: String?
)

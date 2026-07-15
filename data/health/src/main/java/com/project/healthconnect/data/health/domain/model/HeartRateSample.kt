package com.project.healthconnect.data.health.domain.model

import java.time.Instant

data class HeartRateSample(
    val time: Instant,
    val beatsPerMinute: Long
)

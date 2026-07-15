package com.project.healthconnect.data.health.data.mapper

import androidx.health.connect.client.records.HeartRateRecord
import com.project.healthconnect.data.health.domain.model.HeartRateSample
import java.time.Instant

internal fun List<HeartRateRecord>.toSamples(
    sessionStart: Instant,
    sessionEnd: Instant
): List<HeartRateSample> =
    filter { it.startTime >= sessionStart && it.endTime <= sessionEnd }
        .flatMap { record ->
            record.samples.map { HeartRateSample(it.time, it.beatsPerMinute) }
        }
        .sortedBy { it.time }

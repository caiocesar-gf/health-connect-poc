package com.project.healthconnect.data.health.data.mapper

import androidx.health.connect.client.records.SleepSessionRecord
import com.project.healthconnect.data.health.domain.model.HealthMetric
import com.project.healthconnect.data.health.domain.model.MetricType
import java.time.Duration

internal fun SleepSessionRecord.toDomain(): HealthMetric = HealthMetric(
    id = metadata.id,
    startTime = startTime,
    endTime = endTime,
    type = MetricType.SLEEP_DURATION,
    value = Duration.between(startTime, endTime).toMinutes().toDouble(),
    unit = "minutes",
    source = metadata.dataOrigin.packageName
)

package com.project.healthconnect.data.health.data.mapper

import androidx.health.connect.client.records.BodyFatRecord
import androidx.health.connect.client.records.HeightRecord
import androidx.health.connect.client.records.WeightRecord
import com.project.healthconnect.data.health.domain.model.HealthMetric
import com.project.healthconnect.data.health.domain.model.MetricType

internal fun WeightRecord.toDomain(): HealthMetric = HealthMetric(
    id = metadata.id,
    startTime = time,
    endTime = null,
    type = MetricType.WEIGHT_KG,
    value = weight.inKilograms,
    unit = "kg",
    source = metadata.dataOrigin.packageName
)

internal fun HeightRecord.toDomain(): HealthMetric = HealthMetric(
    id = metadata.id,
    startTime = time,
    endTime = null,
    type = MetricType.HEIGHT_M,
    value = height.inMeters,
    unit = "m",
    source = metadata.dataOrigin.packageName
)

internal fun BodyFatRecord.toDomain(): HealthMetric = HealthMetric(
    id = metadata.id,
    startTime = time,
    endTime = null,
    type = MetricType.BODY_FAT_PERCENTAGE,
    value = percentage.value,
    unit = "%",
    source = metadata.dataOrigin.packageName
)

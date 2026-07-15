package com.project.healthconnect.data.health.domain.usecase

import com.project.healthconnect.data.health.domain.model.DataSource
import com.project.healthconnect.data.health.domain.repository.HealthRepository

class DiscoverSourcesUseCase(private val repository: HealthRepository) {

    suspend operator fun invoke(): List<DataSource> = repository.discoverDataSources()
}

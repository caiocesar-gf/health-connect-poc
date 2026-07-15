package com.project.healthconnect.di

import com.project.healthconnect.ui.HealthViewModel
import org.koin.androidx.viewmodel.dsl.viewModel
import org.koin.dsl.module

val appModule = module {
    viewModel { HealthViewModel(get(), get()) }
}

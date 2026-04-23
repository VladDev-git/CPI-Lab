package com.scalemate.cpilab.di

import androidx.room.Room
import com.scalemate.cpilab.data.AppDatabase
import com.scalemate.cpilab.data.SettingsDataStore
import com.scalemate.cpilab.data.SettingsHolder
import com.scalemate.cpilab.data.repository.CampaignRepositoryImpl
import com.scalemate.cpilab.data.repository.SettingsRepositoryImpl
import com.scalemate.cpilab.domain.repository.CampaignRepository
import com.scalemate.cpilab.domain.repository.SettingsRepository
import com.scalemate.cpilab.viewmodel.AddCampaignViewModel
import com.scalemate.cpilab.viewmodel.AddProgressViewModel
import com.scalemate.cpilab.viewmodel.CampaignDetailsViewModel
import com.scalemate.cpilab.viewmodel.HomeViewModel
import com.scalemate.cpilab.viewmodel.SettingsViewModel
import com.scalemate.cpilab.viewmodel.StatsViewModel
import org.koin.android.ext.koin.androidContext
import org.koin.core.module.dsl.viewModel
import org.koin.dsl.module

val appModule = module {
    single {
        Room.databaseBuilder(
            androidContext(),
            AppDatabase::class.java,
            "cpi_lab_db"
        ).build()
    }

    single { get<AppDatabase>().campaignDao() }
    single { get<AppDatabase>().metricSnapshotDao() }

    single { SettingsDataStore(androidContext()) }

    single<CampaignRepository> {
        CampaignRepositoryImpl(
            campaignDao = get(),
            metricSnapshotDao = get()
        )
    }

    single<SettingsRepository> {
        SettingsRepositoryImpl(get())
    }

    viewModel { SettingsViewModel(get()) }
    viewModel { HomeViewModel(get()) }
    viewModel { AddCampaignViewModel(get()) }
    viewModel { CampaignDetailsViewModel(get()) }
    viewModel { AddProgressViewModel(get()) }
    viewModel { StatsViewModel(get()) }

    single { SettingsHolder(get()) }
}
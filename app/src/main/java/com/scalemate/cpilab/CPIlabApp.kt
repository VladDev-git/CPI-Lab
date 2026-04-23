package com.scalemate.cpilab

import android.app.Application
import com.scalemate.cpilab.di.appModule
import org.koin.android.ext.koin.androidContext
import org.koin.core.context.GlobalContext.startKoin

class CPIlabApp : Application() {
    override fun onCreate() {
        super.onCreate()

        startKoin {
            androidContext(this@CPIlabApp)
            modules(appModule)
        }
    }
}
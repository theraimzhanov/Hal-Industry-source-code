package com.motion.halal.ui.app

import android.app.Application
import com.motion.halal.di.koinModules
import com.motion.halal.ext.Helper.Companion.setLang
import com.motion.halal.utils.networkConnectivityChecker.NetworkConnectivityChecker

import org.koin.android.ext.koin.androidContext
import org.koin.core.context.startKoin


class HalalApp :Application() {
    override fun onCreate() {
        super.onCreate()
        NetworkConnectivityChecker.init(this.applicationContext)
        setLang(this)
        startKoin {
            androidContext(this@HalalApp)
            modules(koinModules)
        }
    }
}
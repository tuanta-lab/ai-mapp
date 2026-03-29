package com.tienthong.app

import android.app.Application
import com.tienthong.app.data.local.AppContainer

class TienThongApp : Application() {
    lateinit var container: AppContainer
        private set

    override fun onCreate() {
        super.onCreate()
        container = AppContainer(this)
    }
}

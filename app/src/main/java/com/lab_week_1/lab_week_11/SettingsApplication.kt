package com.lab_week_1.lab_week_11

import android.app.Application

class SettingsApplication : Application() {
    lateinit var settingsStore: SettingsStore

    override fun onCreate() {
        super.onCreate()
        settingsStore = SettingsStore(this)
    }
}

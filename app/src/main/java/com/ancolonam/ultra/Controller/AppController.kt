package com.ancolonam.ultra.Controller

import android.app.Application
import android.content.Context
import com.ancolonam.ultra.Helpe.LocaleHelper
import com.ancolonam.ultra.Preference.AppPreferences

class AppController : Application() {

    override fun onCreate() {
        super.onCreate()
        AppPreferences.init(this)
    }

    override fun attachBaseContext(base: Context) {
        super.attachBaseContext(LocaleHelper.applySavedLocale(base))
    }
}
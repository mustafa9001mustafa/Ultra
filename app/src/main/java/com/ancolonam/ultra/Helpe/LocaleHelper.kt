package com.ancolonam.ultra.Helpe

import android.content.Context
import android.content.res.Configuration
import com.ancolonam.ultra.Preference.AppPreferences
import java.util.Locale

object LocaleHelper {

    fun setLocale(context: Context, languageCode: String): Context {
        AppPreferences.setLanguage(languageCode, context)
        return updateResources(context, languageCode)
    }

    fun applySavedLocale(context: Context): Context {
        val savedLang = AppPreferences.getLanguage(context)
        return updateResources(context, savedLang)
    }

    private fun updateResources(context: Context, languageCode: String): Context {
        val locale = Locale(languageCode)
        Locale.setDefault(locale)

        val config = Configuration(context.resources.configuration)
        config.setLocale(locale)
        config.setLayoutDirection(locale)

        return context.createConfigurationContext(config)
    }
}
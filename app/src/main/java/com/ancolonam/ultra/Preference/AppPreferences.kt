package com.ancolonam.ultra.Preference

import android.content.Context
import android.content.SharedPreferences

object AppPreferences {

    private const val PREF_NAME = "ultra_solar_prefs"
    private const val KEY_LANGUAGE = "app_language"
    private const val KEY_DARK_MODE = "dark_mode"
    private const val KEY_FIRST_TIME = "is_first_time"
    private const val KEY_QUIZ_UNLOCKED_LEVEL = "quiz_unlocked_level"
    private const val KEY_QUIZ_SCORE_PREFIX = "quiz_best_score_"

    private var sharedPreferences: SharedPreferences? = null

    fun init(context: Context) {
        if (sharedPreferences == null) {
            sharedPreferences = context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE)
        }
    }

    private fun getPrefs(context: Context? = null): SharedPreferences {
        if (sharedPreferences == null && context != null) {
            init(context)
        }
        return sharedPreferences ?: throw IllegalStateException("AppPreferences must be initialized with a Context first")
    }

    fun setLanguage(langCode: String, context: Context? = null) {
        getPrefs(context).edit().putString(KEY_LANGUAGE, langCode).apply()
    }

    fun getLanguage(context: Context? = null): String {
        return getPrefs(context).getString(KEY_LANGUAGE, "en") ?: "en"
    }

    fun setDarkMode(isDark: Boolean, context: Context? = null) {
        getPrefs(context).edit().putBoolean(KEY_DARK_MODE, isDark).apply()
    }

    fun isDarkMode(context: Context? = null): Boolean {
        return getPrefs(context).getBoolean(KEY_DARK_MODE, false)
    }

    fun isFirstTime(context: Context? = null): Boolean {
        val prefs = getPrefs(context)
        val firstTime = prefs.getBoolean(KEY_FIRST_TIME, true)
        if (firstTime) {
            prefs.edit().putBoolean(KEY_FIRST_TIME, false).apply()
        }
        return firstTime
    }

    fun getQuizUnlockedLevel(context: Context? = null): Int {
        return getPrefs(context).getInt(KEY_QUIZ_UNLOCKED_LEVEL, 1)
    }

    fun saveQuizLevelResult(level: Int, score: Int, context: Context? = null) {
        val prefs = getPrefs(context)
        val bestKey = "$KEY_QUIZ_SCORE_PREFIX$level"
        val currentBest = prefs.getInt(bestKey, 0)
        val editor = prefs.edit()
        if (score > currentBest) {
            editor.putInt(bestKey, score)
        }
        if (score >= 20) {
            val currentUnlocked = prefs.getInt(KEY_QUIZ_UNLOCKED_LEVEL, 1)
            if (level >= currentUnlocked && level < 3) {
                editor.putInt(KEY_QUIZ_UNLOCKED_LEVEL, level + 1)
            }
        }
        editor.apply()
    }

    fun getQuizBestScore(level: Int, context: Context? = null): Int {
        return getPrefs(context).getInt("$KEY_QUIZ_SCORE_PREFIX$level", 0)
    }
}
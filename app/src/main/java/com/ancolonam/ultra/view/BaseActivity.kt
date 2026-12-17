package com.ancolonam.ultra.view

import android.content.Context
import android.view.View
import android.widget.ImageView
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import com.ancolonam.ultra.Helpe.LocaleHelper
import com.ancolonam.ultra.Preference.AppPreferences
import com.ancolonam.ultra.R

open class BaseActivity : AppCompatActivity() {

    override fun attachBaseContext(newBase: Context) {
        val lang = AppPreferences.getLanguage(newBase)
        super.attachBaseContext(LocaleHelper.setLocale(newBase, lang))
    }


    protected fun setupTopBar(
        title: String,
    ) {
        val tvTitle = findViewById<TextView>(R.id.tvTopBarTitle) ?: return

        tvTitle.text = title

    }
}
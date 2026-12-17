package com.ancolonam.ultra.view

import android.app.Dialog
import android.content.Intent
import android.graphics.Color
import android.os.Bundle
import android.view.View
import android.view.Window
import android.view.WindowManager
import android.view.animation.DecelerateInterpolator
import androidx.core.graphics.drawable.toDrawable
import androidx.viewpager2.widget.ViewPager2
import com.airbnb.lottie.LottieAnimationView
import com.ancolonam.ultra.Helpe.LocaleHelper
import com.ancolonam.ultra.Preference.AppPreferences
import com.ancolonam.ultra.R
import com.ancolonam.ultra.adapters.MainPagerAdapter
import com.ancolonam.ultra.databinding.ActivityMainBinding
import com.ancolonam.ultra.databinding.DialogSettingsBinding
import com.ancolonam.ultra.util.WhooshSoundManager
import kotlin.math.abs

class MainActivity : BaseActivity() {

    private lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)



        setupViewPager()
        setupNavigationClicks()

        val topBar = findViewById<View>(R.id.topBar)
        val bottomNav = findViewById<View>(R.id.bottomNavigationCard)
        val distance = 80f * resources.displayMetrics.density

        topBar.alpha = 0f
        topBar.translationY = -distance

        bottomNav.alpha = 0f
        bottomNav.translationY = distance

        topBar.post {
            WhooshSoundManager.playMainEntranceWhoosh()

            topBar.animate()
                .alpha(1f)
                .translationY(0f)
                .setDuration(450)
                .setInterpolator(android.view.animation.OvershootInterpolator(1.05f))
                .start()

            bottomNav.animate()
                .alpha(1f)
                .translationY(0f)
                .setStartDelay(90L)
                .setDuration(480)
                .setInterpolator(android.view.animation.OvershootInterpolator(1.08f))
                .start()
        }


        setupTopBar(
            title = getString(R.string.home),


        )

    }


    private fun setupViewPager() {
        val adapter = MainPagerAdapter(this)
        binding.mainViewPager.adapter = adapter

        binding.mainViewPager.setCurrentItem(2, false)
        binding.mainViewPager.overScrollMode = ViewPager2.OVER_SCROLL_NEVER

        binding.mainViewPager.setPageTransformer { page, position ->
            val absPos = abs(position)
            if (position < -1 || position > 1) {
                page.alpha = 0f
            } else {
                val scale = 0.90f.coerceAtLeast(1 - absPos * 0.10f)
                page.scaleX = scale
                page.scaleY = scale
                page.alpha = 0.5f.coerceAtLeast(1 - absPos * 0.5f)
            }
        }

        binding.mainViewPager.registerOnPageChangeCallback(object : ViewPager2.OnPageChangeCallback() {
            override fun onPageSelected(position: Int) {
                super.onPageSelected(position)
                updateSelectedTab(position)
            }
        })
    }


    private fun setupNavigationClicks() {
        binding.conFiles.setOnClickListener {
            binding.mainViewPager.setCurrentItem(0, true)
        }

        binding.conTable.setOnClickListener {
            binding.mainViewPager.setCurrentItem(1, true)
        }

        binding.conHomeCircle.setOnClickListener {
            binding.mainViewPager.setCurrentItem(2, true)
        }

        binding.conElectronics.setOnClickListener {
            binding.mainViewPager.setCurrentItem(3, true)
        }

        binding.conSetting.setOnClickListener {
            playAnimation(binding.btnSettings)
            showSettingsDialog()
        }

        val openSettingsListener = View.OnClickListener {
            playAnimation(binding.btnSettings)
            showSettingsDialog()
        }
        binding.conSetting.setOnClickListener(openSettingsListener)
        binding.btnSettings.setOnClickListener(openSettingsListener)
    }

    private fun showSettingsDialog() {
        val dialog = Dialog(this)
        dialog.requestWindowFeature(Window.FEATURE_NO_TITLE)
        val dialogBinding = DialogSettingsBinding.inflate(layoutInflater)
        dialog.setContentView(dialogBinding.root)

        dialog.window?.apply {
            setBackgroundDrawable(Color.TRANSPARENT.toDrawable())
            setLayout(
                (resources.displayMetrics.widthPixels * 0.90).toInt(),
                WindowManager.LayoutParams.WRAP_CONTENT
            )
        }

        dialogBinding.root.alpha = 0f
        dialogBinding.root.scaleX = 0.85f
        dialogBinding.root.scaleY = 0.85f
        dialogBinding.root.animate()
            .alpha(1f)
            .scaleX(1f)
            .scaleY(1f)
            .setDuration(250)
            .setInterpolator(DecelerateInterpolator())
            .start()

        dialogBinding.languageCard.setOnClickListener {
            dialog.dismiss()
            showLanguageDialog()
        }


        dialog.show()
    }

    private fun updateSelectedTab(position: Int) {
        binding.conFiles.alpha = if (position == 0) 1.0f else 0.55f
        binding.conTable.alpha = if (position == 1) 1.0f else 0.55f
        binding.conHomeCircle.alpha = if (position == 2) 1.0f else 0.75f
        binding.conElectronics.alpha = if (position == 3) 1.0f else 0.55f

        val pageTitle = when (position) {
            0 -> getString(R.string.files)
            1 -> getString(R.string.training)
            2 -> getString(R.string.home)
            3 -> getString(R.string.electronics)
            else -> getString(R.string.home)
        }
        findViewById<android.widget.TextView>(R.id.tvTopBarTitle)?.text = pageTitle

        when (position) {
            0 -> playAnimation(binding.btnFiles)
            1 -> animatePulse(binding.btnTable)
            2 -> playAnimation(binding.btnHome)
            3 -> animatePulse(binding.btnElectronics)
        }
    }
    private fun playAnimation(view: LottieAnimationView) {
        view.cancelAnimation()
        view.progress = 0f
        view.playAnimation()
    }

    private fun animatePulse(view: View) {
        view.animate()
            .scaleX(1.18f)
            .scaleY(1.18f)
            .setDuration(250)
            .withEndAction {
                view.animate()
                    .scaleX(1f)
                    .scaleY(1f)
                    .setDuration(250)
                    .start()
            }
            .start()
    }

    private fun showLanguageDialog() {
        val languages = arrayOf("العربية", "English")
        val currentLang = AppPreferences.getLanguage(this)
        val checkedItem = if (currentLang == "ar") 0 else 1

        androidx.appcompat.app.AlertDialog.Builder(this)
            .setTitle(getString(R.string.language))
            .setSingleChoiceItems(languages, checkedItem) { dialog, which ->
                val selectedLang = if (which == 0) "ar" else "en"

                if (selectedLang != currentLang) {
                    LocaleHelper.setLocale(this, selectedLang)
                    dialog.dismiss()

                    val intent = Intent(this, MainActivity::class.java)
                    intent.flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
                    startActivity(intent)
                } else {
                    dialog.dismiss()
                }
            }
            .show()
    }
}
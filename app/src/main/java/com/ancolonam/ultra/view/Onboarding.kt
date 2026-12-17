package com.ancolonam.ultra.view

import android.animation.ValueAnimator
import android.content.Intent
import android.os.Bundle
import android.view.View
import android.view.animation.DecelerateInterpolator
import android.widget.ImageView
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.core.app.ActivityOptionsCompat
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.core.view.updatePadding
import androidx.viewpager2.widget.ViewPager2
import com.ancolonam.ultra.R
import com.ancolonam.ultra.adapters.OnboardingAdapter
import com.ancolonam.ultra.model.OnboardingItem
import com.ancolonam.ultra.util.WhooshSoundManager
import kotlin.math.abs

class Onboarding : BaseActivity() {

    private lateinit var viewPager: ViewPager2
    private lateinit var btnNext: ImageView
    private lateinit var tvSkip: TextView
    private lateinit var indicator1: View
    private lateinit var indicator2: View
    private lateinit var indicator3: View
    private lateinit var indicator4: View
    private lateinit var onboardingItems: List<OnboardingItem>
    private lateinit var onboardingAdapter: OnboardingAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_onboarding)

        viewPager = findViewById(R.id.viewPager)
        btnNext = findViewById(R.id.btnNext)
        tvSkip = findViewById(R.id.tvSkip)
        indicator1 = findViewById(R.id.indicator1)
        indicator2 = findViewById(R.id.indicator2)
        indicator3 = findViewById(R.id.indicator3)
        indicator4 = findViewById(R.id.indicator4)

        val bottomLayout = findViewById<View>(R.id.bottomLayout)
        ViewCompat.setOnApplyWindowInsetsListener(bottomLayout) { view, insets ->
            val navigationBarInsets = insets.getInsets(WindowInsetsCompat.Type.navigationBars())
            view.updatePadding(bottom = navigationBarInsets.bottom + 8.dp)
            insets
        }

        onboardingItems = listOf(
            OnboardingItem(
                R.drawable.hello,
                getString(R.string.onboarding_welcome_title),
                getString(R.string.onboarding_welcome_desc)
            ),
            OnboardingItem(
                R.drawable.ic_solar,
                getString(R.string.solar),
                getString(R.string.onboarding_desc_1)
            ),
            OnboardingItem(
                R.drawable.ic_lightning,
                getString(R.string.electricity),
                getString(R.string.onboarding_desc_2)
            ),
            OnboardingItem(
                R.drawable.ic_plug,
                getString(R.string.cables),
                getString(R.string.onboarding_desc_3)
            )
        )

        onboardingAdapter = OnboardingAdapter(onboardingItems)
        viewPager.adapter = onboardingAdapter
        viewPager.overScrollMode = View.OVER_SCROLL_NEVER

        viewPager.setPageTransformer { page, position ->
            val absolutePosition = abs(position)
            page.alpha = 1f - (absolutePosition * 0.35f)
            val scale = 0.92f + ((1f - absolutePosition) * 0.08f)
            page.scaleX = scale
            page.scaleY = scale
            page.translationX = -position * page.width * 0.10f
        }

        viewPager.registerOnPageChangeCallback(object : ViewPager2.OnPageChangeCallback() {
            override fun onPageSelected(position: Int) {
                super.onPageSelected(position)
                updateIndicators(position)
                updateNextButton()
                WhooshSoundManager.playOnboardingWhoosh()
            }
        })

        btnNext.setOnClickListener {
            animateNextButton()
        }

        tvSkip.setOnClickListener {
            animateSkipButton()
        }

        setInitialIndicators()
        updateNextButton()
        viewPager.post {
            WhooshSoundManager.playOnboardingWhoosh()
        }
    }

    private fun animateNextButton() {
        btnNext.animate()
            .scaleX(0.82f)
            .scaleY(0.82f)
            .alpha(0.7f)
            .setDuration(80)
            .withEndAction {
                btnNext.animate()
                    .scaleX(1f)
                    .scaleY(1f)
                    .alpha(1f)
                    .setDuration(160)
                    .setInterpolator(DecelerateInterpolator())
                    .start()

                if (viewPager.currentItem < onboardingItems.lastIndex) {
                    viewPager.currentItem = viewPager.currentItem + 1
                } else {
                    navigateToHome()
                }
            }
            .start()
    }

    private fun animateSkipButton() {
        tvSkip.animate()
            .alpha(0.35f)
            .scaleX(0.95f)
            .scaleY(0.95f)
            .setDuration(100)
            .withEndAction {
                navigateToHome()
            }
            .start()
    }

    private fun updateNextButton() {
        btnNext.animate()
            .alpha(1f)
            .scaleX(1f)
            .scaleY(1f)
            .setDuration(150)
            .start()
    }

    private fun updateIndicators(position: Int) {
        animateIndicatorTo(indicator1, position == 0)
        animateIndicatorTo(indicator2, position == 1)
        animateIndicatorTo(indicator3, position == 2)
        animateIndicatorTo(indicator4, position == 3)
    }

    private fun animateIndicatorTo(view: View, active: Boolean) {
        val targetWidth = if (active) 24.dp else 8.dp
        val currentWidth = view.layoutParams.width

        if (currentWidth == targetWidth) {
            view.scaleY = 1f
            return
        }

        ValueAnimator.ofInt(currentWidth, targetWidth).apply {
            duration = 300
            interpolator = DecelerateInterpolator(1.5f)

            addUpdateListener { animator ->
                val width = animator.animatedValue as Int
                val params = view.layoutParams
                params.width = width
                params.height = 8.dp
                view.layoutParams = params

                val progress = animator.animatedFraction
                if (active) {
                    view.scaleY = 0.88f + (progress * 0.12f)
                } else {
                    view.scaleY = 1f - (progress * 0.08f)
                }
            }
            start()
        }
    }

    private fun setInitialIndicators() {
        setIndicatorWidth(indicator1, 24)
        setIndicatorWidth(indicator2, 8)
        setIndicatorWidth(indicator3, 8)
        setIndicatorWidth(indicator4, 8)
    }

    private fun setIndicatorWidth(view: View, widthDp: Int) {
        val params = view.layoutParams
        params.width = widthDp.dp
        params.height = 8.dp
        view.layoutParams = params
        view.scaleY = 1f
    }

    private fun navigateToHome() {
        val intent = Intent(this, MainActivity::class.java)
        val options = ActivityOptionsCompat.makeCustomAnimation(
            this,
            R.anim.sloar_enter,
            0
        )
        startActivity(intent, options.toBundle())


        finish()
        WhooshSoundManager.playMainEntranceWhoosh()

    }

    private val Int.dp: Int
        get() = (this * resources.displayMetrics.density).toInt()
}
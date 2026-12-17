package com.ancolonam.ultra.view

import android.animation.ObjectAnimator
import android.animation.ValueAnimator
import android.content.Context
import android.content.Intent
import android.graphics.Color
import android.os.Bundle
import android.view.View
import android.view.animation.DecelerateInterpolator
import android.view.animation.OvershootInterpolator
import android.widget.ImageView
import android.widget.LinearLayout
import android.widget.Toast
import androidx.core.graphics.toColorInt
import com.ancolonam.ultra.R
import com.ancolonam.ultra.databinding.ActivityLessonBinding
import com.ancolonam.ultra.model.ElectronicLessonData
import com.ancolonam.ultra.model.ElectronicLessonsRepository
import com.ancolonam.ultra.util.LessonSoundManager

class LessonActivity : BaseActivity() {

    private lateinit var binding: ActivityLessonBinding
    private lateinit var lessonData: ElectronicLessonData
    private var isArabic = false

    private var currentStage = 0
    private val totalStages = 8
    private var selectedQuizIndex = -1
    private var isAnimating = false
    private var arrowAnimator: ObjectAnimator? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityLessonBinding.inflate(layoutInflater)
        setContentView(binding.root)

        isArabic = resources.configuration.locales[0].language == "ar"
        val componentTitle = intent.getStringExtra(EXTRA_COMPONENT_TITLE) ?: "DIODE"
        lessonData = ElectronicLessonsRepository.getLessonFor(componentTitle, isArabic)

        setupTopBar(
            title = if (isArabic) lessonData.titleAr else lessonData.titleEn,
        )

        binding.lessonProgressBar.max = totalStages * 100
        binding.lessonProgressBar.progress = 100

        startArrowBounceAnimation()
        setupQuizClicks()
        setupSupportClick()
        setupNextClick()
        renderStage(0)
        animateStageElementsIn()
    }

    private fun setupNextClick() {
        binding.nextSection.setOnClickListener {
            if (isAnimating) return@setOnClickListener

            if (currentStage == 6 && selectedQuizIndex == -1) {
                return@setOnClickListener
            }

            if (currentStage < totalStages - 1) {
                val nextIndex = currentStage + 1
                if (nextIndex == totalStages - 1) {
                    LessonSoundManager.playComplete()
                } else {
                    LessonSoundManager.playTransition()
                }
                transitionToNextStage(nextIndex)
            } else {
                finish()
            }
        }
    }
    private fun animateProgressToStage(stageIndex: Int) {
        val targetProgress = (stageIndex + 1) * 100
        ObjectAnimator.ofInt(
            binding.lessonProgressBar,
            "progress",
            binding.lessonProgressBar.progress,
            targetProgress
        ).apply {
            duration = 380
            interpolator = DecelerateInterpolator()
            start()
        }
    }

    private fun transitionToNextStage(nextIndex: Int) {
        isAnimating = true
        animateProgressToStage(nextIndex)

        binding.nextSection.animate()
            .scaleX(0.88f)
            .scaleY(0.88f)
            .setDuration(90)
            .withEndAction {
                binding.nextSection.animate()
                    .scaleX(1f)
                    .scaleY(1f)
                    .setDuration(120)
                    .start()
            }
            .start()

        binding.stageContainer.animate()
            .translationY(260f)
            .alpha(0f)
            .setDuration(260)
            .setInterpolator(DecelerateInterpolator())
            .withEndAction {
                currentStage = nextIndex
                renderStage(currentStage)

                binding.stageContainer.translationY = -260f
                binding.stageContainer.alpha = 0f

                binding.stageContainer.animate()
                    .translationY(0f)
                    .alpha(1f)
                    .setDuration(340)
                    .setInterpolator(DecelerateInterpolator(1.4f))
                    .withEndAction {
                        isAnimating = false
                    }
                    .start()

                animateStageElementsIn()
            }
            .start()
    }

    private fun renderStage(stage: Int) {
        binding.tvStageCounter.text = "${stage + 1} / $totalStages"

        binding.tvStageTitle.visibility = View.GONE
        binding.imageCard.visibility = View.GONE
        binding.blueInfoCard.visibility = View.GONE
        binding.supportWrapper.visibility = View.GONE
        binding.quizContainer.visibility = View.GONE
        binding.tvCompleteBadge.visibility = View.GONE
        binding.nextSection.visibility = View.VISIBLE

        binding.imageCard.layoutParams = (binding.imageCard.layoutParams as LinearLayout.LayoutParams).apply {
            height = (200 * resources.displayMetrics.density).toInt()
        }
        binding.imageCard.setCardBackgroundColor("#E2E2E2".toColorInt())
        binding.ivStageImage.scaleType = ImageView.ScaleType.FIT_CENTER

        when (stage) {
            0 -> {
                binding.tvStageTitle.visibility = View.VISIBLE
                binding.tvStageTitle.text = if (isArabic) lessonData.step1TitleAr else lessonData.step1TitleEn

                binding.imageCard.visibility = View.VISIBLE
                binding.imageCard.setCardBackgroundColor(Color.TRANSPARENT)
                binding.ivStageImage.setImageResource(lessonData.step1ImageRes)
            }

            1 -> {
                binding.blueInfoCard.visibility = View.VISIBLE
                binding.tvBlueCardBody.text = if (isArabic) lessonData.step2DescAr else lessonData.step2DescEn
            }

            2 -> {
                binding.tvStageTitle.visibility = View.VISIBLE
                binding.tvStageTitle.text = if (isArabic) lessonData.step3TitleAr else lessonData.step3TitleEn

                binding.imageCard.visibility = View.VISIBLE
                binding.imageCard.setCardBackgroundColor(Color.TRANSPARENT)
                binding.ivStageImage.setImageResource(lessonData.step3ImageRes)
            }

            3 -> {
                binding.imageCard.visibility = View.VISIBLE
                binding.imageCard.layoutParams = (binding.imageCard.layoutParams as LinearLayout.LayoutParams).apply {
                    height = (165 * resources.displayMetrics.density).toInt()
                }
                binding.imageCard.setCardBackgroundColor(Color.TRANSPARENT)
                binding.ivStageImage.setImageResource(lessonData.step4TestImageRes)

                binding.blueInfoCard.visibility = View.VISIBLE
                binding.tvBlueCardBody.text = if (isArabic) lessonData.step4DescAr else lessonData.step4DescEn
            }

            4 -> {
                binding.tvStageTitle.visibility = View.VISIBLE
                binding.tvStageTitle.text = if (isArabic) lessonData.step5TitleAr else lessonData.step5TitleEn

                binding.imageCard.visibility = View.VISIBLE
                binding.ivStageImage.scaleType = ImageView.ScaleType.CENTER_CROP
                binding.ivStageImage.setImageResource(lessonData.step5ImageRes)
            }

            5 -> {
                binding.blueInfoCard.visibility = View.VISIBLE
                binding.tvBlueCardBody.text = if (isArabic) lessonData.step6DescAr else lessonData.step6DescEn

                binding.supportWrapper.visibility = View.VISIBLE
            }

            6 -> {
                binding.nextSection.visibility = View.INVISIBLE
                binding.tvStageTitle.visibility = View.VISIBLE
                binding.tvStageTitle.text = if (isArabic) lessonData.quizQuestionAr else lessonData.quizQuestionEn

                binding.quizContainer.visibility = View.VISIBLE
                bindQuizData()
            }

            7 -> {
                binding.imageCard.visibility = View.VISIBLE
                binding.imageCard.setCardBackgroundColor(Color.TRANSPARENT)
                binding.ivStageImage.setImageResource(R.drawable.icon)

                binding.tvCompleteBadge.visibility = View.VISIBLE
            }
        }

        binding.tvNextLabel.text = if (stage == totalStages - 1) {
            getString(R.string.end)
        } else {
            getString(R.string.next)
        }
    }

    private fun bindQuizData() {
        val optionsText = if (isArabic) lessonData.quizOptionsAr else lessonData.quizOptionsEn
        val optionViews = listOf(binding.tvQuizOption1, binding.tvQuizOption2, binding.tvQuizOption3)

        selectedQuizIndex = -1
        resetQuizOptions()

        optionViews.forEachIndexed { index, textView ->
            if (index < optionsText.size) {
                textView.visibility = View.VISIBLE
                textView.text = optionsText[index]
            } else {
                textView.visibility = View.GONE
            }
        }
    }

    private fun setupQuizClicks() {
        val optionViews = listOf(binding.tvQuizOption1, binding.tvQuizOption2, binding.tvQuizOption3)
        optionViews.forEachIndexed { clickedIndex, selectedOption ->
            selectedOption.setOnClickListener {
                if (selectedQuizIndex != -1) return@setOnClickListener

                selectedQuizIndex = clickedIndex
                resetQuizOptions()

                if (clickedIndex == lessonData.correctOptionIndex) {
                    LessonSoundManager.playCorrect()
                    selectedOption.setBackgroundColor("#2E7D32".toColorInt())
                    selectedOption.setTextColor(Color.WHITE)
                } else {
                    LessonSoundManager.playWrong()
                    selectedOption.setBackgroundColor("#C62828".toColorInt())
                    selectedOption.setTextColor(Color.WHITE)

                    val correctView = optionViews.getOrNull(lessonData.correctOptionIndex)
                    correctView?.setBackgroundColor("#2E7D32".toColorInt())
                    correctView?.setTextColor(Color.WHITE)
                }

                selectedOption.animate()
                    .scaleX(1.04f)
                    .scaleY(1.04f)
                    .setDuration(120)
                    .withEndAction {
                        selectedOption.animate().scaleX(1f).scaleY(1f).setDuration(120).start()
                    }
                    .start()

                revealNextButton()
            }
        }
    }

    private fun revealNextButton() {
        binding.nextSection.alpha = 0f
        binding.nextSection.translationY = 24f
        binding.nextSection.visibility = View.VISIBLE
        binding.nextSection.animate()
            .alpha(1f)
            .translationY(0f)
            .setDuration(280)
            .setInterpolator(DecelerateInterpolator())
            .start()
    }

    private fun resetQuizOptions() {
        val options = listOf(binding.tvQuizOption1, binding.tvQuizOption2, binding.tvQuizOption3)
        options.forEach { option ->
            option.setBackgroundResource(R.drawable.bg_quiz_pill)
            option.setTextColor("#1A1A1A".toColorInt())
        }
    }

    private fun animateStageElementsIn() {
        if (binding.tvStageTitle.visibility == View.VISIBLE) {
            binding.tvStageTitle.alpha = 0f
            binding.tvStageTitle.translationY = -45f
            binding.tvStageTitle.animate()
                .alpha(1f)
                .translationY(0f)
                .setDuration(380)
                .setStartDelay(80)
                .setInterpolator(DecelerateInterpolator())
                .start()
        }

        if (binding.imageCard.visibility == View.VISIBLE) {
            binding.imageCard.alpha = 0f
            binding.imageCard.scaleX = 0.82f
            binding.imageCard.scaleY = 0.82f
            binding.imageCard.animate()
                .alpha(1f)
                .scaleX(1f)
                .scaleY(1f)
                .setDuration(420)
                .setStartDelay(130)
                .setInterpolator(OvershootInterpolator(1.1f))
                .start()
        }

        if (binding.blueInfoCard.visibility == View.VISIBLE) {
            binding.blueInfoCard.alpha = 0f
            binding.blueInfoCard.scaleX = 0.90f
            binding.blueInfoCard.scaleY = 0.90f
            binding.blueInfoCard.translationY = -30f
            binding.blueInfoCard.animate()
                .alpha(1f)
                .scaleX(1f)
                .scaleY(1f)
                .translationY(0f)
                .setDuration(420)
                .setStartDelay(100)
                .setInterpolator(OvershootInterpolator(1.05f))
                .start()
        }

        if (binding.supportWrapper.visibility == View.VISIBLE) {
            binding.supportWrapper.alpha = 0f
            binding.supportWrapper.translationY = 40f
            binding.supportWrapper.animate()
                .alpha(1f)
                .translationY(0f)
                .setDuration(380)
                .setStartDelay(240)
                .setInterpolator(DecelerateInterpolator())
                .start()
        }

        if (binding.quizContainer.visibility == View.VISIBLE) {
            val options = listOf(binding.tvQuizOption1, binding.tvQuizOption2, binding.tvQuizOption3)
                .filter { it.visibility == View.VISIBLE }

            options.forEachIndexed { index, optionView ->
                optionView.alpha = 0f
                optionView.translationY = -35f
                optionView.scaleX = 0.92f
                optionView.scaleY = 0.92f
                optionView.animate()
                    .alpha(1f)
                    .translationY(0f)
                    .scaleX(1f)
                    .scaleY(1f)
                    .setDuration(350)
                    .setStartDelay(140L + (index * 110L))
                    .setInterpolator(OvershootInterpolator(1.1f))
                    .start()
            }
        }

        if (binding.tvCompleteBadge.visibility == View.VISIBLE) {
            binding.tvCompleteBadge.alpha = 0f
            binding.tvCompleteBadge.scaleX = 0.75f
            binding.tvCompleteBadge.scaleY = 0.75f
            binding.tvCompleteBadge.animate()
                .alpha(1f)
                .scaleX(1f)
                .scaleY(1f)
                .setDuration(420)
                .setStartDelay(220)
                .setInterpolator(OvershootInterpolator(1.3f))
                .start()
        }
    }

    private fun setupSupportClick() {
        binding.supportCard.setOnClickListener {
            Toast.makeText(this, getString(R.string.support_me), Toast.LENGTH_SHORT).show()
        }
    }

    private fun startArrowBounceAnimation() {
        arrowAnimator = ObjectAnimator.ofFloat(binding.ivNextArrow, "translationY", 0f, 12f).apply {
            duration = 650
            repeatMode = ValueAnimator.REVERSE
            repeatCount = ValueAnimator.INFINITE
            interpolator = DecelerateInterpolator()
            start()
        }
    }

    override fun onDestroy() {
        arrowAnimator?.cancel()
        super.onDestroy()
    }

    companion object {
        private const val EXTRA_COMPONENT_TITLE = "extra_component_title"

        fun newIntent(context: Context, componentTitle: String = "DIODE"): Intent {
            return Intent(context, LessonActivity::class.java).apply {
                putExtra(EXTRA_COMPONENT_TITLE, componentTitle)
            }
        }
    }
}
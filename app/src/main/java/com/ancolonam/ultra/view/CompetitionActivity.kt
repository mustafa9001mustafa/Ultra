package com.ancolonam.ultra.view

import android.content.Context
import android.content.Intent
import android.graphics.Color
import android.os.Bundle
import android.text.SpannableStringBuilder
import android.text.Spanned
import android.text.style.ForegroundColorSpan
import android.text.style.RelativeSizeSpan
import android.view.Gravity
import android.view.View
import android.view.animation.DecelerateInterpolator
import android.widget.ImageView
import android.widget.LinearLayout
import android.widget.TextView
import androidx.core.graphics.toColorInt
import com.ancolonam.ultra.Preference.AppPreferences
import com.ancolonam.ultra.R
import com.ancolonam.ultra.databinding.ActivityCompetitionBinding
import com.ancolonam.ultra.model.CompetitionQuestion
import com.ancolonam.ultra.model.CompetitionRepository
import com.ancolonam.ultra.model.StationMatchPair
import com.ancolonam.ultra.model.QuestionType
import com.ancolonam.ultra.util.LessonSoundManager

class CompetitionActivity : BaseActivity() {

    private lateinit var binding: ActivityCompetitionBinding
    private var level = 1
    private var isArabic = false
    private lateinit var questions: List<CompetitionQuestion>
    private val progressSegments = mutableListOf<View>()

    private var currentIndex = 0
    private var correctCount = 0
    private var isQuestionAnswered = false
    private var isFinished = false

    private var selectedLeftId: Int? = null
    private val solvedPairIds = mutableSetOf<Int>()
    private var hadMatchingMistake = false
    private var shuffledRightItems: List<StationMatchPair> = emptyList()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityCompetitionBinding.inflate(layoutInflater)
        setContentView(binding.root)

        isArabic = resources.configuration.locales[0].language == "ar"
        level = intent.getIntExtra(EXTRA_COMP_LEVEL, 1)
        questions = CompetitionRepository.getQuestionsForLevel(level)

        setupTopBar(title = getString(R.string.comp_screen_title, level))

        buildSegmentedProgressBar()
        setupOptionClicks()
        setupNextClick()
        renderCurrentQuestion()
    }

    private fun buildSegmentedProgressBar() {
        binding.segmentedProgressContainer.removeAllViews()
        progressSegments.clear()

        val marginPx = (2 * resources.displayMetrics.density).toInt()
        for (i in questions.indices) {
            val segment = View(this).apply {
                layoutParams = LinearLayout.LayoutParams(0, LinearLayout.LayoutParams.MATCH_PARENT, 1f).apply {
                    marginStart = marginPx
                    marginEnd = marginPx
                }
                setBackgroundColor("#E2E8F0".toColorInt())
            }
            progressSegments.add(segment)
            binding.segmentedProgressContainer.addView(segment)
        }
    }

    private fun updateScoreHeader() {
        binding.tvQuestionCounter.text = "${currentIndex + 1} / ${questions.size}"
        binding.tvScoreBadge.text = getString(R.string.comp_score_label, correctCount)
    }

    private fun renderCurrentQuestion() {
        isQuestionAnswered = false
        binding.btnNextQuestion.visibility = View.INVISIBLE
        binding.compImageCard.visibility = View.GONE
        binding.optionsContainer.visibility = View.GONE
        binding.matchingContainer.visibility = View.GONE
        binding.resultContainer.visibility = View.GONE
        binding.tvCompQuestion.visibility = View.VISIBLE

        updateScoreHeader()
        if (currentIndex < progressSegments.size) {
            progressSegments[currentIndex].setBackgroundColor("#06046E".toColorInt())
        }

        val q = questions[currentIndex]
        val mainQuestion = if (isArabic) q.questionAr else q.questionEn

        when (q.type) {
            QuestionType.MCQ, QuestionType.TRUE_FALSE -> {
                binding.tvCompQuestion.text = mainQuestion
                if (q.imageRes != null) {
                    binding.compImageCard.visibility = View.VISIBLE
                    binding.ivCompQuestionImage.setImageResource(q.imageRes)
                }
                binding.optionsContainer.visibility = View.VISIBLE
                bindOptions(q)
            }

            QuestionType.MATCHING -> {
                val hint = getString(R.string.comp_matching_instruction)
                val fullText = SpannableStringBuilder(mainQuestion).apply {
                    append("\n")
                    val start = length
                    append(hint)
                    setSpan(ForegroundColorSpan("#4F46E5".toColorInt()), start, length, Spanned.SPAN_EXCLUSIVE_EXCLUSIVE)
                    setSpan(RelativeSizeSpan(0.78f), start, length, Spanned.SPAN_EXCLUSIVE_EXCLUSIVE)
                }
                binding.tvCompQuestion.text = fullText
                binding.matchingContainer.visibility = View.VISIBLE
                buildMatchingBoard(q.matchPairs)
            }
        }
    }

    private fun bindOptions(q: CompetitionQuestion) {
        val texts = if (isArabic) q.optionsAr else q.optionsEn
        val views = listOf(binding.tvOption1, binding.tvOption2, binding.tvOption3)

        views.forEachIndexed { idx, tv ->
            tv.setBackgroundResource(R.drawable.bg_quiz_pill)
            tv.setTextColor("#1A1A1A".toColorInt())
            if (idx < texts.size) {
                tv.visibility = View.VISIBLE
                tv.text = texts[idx]
            } else {
                tv.visibility = View.GONE
            }
        }
    }

    private fun setupOptionClicks() {
        val views = listOf(binding.tvOption1, binding.tvOption2, binding.tvOption3)
        views.forEachIndexed { clickedIdx, selectedView ->
            selectedView.setOnClickListener {
                if (isQuestionAnswered) return@setOnClickListener
                val q = questions[currentIndex]
                val isCorrect = clickedIdx == q.correctIndex

                if (isCorrect) {
                    selectedView.setBackgroundColor("#16A34A".toColorInt())
                    selectedView.setTextColor(Color.WHITE)
                } else {
                    selectedView.setBackgroundColor("#DC2626".toColorInt())
                    selectedView.setTextColor(Color.WHITE)
                    views.getOrNull(q.correctIndex)?.apply {
                        setBackgroundColor("#16A34A".toColorInt())
                        setTextColor(Color.WHITE)
                    }
                }

                markQuestionResult(isCorrect)
            }
        }
    }

    private fun buildMatchingBoard(pairs: List<StationMatchPair>) {
        selectedLeftId = null
        solvedPairIds.clear()
        hadMatchingMistake = false
        shuffledRightItems = pairs.shuffled()

        binding.leftItemsColumn.removeAllViews()
        binding.rightDefsColumn.removeAllViews()

        val cardHeight = (82 * resources.displayMetrics.density).toInt()
        val gap = (10 * resources.displayMetrics.density).toInt()

        pairs.forEach { item ->
            val labelText = if (isArabic) item.labelAr else item.labelEn
            val leftCard = LinearLayout(this).apply {
                tag = item.id
                orientation = LinearLayout.VERTICAL
                gravity = Gravity.CENTER
                setBackgroundResource(R.drawable.bg_quiz_pill)
                setPadding(12, 8, 12, 8)
                layoutParams = LinearLayout.LayoutParams(
                    LinearLayout.LayoutParams.MATCH_PARENT,
                    cardHeight
                ).apply { bottomMargin = gap }

                val img = ImageView(this@CompetitionActivity).apply {
                    layoutParams = LinearLayout.LayoutParams(
                        (42 * resources.displayMetrics.density).toInt(),
                        (42 * resources.displayMetrics.density).toInt()
                    )
                    setImageResource(item.imageRes)
                    scaleType = ImageView.ScaleType.FIT_CENTER
                }
                val title = TextView(this@CompetitionActivity).apply {
                    tag = labelText
                    text = labelText
                    textSize = 12f
                    setTextColor("#1E1B4B".toColorInt())
                    gravity = Gravity.CENTER
                }
                addView(img)
                addView(title)

                setOnClickListener {
                    if (isQuestionAnswered || solvedPairIds.contains(item.id)) return@setOnClickListener
                    selectedLeftId = item.id
                    refreshMatchingStyles()
                }
            }
            binding.leftItemsColumn.addView(leftCard)
        }

        shuffledRightItems.forEach { rightItem ->
            val rightBtn = TextView(this).apply {
                tag = rightItem.id
                text = if (isArabic) rightItem.descAr else rightItem.descEn
                textSize = 13f
                gravity = Gravity.CENTER
                setTextColor("#1A1A1A".toColorInt())
                setBackgroundResource(R.drawable.bg_quiz_pill)
                setPadding(14, 8, 14, 8)
                layoutParams = LinearLayout.LayoutParams(
                    LinearLayout.LayoutParams.MATCH_PARENT,
                    cardHeight
                ).apply { bottomMargin = gap }

                setOnClickListener {
                    if (isQuestionAnswered || solvedPairIds.contains(rightItem.id)) return@setOnClickListener
                    val leftId = selectedLeftId ?: return@setOnClickListener

                    if (leftId == rightItem.id) {
                        solvedPairIds.add(leftId)
                        selectedLeftId = null

                        if (solvedPairIds.size == pairs.size) {
                            highlightAllMatchingCompleted()
                            markQuestionResult(!hadMatchingMistake)
                        } else {
                            LessonSoundManager.playCorrect()
                            refreshMatchingStyles()
                        }
                    } else {
                        hadMatchingMistake = true
                        LessonSoundManager.playWrong()
                        val leftView = findLeftCardById(leftId)
                        leftView?.setBackgroundColor("#FECACA".toColorInt())
                        setBackgroundColor("#FECACA".toColorInt())
                        selectedLeftId = null

                        postDelayed({
                            if (!isQuestionAnswered) {
                                refreshMatchingStyles()
                            }
                        }, 450)
                    }
                }
            }
            binding.rightDefsColumn.addView(rightBtn)
        }
    }

    private fun highlightAllMatchingCompleted() {
        for (i in 0 until binding.leftItemsColumn.childCount) {
            val card = binding.leftItemsColumn.getChildAt(i) as LinearLayout
            val img = card.getChildAt(0) as ImageView
            val title = card.getChildAt(1) as TextView
            val baseLabel = title.tag as String

            card.setBackgroundColor("#16A34A".toColorInt())
            card.alpha = 1f
            card.isEnabled = false
            img.alpha = 1f
            title.text = "✓ $baseLabel"
            title.setTextColor(Color.WHITE)
        }

        for (i in 0 until binding.rightDefsColumn.childCount) {
            val tv = binding.rightDefsColumn.getChildAt(i) as TextView
            tv.setBackgroundColor("#16A34A".toColorInt())
            tv.alpha = 1f
            tv.isEnabled = false
            tv.setTextColor(Color.WHITE)
        }
    }

    private fun findLeftCardById(id: Int): LinearLayout? {
        for (i in 0 until binding.leftItemsColumn.childCount) {
            val child = binding.leftItemsColumn.getChildAt(i) as? LinearLayout
            if (child?.tag == id) return child
        }
        return null
    }

    private fun refreshMatchingStyles() {
        for (i in 0 until binding.leftItemsColumn.childCount) {
            val card = binding.leftItemsColumn.getChildAt(i) as LinearLayout
            val id = card.tag as Int
            val img = card.getChildAt(0) as ImageView
            val title = card.getChildAt(1) as TextView
            val baseLabel = title.tag as String

            when {
                solvedPairIds.contains(id) -> {
                    card.setBackgroundColor("#E2E8F0".toColorInt())
                    card.alpha = 0.72f
                    card.isEnabled = false
                    img.alpha = 0.55f
                    title.text = "✓ $baseLabel"
                    title.setTextColor("#475569".toColorInt())
                }

                selectedLeftId == id -> {
                    card.setBackgroundColor("#93C5FD".toColorInt())
                    card.alpha = 1f
                    img.alpha = 1f
                    title.text = baseLabel
                    title.setTextColor("#1E1B4B".toColorInt())
                }

                else -> {
                    card.setBackgroundResource(R.drawable.bg_quiz_pill)
                    card.alpha = 1f
                    img.alpha = 1f
                    title.text = baseLabel
                    title.setTextColor("#1E1B4B".toColorInt())
                }
            }
        }

        for (i in 0 until binding.rightDefsColumn.childCount) {
            val tv = binding.rightDefsColumn.getChildAt(i) as TextView
            val rightId = tv.tag as Int

            if (solvedPairIds.contains(rightId)) {
                tv.setBackgroundColor("#E2E8F0".toColorInt())
                tv.alpha = 0.72f
                tv.isEnabled = false
                tv.setTextColor("#64748B".toColorInt())
            } else {
                tv.setBackgroundResource(R.drawable.bg_quiz_pill)
                tv.alpha = 1f
                tv.isEnabled = true
                tv.setTextColor("#1A1A1A".toColorInt())
            }
        }
    }

    private fun markQuestionResult(isCorrect: Boolean) {
        isQuestionAnswered = true
        if (isCorrect) {
            correctCount++
            LessonSoundManager.playCorrect()
            progressSegments[currentIndex].setBackgroundColor("#16A34A".toColorInt())
        } else {
            LessonSoundManager.playWrong()
            progressSegments[currentIndex].setBackgroundColor("#DC2626".toColorInt())
        }
        updateScoreHeader()

        binding.btnNextQuestion.alpha = 0f
        binding.btnNextQuestion.visibility = View.VISIBLE
        binding.btnNextQuestion.animate()
            .alpha(1f)
            .setDuration(240)
            .setInterpolator(DecelerateInterpolator())
            .start()
    }

    private fun setupNextClick() {
        binding.btnNextQuestion.setOnClickListener {
            if (isFinished) {
                finish()
                return@setOnClickListener
            }

            if (!isQuestionAnswered) return@setOnClickListener

            if (currentIndex < questions.size - 1) {
                currentIndex++
                LessonSoundManager.playTransition()
                renderCurrentQuestion()
            } else {
                showFinalLevelResult()
            }
        }
    }

    private fun showFinalLevelResult() {
        isFinished = true
        AppPreferences.saveQuizLevelResult(level, correctCount, this)

        binding.tvCompQuestion.visibility = View.GONE
        binding.compImageCard.visibility = View.GONE
        binding.optionsContainer.visibility = View.GONE
        binding.matchingContainer.visibility = View.GONE
        binding.resultContainer.visibility = View.VISIBLE

        val passed = correctCount >= 20
        if (passed) {
            LessonSoundManager.playComplete()
            binding.tvResultTitle.text = getString(R.string.comp_level_completed, level)
            binding.tvResultScore.setTextColor("#16A34A".toColorInt())
            binding.tvResultStatus.text = if (level < 3) {
                getString(R.string.comp_level_unlocked_msg, level + 1)
            } else {
                getString(R.string.comp_all_levels_completed)
            }
        } else {
            LessonSoundManager.playWrong()
            binding.tvResultTitle.text = getString(R.string.comp_level_failed, level)
            binding.tvResultScore.setTextColor("#DC2626".toColorInt())
            binding.tvResultStatus.text = getString(R.string.comp_level_retry_msg)
        }

        binding.tvResultScore.text = "$correctCount / ${questions.size}"
        binding.tvCompNextLabel.text = getString(R.string.end)
        binding.btnNextQuestion.visibility = View.VISIBLE
    }

    companion object {
        private const val EXTRA_COMP_LEVEL = "extra_comp_level"

        fun newIntent(context: Context, level: Int): Intent {
            return Intent(context, CompetitionActivity::class.java).apply {
                putExtra(EXTRA_COMP_LEVEL, level)
            }
        }
    }
}
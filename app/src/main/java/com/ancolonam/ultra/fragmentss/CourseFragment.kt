package com.ancolonam.ultra.fragmentss

import android.animation.ObjectAnimator
import android.content.Intent
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.view.animation.DecelerateInterpolator
import android.widget.Toast
import androidx.core.app.ActivityOptionsCompat
import androidx.core.graphics.toColorInt
import androidx.fragment.app.Fragment
import com.ancolonam.ultra.R
import com.ancolonam.ultra.databinding.FragmentCourseBinding
import com.ancolonam.ultra.util.LessonSoundManager
import com.ancolonam.ultra.view.CourseMapActivity
import kotlin.jvm.java

class CourseFragment : Fragment() {

    private var _binding: FragmentCourseBinding? = null
    private val binding get() = _binding!!

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentCourseBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        setupLevelsLockState()
        setupClicks()
    }

    override fun onResume() {
        super.onResume()
        setupLevelsLockState()
        animateCardsEntrance()
    }

    private fun setupLevelsLockState() {
        val prefs = requireContext().getSharedPreferences("ultra_course_prefs", 0)
        val unlockedCourseLevel = prefs.getInt("unlocked_course_level", 1)

        binding.cardLevel1.alpha = 1f
        binding.arrowLevel1.setImageResource(R.drawable.outline_chevron_forward_24)

        val level2Unlocked = unlockedCourseLevel >= 2
        binding.cardLevel2.alpha = if (level2Unlocked) 1f else 0.55f
        binding.arrowLevel2.setImageResource(
            if (level2Unlocked) R.drawable.outline_chevron_forward_24
            else android.R.drawable.ic_lock_idle_lock
        )
        if (!level2Unlocked) binding.arrowLevel2.setColorFilter("#64748B".toColorInt())

        val level3Unlocked = unlockedCourseLevel >= 3
        binding.cardLevel3.alpha = if (level3Unlocked) 1f else 0.55f
        binding.arrowLevel3.setImageResource(
            if (level3Unlocked) R.drawable.outline_chevron_forward_24
            else android.R.drawable.ic_lock_idle_lock
        )
        if (!level3Unlocked) binding.arrowLevel3.setColorFilter("#64748B".toColorInt())
    }

    private fun animateCardsEntrance() {
        val prefs = requireContext().getSharedPreferences("ultra_course_prefs", 0)
        val unlockedCourseLevel = prefs.getInt("unlocked_course_level", 1)

        val cards = listOf(
            binding.cardLevel1 to 1f,
            binding.cardLevel2 to if (unlockedCourseLevel >= 2) 1f else 0.55f,
            binding.cardLevel3 to if (unlockedCourseLevel >= 3) 1f else 0.55f
        )

        cards.forEachIndexed { index, (card, targetAlpha) ->
            card.alpha = 0f
            card.translationY = 50f
            card.animate()
                .alpha(targetAlpha)
                .translationY(0f)
                .setStartDelay((index * 110).toLong())
                .setDuration(350)
                .setInterpolator(DecelerateInterpolator())
                .start()
        }
    }

    private fun setupClicks() {
        binding.cardLevel1.setOnClickListener {
            animateCardClick(it) {
                val intent = Intent(requireContext(), CourseMapActivity::class.java)
                val options = ActivityOptionsCompat.makeCustomAnimation(
                    requireContext(),
                    R.anim.sloar_enter,
                    0
                )
                startActivity(intent, options.toBundle())
            }
        }

        binding.cardLevel2.setOnClickListener {
            val prefs = requireContext().getSharedPreferences("ultra_course_prefs", 0)
            if (prefs.getInt("unlocked_course_level", 1) >= 2) {
                Toast.makeText(requireContext(), "المستوى 2 جاهز", Toast.LENGTH_SHORT).show()
            } else {
                LessonSoundManager.playWrong()
                shakeLockedCard(it)
                Toast.makeText(
                    requireContext(),
                    "أكمل جميع محطات المستوى الأول (20 محطة) لفتح المستوى الثاني",
                    Toast.LENGTH_SHORT
                ).show()
            }
        }

        binding.cardLevel3.setOnClickListener {
            val prefs = requireContext().getSharedPreferences("ultra_course_prefs", 0)
            if (prefs.getInt("unlocked_course_level", 1) >= 3) {
                Toast.makeText(requireContext(), "المستوى 3 جاهز", Toast.LENGTH_SHORT).show()
            } else {
                LessonSoundManager.playWrong()
                shakeLockedCard(it)
                Toast.makeText(
                    requireContext(),
                    "أكمل المستوى الثاني أولاً لفتح المستوى الثالث",
                    Toast.LENGTH_SHORT
                ).show()
            }
        }
    }

    private fun shakeLockedCard(view: View) {
        ObjectAnimator.ofFloat(
            view,
            "translationX",
            0f, -18f, 18f, -14f, 14f, -8f, 8f, 0f
        ).apply {
            duration = 380
            start()
        }
    }

    private fun animateCardClick(view: View, onEnd: () -> Unit) {
        view.animate()
            .scaleX(0.96f)
            .scaleY(0.96f)
            .setDuration(90)
            .withEndAction {
                view.animate()
                    .scaleX(1f)
                    .scaleY(1f)
                    .setDuration(90)
                    .withEndAction { onEnd() }
                    .start()
            }
            .start()
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
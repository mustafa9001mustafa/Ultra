package com.ancolonam.ultra.fragmentss

import android.content.Intent
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.view.animation.OvershootInterpolator
import androidx.core.app.ActivityOptionsCompat
import androidx.fragment.app.Fragment
import com.ancolonam.ultra.R
import com.ancolonam.ultra.databinding.FragmentHomeBinding
import com.ancolonam.ultra.util.WhooshSoundManager
import com.ancolonam.ultra.view.CategoryDetailsActivity
import com.ancolonam.ultra.view.CheckingResistorsActivity
import com.ancolonam.ultra.view.MyVideoActivity

class HomeFragment : Fragment() {

    private var _binding: FragmentHomeBinding? = null
    private val binding get() = _binding!!

    private enum class SlideDirection {
        TOP_TO_BOTTOM,
        BOTTOM_TO_TOP,
        LEFT_TO_RIGHT,
        RIGHT_TO_LEFT
    }

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentHomeBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        setupClicks()
        playElectronicEntrance()
    }

    private fun playElectronicEntrance() {
        val sequence = listOf(
            Triple(binding.checkingCardContainer, SlideDirection.TOP_TO_BOTTOM, 0L),
            Triple(binding.btnBattery, SlideDirection.LEFT_TO_RIGHT, 70L),
            Triple(binding.btnSolar, SlideDirection.RIGHT_TO_LEFT, 70L),
            Triple(binding.btnVideos, SlideDirection.LEFT_TO_RIGHT, 140L),
            Triple(binding.btnCables, SlideDirection.RIGHT_TO_LEFT, 140L),
            Triple(binding.AICardCont, SlideDirection.BOTTOM_TO_TOP, 210L),
            Triple(binding.tvNews, SlideDirection.TOP_TO_BOTTOM, 260L),
            Triple(binding.imgNewsArrow, SlideDirection.TOP_TO_BOTTOM, 280L),
            Triple(binding.newsCard1, SlideDirection.RIGHT_TO_LEFT, 320L),
            Triple(binding.newsCard2, SlideDirection.LEFT_TO_RIGHT, 380L),
            Triple(binding.newsCard3, SlideDirection.BOTTOM_TO_TOP, 440L)
        )

        val distance = 95f * resources.displayMetrics.density

        sequence.forEach { (target, direction, _) ->
            target.animate().cancel()
            target.alpha = 0f
            target.scaleX = 0.90f
            target.scaleY = 0.90f
            when (direction) {
                SlideDirection.TOP_TO_BOTTOM -> target.translationY = -distance
                SlideDirection.BOTTOM_TO_TOP -> target.translationY = distance
                SlideDirection.LEFT_TO_RIGHT -> target.translationX = -distance
                SlideDirection.RIGHT_TO_LEFT -> target.translationX = distance
            }
        }

        binding.root.post {
            if (_binding == null) return@post
            WhooshSoundManager.playElectronicAssembly()

            sequence.forEach { (target, _, delay) ->
                target.animate()
                    .alpha(1f)
                    .translationX(0f)
                    .translationY(0f)
                    .scaleX(1f)
                    .scaleY(1f)
                    .setStartDelay(delay)
                    .setDuration(460)
                    .setInterpolator(OvershootInterpolator(1.05f))
                    .start()
            }
        }
    }

    private fun setupClicks() {
        binding.cardSolar.setOnClickListener { card ->
            animateCardClick(card) {
                openCategoryActivity(CategoryDetailsActivity.TYPE_SOLAR)
            }
        }

        binding.cardCables.setOnClickListener { card ->
            animateCardClick(card) {
                openCategoryActivity(CategoryDetailsActivity.TYPE_CABLE)
            }
        }

        binding.btnBattery.setOnClickListener { card ->
            animateCardClick(card) {
                openCategoryActivity(CategoryDetailsActivity.TYPE_BATTERY)
            }
        }

        binding.cardChecking.setOnClickListener { card ->
            animateCardClick(card) {
                openWithAnimation(CheckingResistorsActivity.newIntent(requireContext()))
            }
        }

        binding.btnVideos.setOnClickListener { card ->
            animateCardClick(card) {
                openWithAnimation(Intent(requireContext(), MyVideoActivity::class.java))
            }
        }
    }

    private fun animateCardClick(view: View, onEnd: () -> Unit) {
        view.animate()
            .scaleX(0.95f)
            .scaleY(0.95f)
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

    private fun openCategoryActivity(type: String) {
        openWithAnimation(CategoryDetailsActivity.newIntent(requireContext(), type))
    }

    private fun openWithAnimation(intent: Intent) {
        val options = ActivityOptionsCompat.makeCustomAnimation(
            requireContext(),
            R.anim.sloar_enter,
            0
        )
        startActivity(intent, options.toBundle())
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
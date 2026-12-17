package com.ancolonam.ultra.view

import android.os.Bundle
import android.view.animation.OvershootInterpolator
import android.widget.Toast
import androidx.activity.OnBackPressedCallback
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import com.ancolonam.ultra.R
import com.ancolonam.ultra.adapters.MyVideoAdapter
import com.ancolonam.ultra.databinding.ActivityMyVideoBinding
import com.ancolonam.ultra.model.VideoItem
import com.ancolonam.ultra.util.WhooshSoundManager

class MyVideoActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMyVideoBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMyVideoBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setupRecyclerView()
        setupBackNavigation()
        playScreenAssemblyAnimation()
    }

    private fun setupRecyclerView() {
        val videoList = listOf(
            VideoItem("HOW TO INCREASE CELL PRODUCTION ?", R.drawable.solor_video, hasAds = true),
            VideoItem("SOLAR PANEL INSTALLATION GUIDE", R.drawable.solor_video, hasAds = false),
            VideoItem("BATTERY MAINTENANCE TIPS", R.drawable.battrey_video, hasAds = true),
            VideoItem("ELECTRICITY BASICS", R.drawable.electricityv_ideo, hasAds = false),
            VideoItem("CLEANING SOLAR PANELS SAFELY", R.drawable.solor_video, hasAds = true),
            VideoItem("CHOOSING THE RIGHT INVERTER", R.drawable.solor_video, hasAds = false)
        )

        binding.myVideoRecyclerView.layoutManager = LinearLayoutManager(this)
        binding.myVideoRecyclerView.adapter = MyVideoAdapter(videoList) { clickedVideo ->
            Toast.makeText(this, clickedVideo.title, Toast.LENGTH_SHORT).show()
        }
    }

    private fun playScreenAssemblyAnimation() {
        val density = resources.displayMetrics.density
        val distance = 90f * density

        binding.backIcon.alpha = 0f
        binding.backIcon.translationX = -distance

        binding.myVideoRecyclerView.post {
            WhooshSoundManager.playElectronicAssembly()

            binding.backIcon.animate()
                .alpha(1f)
                .translationX(0f)
                .setDuration(420)
                .setInterpolator(OvershootInterpolator(1.1f))
                .start()

            val count = binding.myVideoRecyclerView.childCount
            for (i in 0 until count) {
                val child = binding.myVideoRecyclerView.getChildAt(i) ?: continue
                child.alpha = 0f
                child.scaleX = 0.92f
                child.scaleY = 0.92f

                when (i % 3) {
                    0 -> child.translationX = distance
                    1 -> child.translationX = -distance
                    2 -> child.translationY = distance
                }

                child.animate()
                    .alpha(1f)
                    .translationX(0f)
                    .translationY(0f)
                    .scaleX(1f)
                    .scaleY(1f)
                    .setStartDelay(i * 65L)
                    .setDuration(450)
                    .setInterpolator(OvershootInterpolator(1.05f))
                    .start()
            }
        }
    }

    private fun setupBackNavigation() {
        binding.backIcon.setOnClickListener { closeWithAnimation() }
        onBackPressedDispatcher.addCallback(this, object : OnBackPressedCallback(true) {
            override fun handleOnBackPressed() {
                closeWithAnimation()
            }
        })
    }

    private fun closeWithAnimation() {
        finish()
        @Suppress("DEPRECATION")
        overridePendingTransition(0, R.anim.solar_exit)
    }
}
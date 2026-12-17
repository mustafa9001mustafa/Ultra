package com.ancolonam.ultra.view

import android.animation.ObjectAnimator
import android.animation.ValueAnimator
import android.content.Context
import android.graphics.Canvas
import android.graphics.Color
import android.graphics.DashPathEffect
import android.graphics.Paint
import android.graphics.Path
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.FrameLayout
import android.widget.Toast
import androidx.core.app.ActivityOptionsCompat
import androidx.core.graphics.toColorInt
import com.ancolonam.ultra.R
import com.ancolonam.ultra.databinding.ActivityCourseMapBinding
import com.ancolonam.ultra.model.CourseLevel1Repository
import com.ancolonam.ultra.model.CourseStation
import com.ancolonam.ultra.util.LessonSoundManager
import com.ancolonam.ultra.databinding.ItemMapStationNodeBinding
import com.ancolonam.ultra.util.WhooshSoundManager
import kotlin.math.sin

class CourseMapActivity : BaseActivity() {

    private lateinit var binding: ActivityCourseMapBinding
    private lateinit var stations: List<CourseStation>

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityCourseMapBinding.inflate(layoutInflater)
        setContentView(binding.root)

        stations = CourseLevel1Repository.getAllStations()
        binding.btnBackMap.setOnClickListener { finish() }
    }

    override fun onResume() {
        super.onResume()
        renderMapNodes()
    }

    private fun renderMapNodes() {
        binding.mapContainer.removeAllViews()

        val prefs = getSharedPreferences("ultra_course_prefs", Context.MODE_PRIVATE)
        val unlockedStation = prefs.getInt("level1_unlocked_station", 1)
        val completedCount = (unlockedStation - 1).coerceIn(0, stations.size)

        binding.tvProgressCount.text = "$completedCount / ${stations.size} ★"
        val currentStationObj = stations.firstOrNull { it.number == unlockedStation }
        binding.tvUltraBanner.text = if (completedCount >= stations.size) {
            getString(R.string.course_map_completed_all)
        } else {
            "${currentStationObj?.phaseTitleAr ?: ""}\n" +
                    getString(R.string.course_map_next_hint, unlockedStation, currentStationObj?.titleAr ?: "")
        }

        val density = resources.displayMetrics.density
        val screenWidth = resources.displayMetrics.widthPixels
        val stepHeight = (132 * density).toInt()
        val topPadding = (40 * density).toInt()
        val bottomPadding = (90 * density).toInt()
        val totalHeight = topPadding + (stations.size * stepHeight) + bottomPadding

        binding.mapContainer.layoutParams = FrameLayout.LayoutParams(
            ViewGroup.LayoutParams.MATCH_PARENT,
            totalHeight
        )

        val nodePoints = mutableListOf<Pair<Float, Float>>()
        val centerX = screenWidth / 2f
        val amplitude = screenWidth * 0.27f

        stations.forEachIndexed { index, _ ->
            val x = centerX + (sin(index * 0.85) * amplitude).toFloat()
            val y = topPadding + (index * stepHeight) + (45 * density)
            nodePoints.add(x to y)
        }

        val pathView = WindingRoadView(this, nodePoints, unlockedStation)
        pathView.layoutParams = FrameLayout.LayoutParams(
            ViewGroup.LayoutParams.MATCH_PARENT,
            totalHeight
        )
        binding.mapContainer.addView(pathView)

        val nodeSize = (74 * density).toInt()
        var currentTargetY = 0

        stations.forEachIndexed { index, station ->
            val (cx, cy) = nodePoints[index]
            val isCompleted = station.number < unlockedStation
            val isCurrent = station.number == unlockedStation
            val isLocked = station.number > unlockedStation

            if (isCurrent) {
                currentTargetY = (cy - (160 * density)).toInt().coerceAtLeast(0)
            }

            val nodeBinding = ItemMapStationNodeBinding.inflate(
                LayoutInflater.from(this),
                binding.mapContainer,
                false
            )

            nodeBinding.root.layoutParams = FrameLayout.LayoutParams(
                (185 * density).toInt(),
                ViewGroup.LayoutParams.WRAP_CONTENT
            ).apply {
                leftMargin = (cx - (92.5f * density)).toInt()
                topMargin = (cy - (nodeSize / 2f)).toInt()
            }

            nodeBinding.cardStationCircle.setCardBackgroundColor(
                when {
                    isCompleted -> "#16A34A".toColorInt()
                    isCurrent -> "#F59E0B".toColorInt()
                    else -> "#CBD5E1".toColorInt()
                }
            )

            if (isLocked) {
                nodeBinding.ivStationIcon.setImageResource(android.R.drawable.ic_lock_idle_lock)
                nodeBinding.ivStationIcon.setColorFilter("#475569".toColorInt())
            } else {
                nodeBinding.ivStationIcon.setImageResource(station.iconRes)
                if (station.number != 1 && station.number != 20) {
                    nodeBinding.ivStationIcon.setColorFilter(Color.WHITE)
                }
            }

            nodeBinding.tvStationBadge.text = if (isCompleted) "✓" else "${station.number}"
            nodeBinding.tvStationLabel.text = "${station.number}. ${station.titleAr}"
            nodeBinding.tvStationLabel.setTextColor(
                if (isLocked) "#64748B".toColorInt() else "#1E293B".toColorInt()
            )

            binding.mapContainer.addView(nodeBinding.root)

            if (isCurrent) {
                ObjectAnimator.ofFloat(nodeBinding.cardStationCircle, "scaleX", 1f, 1.09f, 1f).apply {
                    duration = 1100
                    repeatCount = ValueAnimator.INFINITE
                    start()
                }
                ObjectAnimator.ofFloat(nodeBinding.cardStationCircle, "scaleY", 1f, 1.09f, 1f).apply {
                    duration = 1100
                    repeatCount = ValueAnimator.INFINITE
                    start()
                }
            }

            nodeBinding.cardStationCircle.setOnClickListener {
                if (isLocked) {
                    LessonSoundManager.playWrong()
                    ObjectAnimator.ofFloat(
                        nodeBinding.root,
                        "translationX",
                        0f, -16f, 16f, -12f, 12f, 0f
                    ).setDuration(350).start()
                    Toast.makeText(
                        this,
                        getString(R.string.station_locked_toast, station.number - 1),
                        Toast.LENGTH_SHORT
                    ).show()
                } else {
                    WhooshSoundManager.playOnboardingWhoosh()
                    val intent = CourseStationPlayActivity.newIntent(this, station.number)
                    val opts = ActivityOptionsCompat.makeCustomAnimation(
                        this,
                        R.anim.sloar_enter,
                        0
                    )
                    startActivity(intent, opts.toBundle())
                }
            }
        }

        binding.scrollViewMap.post {
            binding.scrollViewMap.smoothScrollTo(0, currentTargetY)
        }
    }

    private class WindingRoadView(
        context: Context,
        private val points: List<Pair<Float, Float>>,
        private val unlockedStation: Int
    ) : View(context) {

        private val completedPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
            color = "#16A34A".toColorInt()
            style = Paint.Style.STROKE
            strokeWidth = 10f * resources.displayMetrics.density
            strokeCap = Paint.Cap.ROUND
        }

        private val lockedPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
            color = "#CBD5E1".toColorInt()
            style = Paint.Style.STROKE
            strokeWidth = 9f * resources.displayMetrics.density
            strokeCap = Paint.Cap.ROUND
            pathEffect = DashPathEffect(floatArrayOf(24f, 18f), 0f)
        }

        override fun onDraw(canvas: Canvas) {
            super.onDraw(canvas)
            if (points.size < 2) return

            for (i in 0 until points.size - 1) {
                val (x1, y1) = points[i]
                val (x2, y2) = points[i + 1]
                val midY = (y1 + y2) / 2f

                val segmentPath = Path().apply {
                    moveTo(x1, y1)
                    cubicTo(x1, midY, x2, midY, x2, y2)
                }

                val isSegmentUnlocked = (i + 1) < unlockedStation
                canvas.drawPath(segmentPath, if (isSegmentUnlocked) completedPaint else lockedPaint)
            }
        }
    }
}
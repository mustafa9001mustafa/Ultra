package com.ancolonam.ultra.view

import android.animation.ObjectAnimator
import android.content.Context
import android.content.Intent
import android.media.AudioAttributes
import android.media.AudioFormat
import android.media.AudioTrack
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import android.view.DragEvent
import android.view.LayoutInflater
import android.view.View
import android.widget.FrameLayout
import androidx.core.graphics.toColorInt
import androidx.recyclerview.widget.LinearLayoutManager
import com.ancolonam.ultra.R
import com.ancolonam.ultra.adapters.ColumnMatchAdapter
import com.ancolonam.ultra.adapters.MatchCellUiModel
import com.ancolonam.ultra.adapters.StationOptionUiModel
import com.ancolonam.ultra.adapters.StationOptionsAdapter
import com.ancolonam.ultra.databinding.ActivityCourseStationPlayBinding
import com.ancolonam.ultra.databinding.ItemWorkshopPieceBinding
import com.ancolonam.ultra.model.CourseLevel1Repository
import com.ancolonam.ultra.model.CourseStation
import com.ancolonam.ultra.model.MultimeterDialMode
import com.ancolonam.ultra.model.StationEngineType
import com.ancolonam.ultra.util.LessonSoundManager
import kotlin.math.PI
import kotlin.math.exp
import kotlin.math.sin
import kotlin.random.Random

class CourseStationPlayActivity : BaseActivity() {

    private lateinit var binding: ActivityCourseStationPlayBinding
    private lateinit var station: CourseStation

    private var selectedDial: MultimeterDialMode = MultimeterDialMode.DC_VOLT
    private var isCompleted = false
    private var isExploded = false
    private var polarityFixed = false

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityCourseStationPlayBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val stationNumber = intent.getIntExtra(EXTRA_STATION_NUMBER, 1)
        station = CourseLevel1Repository.getAllStations()
            .firstOrNull { it.number == stationNumber }
            ?: CourseLevel1Repository.getAllStations().first()

        setupHeaderAndNavigation()
        bindStationEngine()
    }

    private fun setupHeaderAndNavigation() {
        binding.btnCloseStation.setOnClickListener { finish() }
        binding.tvHeaderStationTitle.text = getString(
            R.string.station_header_format,
            station.number,
            station.phaseTitleAr
        )
        binding.tvUltraSpeech.text = station.ultraIntroAr
        binding.tvTaskTitle.text = station.titleAr
        binding.tvTaskPrompt.text = station.taskPromptAr

        binding.rvStationOptions.layoutManager = LinearLayoutManager(this)
        binding.rvMatchLeft.layoutManager = LinearLayoutManager(this)
        binding.rvMatchRight.layoutManager = LinearLayoutManager(this)
        binding.rvMultimeterDials.layoutManager = LinearLayoutManager(this)

        binding.btnContinueStation.text = if (station.number == 20) {
            getString(R.string.btn_view_certificate)
        } else {
            getString(R.string.btn_next_station)
        }

        binding.btnContinueStation.setOnClickListener {
            if (station.number == 20) {
                binding.certificateOverlay.visibility = View.VISIBLE
            } else {
                completeStationAndExit()
            }
        }

        binding.btnClaimCertificate.setOnClickListener {
            completeStationAndExit()
        }
    }

    private fun bindStationEngine() {
        when (station.engineType) {
            StationEngineType.WORKSHOP_SEARCH -> setupWorkshopEngine()
            StationEngineType.HOTSPOT_LABEL -> setupHotspotEngine()
            StationEngineType.DRAG_AND_DROP -> setupDragDropEngine()
            StationEngineType.COLUMN_MATCH -> setupColumnMatchEngine()
            StationEngineType.CIRCUIT_LAB -> setupCircuitLabEngine()
            StationEngineType.MULTIMETER_SIM -> setupMultimeterEngine()
        }
    }

    private fun markStationSolved() {
        if (isCompleted) return
        isCompleted = true
        LessonSoundManager.playComplete()
        binding.cardUltraDialog.setCardBackgroundColor("#DCFCE7".toColorInt())
        binding.tvUltraSpeech.setTextColor("#14532D".toColorInt())
        binding.tvUltraSpeech.text = station.successExplanationAr
        binding.btnContinueStation.visibility = View.VISIBLE
    }

    private fun setupWorkshopEngine() {
        binding.sectionWorkshop.visibility = View.VISIBLE
        binding.rvStationOptions.visibility = View.GONE

        val foundIds = mutableSetOf<Int>()
        binding.tvWorkshopCounter.text = getString(
            R.string.workshop_found_counter,
            0,
            station.workshopItems.size
        )

        val d = resources.displayMetrics.density
        val roomW = resources.displayMetrics.widthPixels - (32 * d).toInt()
        val roomH = (390 * d).toInt()
        val boxW = (76 * d).toInt()
        val boxH = (66 * d).toInt()

        station.workshopItems.forEach { item ->
            val pieceBinding = ItemWorkshopPieceBinding.inflate(
                LayoutInflater.from(this),
                binding.workshopRoomCanvas,
                false
            )
            pieceBinding.ivWorkshopIcon.setImageResource(item.iconRes)
            pieceBinding.tvWorkshopName.text = item.nameAr

            val params = FrameLayout.LayoutParams(boxW, FrameLayout.LayoutParams.WRAP_CONTENT).apply {
                leftMargin = ((roomW - boxW) * item.xPercent).toInt()
                topMargin = ((roomH - boxH) * item.yPercent).toInt()
            }
            binding.workshopRoomCanvas.addView(pieceBinding.root, params)

            pieceBinding.root.setOnClickListener {
                if (foundIds.contains(item.id)) return@setOnClickListener
                foundIds.add(item.id)
                LessonSoundManager.playComplete()
                pieceBinding.ivWorkshopIcon.setColorFilter("#4ADE80".toColorInt())
                pieceBinding.root.animate().scaleX(1.18f).scaleY(1.18f).setDuration(150).withEndAction {
                    pieceBinding.root.animate().scaleX(1f).scaleY(1f).setDuration(150).start()
                }.start()

                binding.tvWorkshopCounter.text = getString(
                    R.string.workshop_found_counter,
                    foundIds.size,
                    station.workshopItems.size
                )
                binding.cardUltraDialog.setCardBackgroundColor("#E0F2FE".toColorInt())
                binding.tvUltraSpeech.setTextColor("#0C4A6E".toColorInt())
                binding.tvUltraSpeech.text = "${item.nameAr}: ${item.infoAr}"

                if (foundIds.size == station.workshopItems.size) {
                    markStationSolved()
                }
            }
        }
    }

    private fun setupHotspotEngine() {
        binding.sectionHotspotLabel.visibility = View.VISIBLE
        binding.tvPlateHeader.text = station.labelHeaderAr
        binding.tvPlateSpecs.text = station.labelSpecsAr

        var roundIdx = 0
        lateinit var adapter: StationOptionsAdapter

        fun loadRound() {
            if (roundIdx >= station.hotspotQuestions.size) {
                binding.rvStationOptions.visibility = View.GONE
                markStationSolved()
                return
            }
            val q = station.hotspotQuestions[roundIdx]
            binding.tvHotspotQuestion.text = q.promptAr
            val models = q.badges.mapIndexed { idx, text ->
                StationOptionUiModel(id = idx, title = text)
            }
            adapter.updateItems(models)
        }

        adapter = StationOptionsAdapter(emptyList()) { _, item, view ->
            val q = station.hotspotQuestions.getOrNull(roundIdx) ?: return@StationOptionsAdapter
            if (item.id == q.correctBadgeIndex) {
                LessonSoundManager.playComplete()
                binding.cardUltraDialog.setCardBackgroundColor("#DCFCE7".toColorInt())
                binding.tvUltraSpeech.setTextColor("#14532D".toColorInt())
                binding.tvUltraSpeech.text = q.explanationAr
                roundIdx++
                loadRound()
            } else {
                LessonSoundManager.playWrong()
                ObjectAnimator.ofFloat(view, "translationX", 0f, -15f, 15f, 0f).setDuration(280).start()
                binding.cardUltraDialog.setCardBackgroundColor("#FEF3C7".toColorInt())
                binding.tvUltraSpeech.setTextColor("#92400E".toColorInt())
                binding.tvUltraSpeech.text = getString(R.string.hotspot_wrong_hint)
            }
        }

        binding.rvStationOptions.adapter = adapter
        loadRound()
    }

    private fun setupDragDropEngine() {
        binding.cardDragDropZone.visibility = View.VISIBLE
        var roundIdx = 0
        lateinit var adapter: StationOptionsAdapter

        fun evaluateChoice(choiceId: Int) {
            val round = station.dragRounds.getOrNull(roundIdx) ?: return
            if (choiceId == round.correctChoiceIndex) {
                LessonSoundManager.playComplete()
                binding.cardUltraDialog.setCardBackgroundColor("#DCFCE7".toColorInt())
                binding.tvUltraSpeech.setTextColor("#14532D".toColorInt())
                binding.tvUltraSpeech.text = round.explanationAr
                roundIdx++
                if (roundIdx >= station.dragRounds.size) {
                    binding.rvStationOptions.visibility = View.GONE
                    markStationSolved()
                } else {
                    val nextRound = station.dragRounds[roundIdx]
                    binding.ivDropTargetIcon.setImageResource(nextRound.targetIconRes)
                    binding.tvDropTargetHint.text = getString(R.string.drag_drop_hint, nextRound.targetTitleAr)
                    adapter.updateItems(
                        nextRound.choices.mapIndexed { i, label ->
                            StationOptionUiModel(id = i, title = "⠿  $label", isDraggable = true, bgColorHex = "#05056E")
                        }
                    )
                }
            } else {
                LessonSoundManager.playWrong()
                ObjectAnimator.ofFloat(binding.cardDragDropZone, "translationX", 0f, -16f, 16f, 0f)
                    .setDuration(300).start()
                binding.cardUltraDialog.setCardBackgroundColor("#FEE2E2".toColorInt())
                binding.tvUltraSpeech.setTextColor("#991B1B".toColorInt())
                binding.tvUltraSpeech.text = getString(R.string.drag_wrong_hint)
            }
        }

        binding.cardDragDropZone.setOnDragListener { _, event ->
            when (event.action) {
                DragEvent.ACTION_DRAG_ENTERED -> {
                    binding.cardDragDropZone.setCardBackgroundColor("#C7D2FE".toColorInt())
                    true
                }
                DragEvent.ACTION_DRAG_EXITED -> {
                    binding.cardDragDropZone.setCardBackgroundColor("#E0E7FF".toColorInt())
                    true
                }
                DragEvent.ACTION_DROP -> {
                    binding.cardDragDropZone.setCardBackgroundColor("#E0E7FF".toColorInt())
                    val droppedIdx = event.clipData.getItemAt(0).text.toString().toIntOrNull() ?: -1
                    evaluateChoice(droppedIdx)
                    true
                }
                else -> true
            }
        }

        val firstRound = station.dragRounds.firstOrNull() ?: return
        binding.ivDropTargetIcon.setImageResource(firstRound.targetIconRes)
        binding.tvDropTargetHint.text = getString(R.string.drag_drop_hint, firstRound.targetTitleAr)

        adapter = StationOptionsAdapter(
            firstRound.choices.mapIndexed { i, label ->
                StationOptionUiModel(id = i, title = "⠿  $label", isDraggable = true, bgColorHex = "#05056E")
            }
        ) { _, item, _ ->
            evaluateChoice(item.id)
        }
        binding.rvStationOptions.adapter = adapter
    }

    private fun setupColumnMatchEngine() {
        binding.sectionColumnMatch.visibility = View.VISIBLE
        binding.rvStationOptions.visibility = View.GONE

        var selectedLeftPairId: Int? = null
        var matchedCount = 0

        val leftModels = station.matchPairs.mapIndexed { idx, pair ->
            MatchCellUiModel(pairId = idx, text = pair.leftText)
        }
        val rightModels = station.matchPairs.mapIndexed { idx, pair ->
            MatchCellUiModel(pairId = idx, text = pair.rightText)
        }.shuffled()

        lateinit var leftAdapter: ColumnMatchAdapter
        lateinit var rightAdapter: ColumnMatchAdapter

        leftAdapter = ColumnMatchAdapter(leftModels, "#05056E") { pos, cell, _ ->
            if (cell.isMatched) return@ColumnMatchAdapter
            selectedLeftPairId = cell.pairId
            leftAdapter.setSelected(pos)
        }

        rightAdapter = ColumnMatchAdapter(rightModels, "#1E293B") { _, cell, view ->
            val leftId = selectedLeftPairId ?: return@ColumnMatchAdapter
            if (cell.isMatched) return@ColumnMatchAdapter

            if (leftId == cell.pairId) {
                LessonSoundManager.playComplete()
                leftAdapter.markMatchedByPairId(leftId)
                rightAdapter.markMatchedByPairId(cell.pairId)
                selectedLeftPairId = null
                matchedCount++
                if (matchedCount == station.matchPairs.size) {
                    markStationSolved()
                }
            } else {
                LessonSoundManager.playWrong()
                ObjectAnimator.ofFloat(view, "translationX", 0f, -14f, 14f, 0f).setDuration(280).start()
            }
        }

        binding.rvMatchLeft.adapter = leftAdapter
        binding.rvMatchRight.adapter = rightAdapter
    }

    private fun setupCircuitLabEngine() {
        binding.cardCircuitBoard.visibility = View.VISIBLE
        val completedSteps = mutableSetOf<Int>()
        val totalRequired = station.labOptions.count { it.isCorrect }

        val models = station.labOptions.mapIndexed { idx, opt ->
            StationOptionUiModel(id = idx, title = opt.labelAr)
        }

        lateinit var adapter: StationOptionsAdapter
        adapter = StationOptionsAdapter(models) { pos, item, _ ->
            val opt = station.labOptions[item.id]
            if (opt.isDangerousShort) {
                playExplosionSound()
                binding.cardCircuitBoard.setCardBackgroundColor("#7F1D1D".toColorInt())
                binding.tvCircuitBoardStatus.setTextColor("#FACC15".toColorInt())
                binding.tvCircuitBoardStatus.text = opt.statusReadingAr
                ObjectAnimator.ofFloat(binding.cardCircuitBoard, "translationX", 0f, -24f, 24f, 0f)
                    .setDuration(400).start()
                binding.cardUltraDialog.setCardBackgroundColor("#FEE2E2".toColorInt())
                binding.tvUltraSpeech.setTextColor("#991B1B".toColorInt())
                binding.tvUltraSpeech.text = opt.ultraFeedbackAr
            } else if (opt.isCorrect) {
                LessonSoundManager.playComplete()
                completedSteps.add(item.id)
                adapter.updateSingleColor(pos, "#16A34A")
                binding.cardCircuitBoard.setCardBackgroundColor("#064E3B".toColorInt())
                binding.tvCircuitBoardStatus.setTextColor("#A7F3D0".toColorInt())
                binding.tvCircuitBoardStatus.text = opt.statusReadingAr
                binding.cardUltraDialog.setCardBackgroundColor("#E0F2FE".toColorInt())
                binding.tvUltraSpeech.setTextColor("#0C4A6E".toColorInt())
                binding.tvUltraSpeech.text = opt.ultraFeedbackAr

                if (completedSteps.size >= totalRequired) {
                    markStationSolved()
                }
            }
        }

        binding.rvStationOptions.adapter = adapter
    }

    private fun setupMultimeterEngine() {
        binding.sectionMultimeter.visibility = View.VISIBLE
        binding.rvStationOptions.visibility = View.GONE

        binding.ivMeterTarget.setImageResource(station.targetImageRes)
        binding.tvMeterTargetName.text = getString(R.string.meter_target_label, station.targetComponentNameAr)
        binding.tvLcdSubMode.text = getString(R.string.meter_mode_label, selectedDial.labelAr)

        val dialEntries = MultimeterDialMode.entries
        fun buildDialModels(): List<StationOptionUiModel> = dialEntries.mapIndexed { idx, mode ->
            val isSelected = mode == selectedDial
            StationOptionUiModel(
                id = idx,
                title = mode.labelAr,
                bgColorHex = if (isSelected) "#2563EB" else "#334155",
                textColorHex = if (isSelected) "#FFFFFF" else "#E2E8F0"
            )
        }

        lateinit var dialAdapter: StationOptionsAdapter
        dialAdapter = StationOptionsAdapter(buildDialModels()) { _, item, _ ->
            if (isCompleted || isExploded) return@StationOptionsAdapter
            selectedDial = dialEntries[item.id]
            binding.tvLcdSubMode.text = getString(R.string.meter_mode_label, selectedDial.labelAr)
            binding.tvLcdDisplay.text = "0.00"
            dialAdapter.updateItems(buildDialModels())
        }
        binding.rvMultimeterDials.adapter = dialAdapter

        binding.btnMeterSwapPolarity.visibility = if (station.hasPolarityTrap) View.VISIBLE else View.GONE
        binding.btnMeterSwapPolarity.setOnClickListener {
            polarityFixed = true
            LessonSoundManager.playComplete()
            binding.tvLcdDisplay.text = station.expectedReading
            markStationSolved()
        }

        binding.btnMeterProbe.setOnClickListener {
            if (isCompleted || isExploded) return@setOnClickListener
            evaluateMultimeterProbe()
        }
    }

    private fun evaluateMultimeterProbe() {
        when {
            selectedDial == station.requiredDial -> {
                if (station.hasPolarityTrap && !polarityFixed) {
                    LessonSoundManager.playWrong()
                    binding.tvLcdDisplay.text = "-38.4 V DC"
                    binding.cardUltraDialog.setCardBackgroundColor("#FEF3C7".toColorInt())
                    binding.tvUltraSpeech.setTextColor("#92400E".toColorInt())
                    binding.tvUltraSpeech.text = getString(R.string.polarity_reversed_hint)
                } else {
                    binding.tvLcdDisplay.text = station.expectedReading
                    markStationSolved()
                }
            }

            station.fatalDials.contains(selectedDial) -> {
                triggerMultimeterExplosion()
            }

            else -> {
                LessonSoundManager.playWrong()
                binding.tvLcdDisplay.text = "Err / 0.00"
                ObjectAnimator.ofFloat(binding.cardMultimeterBody, "translationX", 0f, -18f, 18f, 0f)
                    .setDuration(350).start()
                binding.cardUltraDialog.setCardBackgroundColor("#FEF3C7".toColorInt())
                binding.tvUltraSpeech.setTextColor("#92400E".toColorInt())
                binding.tvUltraSpeech.text = station.nonFatalHintsAr[selectedDial]
                    ?: getString(R.string.meter_wrong_mode_hint)
            }
        }
    }

    private fun triggerMultimeterExplosion() {
        isExploded = true
        playExplosionSound()
        binding.tvLcdDisplay.text = "💥 SHORT! 💥"

        ObjectAnimator.ofFloat(
            binding.rootStationFrame,
            "translationX",
            0f, -35f, 35f, -30f, 30f, -20f, 20f, 0f
        ).setDuration(550).start()

        binding.explosionOverlay.alpha = 0f
        binding.explosionOverlay.visibility = View.VISIBLE
        binding.explosionOverlay.animate().alpha(1f).setDuration(220).start()

        Handler(Looper.getMainLooper()).postDelayed({
            if (!isFinishing) {
                finish()
            }
        }, 2800L)
    }

    private fun playExplosionSound() {
        Thread {
            try {
                val sampleRate = 44100
                val durationMs = 750
                val numSamples = (sampleRate * durationMs) / 1000
                val buffer = ShortArray(numSamples)
                val random = Random(System.nanoTime())

                var lowPass = 0f
                for (i in 0 until numSamples) {
                    val t = i.toFloat() / numSamples
                    val env = exp(-4.2f * t)
                    val white = random.nextFloat() * 2f - 1f
                    lowPass += 0.18f * (white - lowPass)
                    val crackle = if (random.nextFloat() > 0.92f) (random.nextFloat() * 2f - 1f) * 0.9f else 0f
                    val boom = sin(2.0 * PI * 65.0 * t).toFloat() * 0.6f
                    val sample = ((lowPass + crackle + boom) * env * 0.9f * Short.MAX_VALUE)
                        .toInt()
                        .coerceIn(Short.MIN_VALUE.toInt(), Short.MAX_VALUE.toInt())
                    buffer[i] = sample.toShort()
                }

                val track = AudioTrack.Builder()
                    .setAudioAttributes(
                        AudioAttributes.Builder()
                            .setUsage(AudioAttributes.USAGE_ASSISTANCE_SONIFICATION)
                            .setContentType(AudioAttributes.CONTENT_TYPE_SONIFICATION)
                            .build()
                    )
                    .setAudioFormat(
                        AudioFormat.Builder()
                            .setEncoding(AudioFormat.ENCODING_PCM_16BIT)
                            .setSampleRate(sampleRate)
                            .setChannelMask(AudioFormat.CHANNEL_OUT_MONO)
                            .build()
                    )
                    .setBufferSizeInBytes(buffer.size * 2)
                    .setTransferMode(AudioTrack.MODE_STATIC)
                    .build()

                track.write(buffer, 0, buffer.size)
                track.play()
                Thread.sleep(durationMs.toLong() + 80L)
                track.release()
            } catch (_: Exception) {
            }
        }.start()
    }

    private fun completeStationAndExit() {
        val prefs = getSharedPreferences("ultra_course_prefs", Context.MODE_PRIVATE)
        val currentUnlocked = prefs.getInt("level1_unlocked_station", 1)

        if (station.number >= currentUnlocked) {
            prefs.edit().putInt("level1_unlocked_station", station.number + 1).apply()
        }

        if (station.number >= 20) {
            val unlockedLevel = prefs.getInt("unlocked_course_level", 1)
            if (unlockedLevel < 2) {
                prefs.edit().putInt("unlocked_course_level", 2).apply()
            }
        }

        finish()
    }

    companion object {
        private const val EXTRA_STATION_NUMBER = "extra_station_number"

        fun newIntent(context: Context, stationNumber: Int): Intent {
            return Intent(context, CourseStationPlayActivity::class.java).apply {
                putExtra(EXTRA_STATION_NUMBER, stationNumber)
            }
        }
    }
}
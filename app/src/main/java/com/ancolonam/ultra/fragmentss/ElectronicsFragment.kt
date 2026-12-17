package com.ancolonam.ultra.fragmentss

import android.animation.ObjectAnimator
import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.Toast
import androidx.core.app.ActivityOptionsCompat
import androidx.core.graphics.toColorInt
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.GridLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.ancolonam.ultra.Preference.AppPreferences
import com.ancolonam.ultra.R
import com.ancolonam.ultra.adapters.ElectronicsGridAdapter
import com.ancolonam.ultra.databinding.FragmentElectronicsBinding
import com.ancolonam.ultra.model.CategoryItem
import com.ancolonam.ultra.util.LessonSoundManager
import com.ancolonam.ultra.view.CompetitionActivity
import com.ancolonam.ultra.view.LessonActivity

class ElectronicsFragment : Fragment() {

    private var _binding: FragmentElectronicsBinding? = null
    private val binding get() = _binding!!

    private lateinit var easyAdapter: ElectronicsGridAdapter
    private lateinit var mediumAdapter: ElectronicsGridAdapter
    private lateinit var hardAdapter: ElectronicsGridAdapter
    private val componentKeyMap = mutableMapOf<String, String>()

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentElectronicsBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        setupLevelsData()
        setupCardToggles()
        setupSearch()
        setupBeginnerToggle()
        setupLockOverlay()
        updateCompetitionLevelsUI()
    }

    override fun onResume() {
        super.onResume()
        updateCompetitionLevelsUI()
    }

    private fun setupLockOverlay() {
        binding.electronicsLockOverlay.setOnClickListener {
            LessonSoundManager.playWrong()
            shakeLockViews()
        }
    }

    private fun shakeLockViews() {
        ObjectAnimator.ofFloat(
            binding.ivElectronicsLock,
            "translationX",
            0f, -22f, 22f, -18f, 18f, -10f, 10f, 0f
        ).apply {
            duration = 420
            start()
        }

        ObjectAnimator.ofFloat(
            binding.ivElectronicsLock,
            "rotation",
            0f, -14f, 14f, -10f, 10f, 0f
        ).apply {
            duration = 420
            start()
        }

        ObjectAnimator.ofFloat(
            binding.imgLockAppLogo,
            "translationX",
            0f, -12f, 12f, -8f, 8f, 0f
        ).apply {
            duration = 380
            start()
        }
    }

    private fun updateCompetitionLevelsUI() {
        val unlockedLevel = AppPreferences.getQuizUnlockedLevel(requireContext())

        val isElectronicsLocked = unlockedLevel <= 1
        binding.electronicsLockOverlay.visibility = if (isElectronicsLocked) View.VISIBLE else View.GONE

        val levelConfigs = listOf(
            Triple(1, binding.btnCompLevel1, Pair(R.string.comp_level_1_title, binding.tvCompLevel1Title to binding.tvCompLevel1Status)),
            Triple(2, binding.btnCompLevel2, Pair(R.string.comp_level_2_title, binding.tvCompLevel2Title to binding.tvCompLevel2Status)),
            Triple(3, binding.btnCompLevel3, Pair(R.string.comp_level_3_title, binding.tvCompLevel3Title to binding.tvCompLevel3Status))
        )

        val questionCounts = mapOf(1 to 30, 2 to 35, 3 to 35)

        levelConfigs.forEach { (lvl, rowView, config) ->
            val (titleRes, views) = config
            val (titleTv, statusTv) = views
            val totalQ = questionCounts[lvl] ?: 30
            val bestScore = AppPreferences.getQuizBestScore(lvl, requireContext())
            val isUnlocked = lvl <= unlockedLevel

            titleTv.setText(titleRes)

            if (isUnlocked) {
                rowView.alpha = 1.0f
                statusTv.setTextColor("#16A34A".toColorInt())
                statusTv.text = if (bestScore > 0) {
                    "$bestScore / $totalQ"
                } else {
                    getString(R.string.comp_start)
                }
                rowView.setOnClickListener {
                    startActivity(CompetitionActivity.newIntent(requireContext(), lvl))
                }
            } else {
                rowView.alpha = 0.55f
                statusTv.setTextColor("#64748B".toColorInt())
                statusTv.setText(R.string.comp_locked)
                rowView.setOnClickListener {
                    Toast.makeText(
                        requireContext(),
                        getString(R.string.comp_unlock_hint, lvl - 1),
                        Toast.LENGTH_SHORT
                    ).show()
                }
            }
        }
    }

    private fun setupBeginnerToggle() {
        var isExpanded = false
        binding.layoutBeginnerContent.visibility = View.GONE
        binding.btnToggleBeginner.setImageResource(android.R.drawable.ic_input_add)

        val toggleAction = View.OnClickListener {
            isExpanded = !isExpanded
            if (isExpanded) {
                binding.layoutBeginnerContent.alpha = 0f
                binding.layoutBeginnerContent.visibility = View.VISIBLE
                binding.layoutBeginnerContent.animate()
                    .alpha(1f)
                    .setDuration(250)
                    .start()
                binding.btnToggleBeginner.setImageResource(android.R.drawable.ic_menu_close_clear_cancel)
            } else {
                binding.layoutBeginnerContent.visibility = View.GONE
                binding.btnToggleBeginner.setImageResource(android.R.drawable.ic_input_add)
            }
        }

        binding.cardBeginnerLevel.setOnClickListener(toggleAction)
        binding.btnToggleBeginner.setOnClickListener(toggleAction)
    }

    private fun createComponent(key: String, titleRes: Int, iconRes: Int, hasAds: Boolean): CategoryItem {
        val localizedTitle = getString(titleRes)
        componentKeyMap[localizedTitle] = key
        return CategoryItem(localizedTitle, iconRes, hasAds = hasAds, showArrow = false)
    }

    private fun setupLevelsData() {
        componentKeyMap.clear()

        val easyList = listOf(
            createComponent("DIODE", R.string.diode, R.drawable.ic_elec_led, false),
            createComponent("RESISTOR", R.string.resistor, R.drawable.ic_elec_resistor, false),
            createComponent("FUSE", R.string.fuse, R.drawable.ic_elec_fuse, false),
            createComponent("CAPACITORS", R.string.capacitors, R.drawable.ic_elec_capacitor, false),
            createComponent("DIODE BRIDGE", R.string.bridge, R.drawable.ic_elec_diode_bridge, true),
            createComponent("LED", R.string.led, R.drawable.ic_elec_led, false),
            createComponent("SWITCH", R.string.switch_component, R.drawable.ic_elec_switch, false)
        )

        val mediumList = listOf(
            createComponent("ZENER DIODE", R.string.zener_diode, R.drawable.ic_elec_zener, true),
            createComponent("LDR", R.string.ldr, R.drawable.ic_elec_ldr, false),
            createComponent("RELAY", R.string.relay, R.drawable.ic_elec_relay, false),
            createComponent("NTC", R.string.ntc, R.drawable.ic_elec_ntc, false),
            createComponent("COILS", R.string.coils, R.drawable.ic_elec_coils, false),
            createComponent("INDUCTORS", R.string.inductors, R.drawable.ic_elec_inductor, false),
            createComponent("THERMISTOR", R.string.thermistor, R.drawable.ic_elec_thermistor, false)
        )

        val hardList = listOf(
            createComponent("IC", R.string.ic, R.drawable.ic_elec_ic, true),
            createComponent("IGBT", R.string.igbt, R.drawable.ic_elec_igbt, false),
            createComponent("MOSFET", R.string.mosfet, R.drawable.ic_elec_mosfet, false),
            createComponent("TRANSFORMER", R.string.transformer, R.drawable.ic_elec_transformer, false),
            createComponent("AMPLIFIER", R.string.amplifier, R.drawable.ic_elec_amplifier, false),
            createComponent("VARISTOR", R.string.varistor, R.drawable.ic_elec_varistor, false)
        )

        easyAdapter = ElectronicsGridAdapter(easyList) { handleItemClick(it) }
        mediumAdapter = ElectronicsGridAdapter(mediumList) { handleItemClick(it) }
        hardAdapter = ElectronicsGridAdapter(hardList) { handleItemClick(it) }

        binding.rvEasy.apply {
            layoutManager = GridLayoutManager(requireContext(), 3)
            adapter = easyAdapter
        }

        binding.rvMedium.apply {
            layoutManager = GridLayoutManager(requireContext(), 3)
            adapter = mediumAdapter
        }

        binding.rvHard.apply {
            layoutManager = GridLayoutManager(requireContext(), 3)
            adapter = hardAdapter
        }
    }

    private fun handleItemClick(item: CategoryItem) {
        val componentKey = componentKeyMap[item.title] ?: item.title
        val intent = LessonActivity.newIntent(requireContext(), componentKey)
        val options = ActivityOptionsCompat.makeCustomAnimation(
            requireContext(),
            R.anim.sloar_enter,
            0
        )
        startActivity(intent, options.toBundle())
    }

    private fun setupCardToggles() {
        bindToggle(binding.btnToggleEasy, binding.rvEasy)
        bindToggle(binding.btnToggleMedium, binding.rvMedium)
        bindToggle(binding.btnToggleHard, binding.rvHard)
    }

    private fun bindToggle(toggleIcon: ImageView, recyclerView: RecyclerView) {
        var isExpanded = true
        toggleIcon.setOnClickListener {
            isExpanded = !isExpanded
            if (isExpanded) {
                recyclerView.visibility = View.VISIBLE
                toggleIcon.setImageResource(android.R.drawable.ic_menu_close_clear_cancel)
            } else {
                recyclerView.visibility = View.GONE
                toggleIcon.setImageResource(android.R.drawable.ic_input_add)
            }
        }
    }

    private fun setupSearch() {
        binding.etSearchElectronics.addTextChangedListener(object : TextWatcher {
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}
            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {
                val query = s?.toString() ?: ""
                easyAdapter.filter(query)
                mediumAdapter.filter(query)
                hardAdapter.filter(query)
            }
            override fun afterTextChanged(s: Editable?) {}
        })
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
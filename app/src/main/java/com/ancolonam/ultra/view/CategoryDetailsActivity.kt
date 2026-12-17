package com.ancolonam.ultra.view

import android.content.Context
import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.Toast
import androidx.activity.OnBackPressedCallback
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import com.ancolonam.ultra.R
import com.ancolonam.ultra.adapters.CategoryDetailsAdapter
import com.ancolonam.ultra.databinding.ActivityCategoryDetailsBinding
import com.ancolonam.ultra.model.CategoryItem

class CategoryDetailsActivity : AppCompatActivity() {

    private lateinit var binding: ActivityCategoryDetailsBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityCategoryDetailsBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val categoryType = intent.getStringExtra(EXTRA_TYPE) ?: TYPE_SOLAR

        when (categoryType) {
            TYPE_SOLAR -> setupSolarData()
            TYPE_CABLE -> setupCableData()
            TYPE_BATTERY -> setupBatteryData()
        }

        setupSupportCard()
        setupBackNavigation()
    }

    private fun setupSupportCard() {
        binding.supportCard.setOnClickListener {
            Toast.makeText(this, getString(R.string.support_me), Toast.LENGTH_SHORT).show()
        }
    }

    private fun setupBackNavigation() {
        binding.backIcon.setOnClickListener {
            closeWithAnimation()
        }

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

    private fun setupSolarData() {
        binding.toolbarTitle.text = getString(R.string.solar)
        binding.infoCard2.visibility = View.GONE
        binding.tvInfo1.text = getString(R.string.solar_info_1)

        val solarList = listOf(
            CategoryItem(getString(R.string.monocrystalline), R.drawable.solar_panel, hasAds = true, showArrow = false),
            CategoryItem(getString(R.string.polycrystalline_upper), R.drawable.solar_panel, hasAds = false, showArrow = false),
            CategoryItem(getString(R.string.bifacial_panels), R.drawable.solar_panel, hasAds = false, showArrow = false),
            CategoryItem(getString(R.string.hjt), R.drawable.solar_panel, hasAds = true, showArrow = false),
            CategoryItem(getString(R.string.perc), R.drawable.solar_panel, hasAds = false, showArrow = false),
            CategoryItem(getString(R.string.thin_film_panels), R.drawable.solar_panel, hasAds = false, showArrow = false),
            CategoryItem(getString(R.string.pipv), R.drawable.solar_panel, hasAds = false, showArrow = false)
        )

        setupRecycler(solarList)
    }

    private fun setupCableData() {
        binding.toolbarTitle.text = getString(R.string.cable)
        binding.tvInfo1.text = getString(R.string.cable_info_1)

        binding.infoCard2.visibility = View.VISIBLE
        binding.tvInfo2.text = getString(R.string.cable_info_2)

        val cableList = listOf(
            CategoryItem(getString(R.string.dc_solar_cables), R.drawable.cables, hasAds = true, showArrow = true),
            CategoryItem(getString(R.string.building_wires), R.drawable.cables, hasAds = false, showArrow = true),
            CategoryItem(getString(R.string.flexible_cables), R.drawable.cables, hasAds = false, showArrow = true)
        )

        setupRecycler(cableList)
    }

    private fun setupBatteryData() {
        binding.toolbarTitle.text = getString(R.string.battery)
        binding.infoCard2.visibility = View.GONE
        binding.tvInfo1.text = getString(R.string.battery_info_1)

        val batteryList = listOf(
            CategoryItem(getString(R.string.battery_acid), R.drawable.car_battery, hasAds = false, showArrow = false),
            CategoryItem(getString(R.string.battery_agm), R.drawable.car_battery, hasAds = false, showArrow = false),
            CategoryItem(getString(R.string.battery_gel), R.drawable.car_battery, hasAds = false, showArrow = false),
            CategoryItem(getString(R.string.battery_carbon), R.drawable.car_battery, hasAds = true, showArrow = false),
            CategoryItem(getString(R.string.battery_tubular), R.drawable.car_battery, hasAds = false, showArrow = false),
            CategoryItem(getString(R.string.battery_lithium_ion), R.drawable.car_battery, hasAds = false, showArrow = false),
            CategoryItem(getString(R.string.battery_lithium_polymer), R.drawable.car_battery, hasAds = false, showArrow = false),
            CategoryItem(getString(R.string.battery_lifepo4), R.drawable.car_battery, hasAds = false, showArrow = false),
            CategoryItem(getString(R.string.battery_alkaline), R.drawable.car_battery, hasAds = true, showArrow = false),
            CategoryItem(getString(R.string.battery_nicd), R.drawable.car_battery, hasAds = false, showArrow = false)
        )

        setupRecycler(batteryList)
    }

    private fun setupRecycler(list: List<CategoryItem>) {
        binding.categoryRecyclerView.layoutManager = LinearLayoutManager(this)
        binding.categoryRecyclerView.adapter = CategoryDetailsAdapter(list) { clickedItem ->
            Toast.makeText(this, clickedItem.title, Toast.LENGTH_SHORT).show()
        }
    }

    companion object {
        private const val EXTRA_TYPE = "extra_category_type"
        const val TYPE_SOLAR = "SOLAR"
        const val TYPE_CABLE = "CABLE"
        const val TYPE_BATTERY = "BATTERY"

        fun newIntent(context: Context, type: String): Intent {
            return Intent(context, CategoryDetailsActivity::class.java).apply {
                putExtra(EXTRA_TYPE, type)
            }
        }
    }
}
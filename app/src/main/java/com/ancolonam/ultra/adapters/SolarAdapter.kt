package com.ancolonam.ultra.adapters

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.ancolonam.ultra.databinding.ItemSolarPanelBinding
import com.ancolonam.ultra.R

class SolarAdapter : RecyclerView.Adapter<SolarAdapter.SolarViewHolder>() {

    private val solarTypes = listOf(
        "Monocrystalline",
        "Polycrystalline",
        "Bifacial Panels",
        "HJT",
        "PERC",
        "Thin Film Panels",
        "PIPV"
    )

    inner class SolarViewHolder(private val binding: ItemSolarPanelBinding) :
        RecyclerView.ViewHolder(binding.root) {
        fun bind(solarType: String) {
            binding.solarType.text = solarType

            // تحديد اللوحات التي تحتوي على 'ADS' والألوان الخاصة بها
            when (solarType) {
                "Monocrystalline", "HJT", "PERC" -> {
                    binding.solarAds.visibility = View.VISIBLE
                    // خلفية رمادية باهتة ونص أبيض
                    binding.solarCard.setCardBackgroundColor(binding.root.context.getColor(R.color.bg_main))
                    binding.solarType.setTextColor(binding.root.context.getColor(R.color.text_white))
                }
                else -> {
                    binding.solarAds.visibility = View.GONE
                    // خلفية زرقاء داكنة ونص أبيض (الألواح القياسية)
                    binding.solarCard.setCardBackgroundColor(binding.root.context.getColor(R.color.card_main))
                    binding.solarType.setTextColor(binding.root.context.getColor(R.color.text_white))
                }
            }
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): SolarViewHolder {
        val binding = ItemSolarPanelBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
        return SolarViewHolder(binding)
    }

    override fun onBindViewHolder(holder: SolarViewHolder, position: Int) {
        holder.bind(solarTypes[position])
    }

    override fun getItemCount(): Int = solarTypes.size
}
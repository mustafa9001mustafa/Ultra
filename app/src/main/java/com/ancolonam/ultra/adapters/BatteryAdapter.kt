package com.ancolonam.ultra.adapters

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.ancolonam.ultra.databinding.ItemBatteryBinding

class BatteryAdapter : RecyclerView.Adapter<BatteryAdapter.BatteryViewHolder>() {

    private val batteryTypes = listOf(
        "Lead-Acid",
        "Lithium-Polymer",
        "Lithium-Ion",
        "Tubular",
        "Carbon",
        "Alkaline",
        "NiCd"
    )

    inner class BatteryViewHolder(private val binding: ItemBatteryBinding) :
        RecyclerView.ViewHolder(binding.root) {
        fun bind(batteryType: String) {
            binding.batteryType.text = batteryType
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): BatteryViewHolder {
        val binding = ItemBatteryBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
        return BatteryViewHolder(binding)
    }

    override fun onBindViewHolder(holder: BatteryViewHolder, position: Int) {
        holder.bind(batteryTypes[position])
    }

    override fun getItemCount(): Int = batteryTypes.size
}
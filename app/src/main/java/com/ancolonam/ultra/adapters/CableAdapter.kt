package com.ancolonam.ultra.adapters

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.ancolonam.ultra.databinding.ItemCableBinding

class CableAdapter : RecyclerView.Adapter<CableAdapter.CableViewHolder>() {

    private val cableTypes = listOf(
        "DC Solar Cables",
        "Building Wires",
        "Flexible Cables"
    )

    inner class CableViewHolder(private val binding: ItemCableBinding) :
        RecyclerView.ViewHolder(binding.root) {
        fun bind(cableType: String) {
            binding.cableType.text = cableType
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): CableViewHolder {
        val binding = ItemCableBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
        return CableViewHolder(binding)
    }

    override fun onBindViewHolder(holder: CableViewHolder, position: Int) {
        holder.bind(cableTypes[position])
    }

    override fun getItemCount(): Int = cableTypes.size
}
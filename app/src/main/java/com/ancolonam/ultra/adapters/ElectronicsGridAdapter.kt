package com.ancolonam.ultra.adapters

import android.graphics.Color
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.ancolonam.ultra.databinding.ItemElectronicGridBinding
import com.ancolonam.ultra.model.CategoryItem

class ElectronicsGridAdapter(
    private val originalList: List<CategoryItem>,
    private val onItemClick: (CategoryItem) -> Unit
) : RecyclerView.Adapter<ElectronicsGridAdapter.ViewHolder>() {

    private var filteredList: List<CategoryItem> = originalList

    inner class ViewHolder(private val binding: ItemElectronicGridBinding) :
        RecyclerView.ViewHolder(binding.root) {

        fun bind(item: CategoryItem) {
            binding.compTitle.text = item.title
            binding.compIcon.setImageResource(item.iconRes)

            if (item.hasAds) {
                binding.compAdsTag.visibility = View.VISIBLE
                binding.compCard.setCardBackgroundColor(Color.parseColor("#4A4A68"))
                binding.compIcon.alpha = 0.5f
                binding.compTitle.alpha = 0.5f
            } else {
                binding.compAdsTag.visibility = View.GONE
                binding.compCard.setCardBackgroundColor(Color.parseColor("#05056E"))
                binding.compIcon.alpha = 1.0f
                binding.compTitle.alpha = 1.0f
            }

            binding.root.setOnClickListener { onItemClick(item) }
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val binding = ItemElectronicGridBinding.inflate(
            LayoutInflater.from(parent.context), parent, false
        )
        return ViewHolder(binding)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        holder.bind(filteredList[position])
    }

    override fun getItemCount(): Int = filteredList.size

    fun filter(query: String) {
        filteredList = if (query.isBlank()) {
            originalList
        } else {
            originalList.filter { it.title.contains(query.trim(), ignoreCase = true) }
        }
        notifyDataSetChanged()
    }
}
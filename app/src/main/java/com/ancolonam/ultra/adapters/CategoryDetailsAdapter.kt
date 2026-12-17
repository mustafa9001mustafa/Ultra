package com.ancolonam.ultra.adapters

import android.graphics.Color
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.ancolonam.ultra.databinding.ItemCategoryComponentBinding
import com.ancolonam.ultra.model.CategoryItem

class CategoryDetailsAdapter(
    private val items: List<CategoryItem>,
    private val onItemClick: (CategoryItem) -> Unit
) : RecyclerView.Adapter<CategoryDetailsAdapter.ViewHolder>() {

    inner class ViewHolder(private val binding: ItemCategoryComponentBinding) :
        RecyclerView.ViewHolder(binding.root) {

        fun bind(item: CategoryItem) {
            binding.itemTitle.text = item.title
            binding.itemIcon.setImageResource(item.iconRes)

            // إظهار أو إخفاء السهم الجانبي (موجود في Cable فقط)
            binding.itemArrow.visibility = if (item.showArrow) View.VISIBLE else View.GONE

            // ضبط التصميم حسب وجود ADS كما في الصورة
            if (item.hasAds) {
                binding.itemAdsTag.visibility = View.VISIBLE
                binding.itemCard.setCardBackgroundColor(Color.parseColor("#4A4A68")) // اللون الباهت
                binding.itemTitle.alpha = 0.5f
                binding.itemIcon.alpha = 0.5f
            } else {
                binding.itemAdsTag.visibility = View.GONE
                binding.itemCard.setCardBackgroundColor(Color.parseColor("#05056E")) // الأزرق الداكن
                binding.itemTitle.alpha = 1.0f
                binding.itemIcon.alpha = 1.0f
            }

            binding.root.setOnClickListener {
                onItemClick(item)
            }
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val binding = ItemCategoryComponentBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
        return ViewHolder(binding)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        holder.bind(items[position])
    }

    override fun getItemCount(): Int = items.size
}
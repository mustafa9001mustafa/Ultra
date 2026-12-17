package com.ancolonam.ultra.adapters

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.core.graphics.toColorInt
import androidx.recyclerview.widget.RecyclerView
import com.ancolonam.ultra.databinding.ItemMatchColumnBinding

data class MatchCellUiModel(
    val pairId: Int,
    val text: String,
    var isSelected: Boolean = false,
    var isMatched: Boolean = false
)

class ColumnMatchAdapter(
    private val items: List<MatchCellUiModel>,
    private val defaultTextColorHex: String,
    private val onCellClick: (position: Int, cell: MatchCellUiModel, view: View) -> Unit
) : RecyclerView.Adapter<ColumnMatchAdapter.MatchViewHolder>() {

    inner class MatchViewHolder(val binding: ItemMatchColumnBinding) :
        RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): MatchViewHolder {
        val binding = ItemMatchColumnBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
        return MatchViewHolder(binding)
    }

    override fun onBindViewHolder(holder: MatchViewHolder, position: Int) {
        val cell = items[position]
        holder.binding.tvMatchText.text = cell.text
        holder.binding.tvMatchText.setTextColor(defaultTextColorHex.toColorInt())

        val bgColor = when {
            cell.isMatched -> "#DCFCE7"
            cell.isSelected -> "#DBEAFE"
            else -> "#FFFFFF"
        }
        holder.binding.cardMatchRoot.setCardBackgroundColor(bgColor.toColorInt())

        holder.binding.cardMatchRoot.setOnClickListener {
            onCellClick(holder.bindingAdapterPosition, cell, it)
        }
    }

    override fun getItemCount(): Int = items.size

    fun setSelected(position: Int) {
        items.forEachIndexed { index, cell ->
            cell.isSelected = (index == position && !cell.isMatched)
        }
        notifyDataSetChanged()
    }

    fun markMatchedByPairId(pairId: Int) {
        items.forEach { cell ->
            if (cell.pairId == pairId) {
                cell.isMatched = true
                cell.isSelected = false
            }
        }
        notifyDataSetChanged()
    }
}
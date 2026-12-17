package com.ancolonam.ultra.adapters

import android.content.ClipData
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.core.graphics.toColorInt
import androidx.recyclerview.widget.RecyclerView
import com.ancolonam.ultra.databinding.ItemStationOptionBinding

data class StationOptionUiModel(
    val id: Int,
    val title: String,
    val isDraggable: Boolean = false,
    var bgColorHex: String = "#1E40AF",
    var textColorHex: String = "#FFFFFF"
)

class StationOptionsAdapter(
    private var items: List<StationOptionUiModel>,
    private val onItemClicked: (position: Int, item: StationOptionUiModel, view: View) -> Unit
) : RecyclerView.Adapter<StationOptionsAdapter.OptionViewHolder>() {

    inner class OptionViewHolder(val binding: ItemStationOptionBinding) :
        RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): OptionViewHolder {
        val binding = ItemStationOptionBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
        return OptionViewHolder(binding)
    }

    override fun onBindViewHolder(holder: OptionViewHolder, position: Int) {
        val item = items[position]
        holder.binding.tvOptionTitle.text = item.title
        holder.binding.cardOptionRoot.setCardBackgroundColor(item.bgColorHex.toColorInt())
        holder.binding.tvOptionTitle.setTextColor(item.textColorHex.toColorInt())

        holder.binding.cardOptionRoot.setOnClickListener {
            onItemClicked(holder.bindingAdapterPosition, item, it)
        }

        if (item.isDraggable) {
            holder.binding.cardOptionRoot.setOnLongClickListener { v ->
                val data = ClipData.newPlainText("choice", item.id.toString())
                v.startDragAndDrop(data, View.DragShadowBuilder(v), null, 0)
                true
            }
        } else {
            holder.binding.cardOptionRoot.setOnLongClickListener(null)
        }
    }

    override fun getItemCount(): Int = items.size

    fun updateItems(newItems: List<StationOptionUiModel>) {
        items = newItems
        notifyDataSetChanged()
    }

    fun updateSingleColor(position: Int, bgColorHex: String, textColorHex: String = "#FFFFFF") {
        if (position in items.indices) {
            items[position].bgColorHex = bgColorHex
            items[position].textColorHex = textColorHex
            notifyItemChanged(position)
        }
    }
}
package com.ancolonam.ultra.adapters

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.ancolonam.ultra.R
import com.ancolonam.ultra.databinding.ItemFileBinding
import com.ancolonam.ultra.model.CategoryItem

class FilesAdapter(
    private var items: List<CategoryItem>,
    private val onItemClick: (CategoryItem) -> Unit
) : RecyclerView.Adapter<FilesAdapter.FileViewHolder>() {

    inner class FileViewHolder(val binding: ItemFileBinding) :
        RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): FileViewHolder {
        val binding = ItemFileBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
        return FileViewHolder(binding)
    }

    override fun onBindViewHolder(holder: FileViewHolder, position: Int) {
        val item = items[position]
        holder.binding.tvFileTitle.text = item.title
        holder.binding.ivFolderIcon.setImageResource(item.iconRes)

        if (item.hasAds) {
            holder.binding.fileCardRoot.setBackgroundResource(R.drawable.bg_file_card_locked)
            holder.binding.tvAdsBadge.visibility = View.VISIBLE
            holder.binding.ivFolderIcon.alpha = 0.55f
            holder.binding.tvFileTitle.alpha = 0.55f
            holder.binding.ivArrow.alpha = 0.45f
        } else {
            holder.binding.fileCardRoot.setBackgroundResource(R.drawable.bg_file_card_unlocked)
            holder.binding.tvAdsBadge.visibility = View.GONE
            holder.binding.ivFolderIcon.alpha = 1.0f
            holder.binding.tvFileTitle.alpha = 1.0f
            holder.binding.ivArrow.alpha = 1.0f
        }

        holder.itemView.setOnClickListener {
            onItemClick(item)
        }
    }

    override fun getItemCount(): Int = items.size

    fun updateList(newList: List<CategoryItem>) {
        items = newList
        notifyDataSetChanged()
    }
}
package com.ancolonam.ultra.adapters

import android.graphics.Color
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.ancolonam.ultra.databinding.ItemVideoBinding
import com.ancolonam.ultra.model.VideoItem

class MyVideoAdapter(
    private val videos: List<VideoItem>,
    private val onVideoClick: (VideoItem) -> Unit
) : RecyclerView.Adapter<MyVideoAdapter.MyVideoViewHolder>() {

    inner class MyVideoViewHolder(private val binding: ItemVideoBinding) :
        RecyclerView.ViewHolder(binding.root) {

        fun bind(video: VideoItem) {
            binding.videoTitle.text = video.title.uppercase()
            binding.videoThumbnail.setImageResource(video.thumbnailRes)

            if (video.hasAds) {
                binding.videoAdsTag.visibility = View.VISIBLE
                binding.videoCard.setCardBackgroundColor(Color.parseColor("#4A4A68"))
                binding.videoThumbnail.alpha = 0.55f
                binding.videoTitle.alpha = 0.55f
                binding.videoArrow.alpha = 0.55f
            } else {
                binding.videoAdsTag.visibility = View.GONE
                binding.videoCard.setCardBackgroundColor(Color.parseColor("#05056E"))
                binding.videoThumbnail.alpha = 1.0f
                binding.videoTitle.alpha = 1.0f
                binding.videoArrow.alpha = 1.0f
            }

            binding.root.setOnClickListener {
                onVideoClick(video)
            }
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): MyVideoViewHolder {
        val binding = ItemVideoBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
        return MyVideoViewHolder(binding)
    }

    override fun onBindViewHolder(holder: MyVideoViewHolder, position: Int) {
        holder.bind(videos[position])
    }

    override fun getItemCount(): Int = videos.size
}
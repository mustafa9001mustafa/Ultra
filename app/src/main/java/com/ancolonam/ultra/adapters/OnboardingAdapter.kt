package com.ancolonam.ultra.adapters

import android.content.res.ColorStateList
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.view.animation.OvershootInterpolator
import android.widget.ImageView
import android.widget.TextView
import androidx.core.content.ContextCompat
import androidx.core.widget.ImageViewCompat
import androidx.recyclerview.widget.RecyclerView
import com.ancolonam.ultra.R
import com.ancolonam.ultra.model.OnboardingItem

class OnboardingAdapter(
    private val items: List<OnboardingItem>
) : RecyclerView.Adapter<OnboardingAdapter.OnboardingViewHolder>() {

    inner class OnboardingViewHolder(
        view: View
    ) : RecyclerView.ViewHolder(view) {

        val img: ImageView = view.findViewById(R.id.imgOnboarding)
        val title: TextView = view.findViewById(R.id.tvTitle)
        val desc: TextView = view.findViewById(R.id.tvDescription)

        fun bind(item: OnboardingItem, position: Int) {
            img.setImageResource(item.imageRes)
            title.text = item.title
            desc.text = item.description

            val density = itemView.resources.displayMetrics.density
            if (position == 0) {
                ImageViewCompat.setImageTintList(img, null)
                img.layoutParams = img.layoutParams.apply {
                    width = (195 * density).toInt()
                    height = (195 * density).toInt()
                }
            } else {
                val yellowTint = ContextCompat.getColor(itemView.context, R.color.accent_yellow)
                ImageViewCompat.setImageTintList(img, ColorStateList.valueOf(yellowTint))
                img.layoutParams = img.layoutParams.apply {
                    width = (120 * density).toInt()
                    height = (120 * density).toInt()
                }
            }

            playEntranceAnimation()
        }

        fun playEntranceAnimation() {
            img.animate().cancel()
            title.animate().cancel()
            desc.animate().cancel()

            img.alpha = 0f
            img.scaleX = 0.6f
            img.scaleY = 0.6f
            img.translationY = 40f
            img.rotation = -6f

            title.alpha = 0f
            title.translationY = 35f

            desc.alpha = 0f
            desc.translationY = 40f

            img.animate()
                .alpha(1f)
                .scaleX(1f)
                .scaleY(1f)
                .translationY(0f)
                .rotation(0f)
                .setDuration(500)
                .setInterpolator(OvershootInterpolator(1.2f))
                .start()

            title.animate()
                .alpha(1f)
                .translationY(0f)
                .setStartDelay(100)
                .setDuration(420)
                .start()

            desc.animate()
                .alpha(1f)
                .translationY(0f)
                .setStartDelay(180)
                .setDuration(420)
                .start()
        }
    }

    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): OnboardingViewHolder {
        val view = LayoutInflater
            .from(parent.context)
            .inflate(R.layout.item_onboarding, parent, false)
        return OnboardingViewHolder(view)
    }

    override fun onBindViewHolder(
        holder: OnboardingViewHolder,
        position: Int
    ) {
        holder.bind(items[position], position)
    }

    override fun onViewAttachedToWindow(holder: OnboardingViewHolder) {
        super.onViewAttachedToWindow(holder)
        holder.playEntranceAnimation()
    }

    override fun getItemCount(): Int = items.size
}
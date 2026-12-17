package com.ancolonam.ultra.view

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import com.ancolonam.ultra.adapters.MyVideoAdapter
import com.ancolonam.ultra.databinding.FragmentFileBinding

class MyVideoFragment : Fragment() {

    private var _binding: FragmentFileBinding? = null
    private val binding: FragmentFileBinding by lazy { _binding!! }

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentFileBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        setupRecyclerView()
    }

    private fun setupRecyclerView() {
        val videoList = listOf(
            com.ancolonam.ultra.model.VideoItem("HOW TO INCREASE CELL PRODUCTION ?", com.ancolonam.ultra.R.drawable.solor_video, hasAds = true),
            com.ancolonam.ultra.model.VideoItem("SOLAR PANEL INSTALLATION GUIDE", com.ancolonam.ultra.R.drawable.solor_video, hasAds = false),
            com.ancolonam.ultra.model.VideoItem("BATTERY MAINTENANCE TIPS", com.ancolonam.ultra.R.drawable.battrey_video, hasAds = true),
            com.ancolonam.ultra.model.VideoItem("ELECTRICITY BASICS", com.ancolonam.ultra.R.drawable.electricityv_ideo, hasAds = false)
        )

        binding.rvFiles.layoutManager = LinearLayoutManager(requireContext())
        binding.rvFiles.adapter = MyVideoAdapter(videoList) { clickedVideo ->
            android.widget.Toast.makeText(requireContext(), clickedVideo.title, android.widget.Toast.LENGTH_SHORT).show()
        }
    }
    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
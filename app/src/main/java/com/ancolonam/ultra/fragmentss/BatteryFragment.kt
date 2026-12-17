package com.ancolonam.ultra.view

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.GridLayoutManager
import com.ancolonam.ultra.adapters.BatteryAdapter
import com.ancolonam.ultra.databinding.FragmentBatteryBinding

class BatteryFragment : Fragment() {

    private var _binding: FragmentBatteryBinding? = null
    private val binding: FragmentBatteryBinding by lazy { _binding!! }

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentBatteryBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        setupRecyclerView()
    }

    private fun setupRecyclerView() {
        binding.batteryRecyclerView.layoutManager = GridLayoutManager(requireContext(), 2)
        binding.batteryRecyclerView.adapter = BatteryAdapter()
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
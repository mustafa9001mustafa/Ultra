package com.ancolonam.ultra.view
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import com.ancolonam.ultra.adapters.CableAdapter
import com.ancolonam.ultra.databinding.FragmentCableBinding

class CableFragment : Fragment() {

    private var _binding: FragmentCableBinding? = null
    private val binding: FragmentCableBinding by lazy { _binding!! }

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentCableBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        setupRecyclerView()
    }

    private fun setupRecyclerView() {
        binding.cableRecyclerView.layoutManager = LinearLayoutManager(requireContext())
        binding.cableRecyclerView.adapter = CableAdapter()
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
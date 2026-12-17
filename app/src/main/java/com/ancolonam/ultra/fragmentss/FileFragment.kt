package com.ancolonam.ultra.fragmentss

import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import com.ancolonam.ultra.R
import com.ancolonam.ultra.adapters.FilesAdapter
import com.ancolonam.ultra.databinding.FragmentFileBinding
import com.ancolonam.ultra.model.CategoryItem

class FileFragment : Fragment() {

    private var _binding: FragmentFileBinding? = null
    private val binding get() = _binding!!

    private lateinit var filesAdapter: FilesAdapter
    private lateinit var allFilesList: List<CategoryItem>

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

        setupFilesList()
        setupSearch()
        setupClicks()
    }

    private fun setupFilesList() {
        val fileTitle = getString(R.string.solar_file_all)
        allFilesList = listOf(
            CategoryItem(fileTitle, R.drawable.folder, hasAds = true, showArrow = true),
            CategoryItem(fileTitle, R.drawable.folder, hasAds = true, showArrow = true),
            CategoryItem(fileTitle, R.drawable.folder, hasAds = false, showArrow = true),
            CategoryItem(fileTitle, R.drawable.folder, hasAds = true, showArrow = true),
            CategoryItem(fileTitle, R.drawable.folder, hasAds = false, showArrow = true),
            CategoryItem(fileTitle, R.drawable.folder, hasAds = true, showArrow = true),
            CategoryItem(fileTitle, R.drawable.folder, hasAds = false, showArrow = true),
            CategoryItem(fileTitle, R.drawable.folder, hasAds = true, showArrow = true)
        )

        filesAdapter = FilesAdapter(allFilesList) { clickedFile ->
            Toast.makeText(requireContext(), clickedFile.title, Toast.LENGTH_SHORT).show()
        }

        binding.rvFiles.layoutManager = LinearLayoutManager(requireContext())
        binding.rvFiles.adapter = filesAdapter
    }

    private fun setupSearch() {
        binding.etSearch.addTextChangedListener(object : TextWatcher {
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}
            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {
                val query = s.toString().trim()
                val filtered = if (query.isEmpty()) {
                    allFilesList
                } else {
                    allFilesList.filter { it.title.contains(query, ignoreCase = true) }
                }
                filesAdapter.updateList(filtered)
            }
            override fun afterTextChanged(s: Editable?) {}
        })
    }

    private fun setupClicks() {
        binding.supportCard.setOnClickListener {
            Toast.makeText(requireContext(), getString(R.string.support_me), Toast.LENGTH_SHORT).show()
        }


    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
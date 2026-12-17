package com.ancolonam.ultra.adapters

import androidx.fragment.app.Fragment
import androidx.fragment.app.FragmentActivity
import androidx.viewpager2.adapter.FragmentStateAdapter
import com.ancolonam.ultra.fragmentss.CourseFragment
import com.ancolonam.ultra.fragmentss.ElectronicsFragment
import com.ancolonam.ultra.fragmentss.FileFragment
import com.ancolonam.ultra.fragmentss.HomeFragment

class MainPagerAdapter(fragmentActivity: FragmentActivity) : FragmentStateAdapter(fragmentActivity) {

    override fun getItemCount(): Int = 4

    override fun createFragment(position: Int): Fragment {
        return when (position) {
            0 -> FileFragment()
            1 -> CourseFragment()
            2 -> HomeFragment()
            3 -> ElectronicsFragment()
            else -> HomeFragment()
        }
    }
}
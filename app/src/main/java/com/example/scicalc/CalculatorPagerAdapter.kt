package com.example.scicalc

import androidx.fragment.app.Fragment
import androidx.fragment.app.FragmentActivity
import androidx.viewpager2.adapter.FragmentStateAdapter

/**
 * Supplies the four calculator fragments to the ViewPager2.
 * FragmentStateAdapter handles creating/destroying fragments as the
 * user swipes between tabs, which in turn triggers each Fragment's
 * own lifecycle (onCreateView, onViewCreated, onDestroyView, etc.).
 */
class CalculatorPagerAdapter(activity: FragmentActivity) : FragmentStateAdapter(activity) {

    override fun getItemCount(): Int = 4

    override fun createFragment(position: Int): Fragment {
        return when (position) {
            0 -> BasicCalculatorFragment()
            1 -> ScientificCalculatorFragment()
            2 -> MatrixFragment()
            3 -> StatisticsFragment()
            else -> BasicCalculatorFragment()
        }
    }
}

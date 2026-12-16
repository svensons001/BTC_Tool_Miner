package com.btcminer.android

import androidx.fragment.app.Fragment
import androidx.fragment.app.FragmentManager
import androidx.fragment.app.FragmentStatePagerAdapter

class MainPagerAdapter(fragmentManager: FragmentManager) :
    FragmentStatePagerAdapter(fragmentManager, BEHAVIOR_RESUME_ONLY_CURRENT_FRAGMENT) {

    override fun getCount(): Int = 5

    override fun getItem(position: Int): Fragment = when (position) {
        0 -> DashboardStatsPage1Fragment()
        1 -> DashboardStatsPage2Fragment()
        2 -> DashboardStatsPage3Fragment()
        3 -> DashboardStatsPage4Fragment()
        4 -> DashboardStatsPage5Fragment()
        else -> throw IllegalArgumentException("position=$position")
    }
}

package com.btcminer.android

import androidx.fragment.app.Fragment
import androidx.fragment.app.FragmentManager
import androidx.fragment.app.FragmentStatePagerAdapter

class ChartPagerAdapter(fragmentManager: FragmentManager) :
    FragmentStatePagerAdapter(fragmentManager, BEHAVIOR_RESUME_ONLY_CURRENT_FRAGMENT) {

    override fun getCount(): Int = 6

    override fun getItem(position: Int): Fragment = when (position) {
        0 -> ChartHashrateFragment()
        1 -> ChartTelemetryFragment()
        2 -> ChartThermalFragment()
        3 -> ChartSharesDonutFragment()
        4 -> ChartBestDifficultyFragment()
        5 -> ChartMandelbrotFragment()
        else -> throw IllegalArgumentException("position=$position")
    }
}

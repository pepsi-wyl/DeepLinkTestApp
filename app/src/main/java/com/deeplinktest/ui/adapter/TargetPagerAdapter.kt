package com.deeplinktest.ui.adapter

import androidx.fragment.app.Fragment
import androidx.fragment.app.FragmentActivity
import androidx.viewpager2.adapter.FragmentStateAdapter
import com.deeplinktest.ui.fragment.CustomFragment
import com.deeplinktest.ui.fragment.PalmboxFragment
import com.deeplinktest.ui.fragment.ReeleasyFragment

/**
 * ViewPager2 Adapter
 */
class TargetPagerAdapter(fragmentActivity: FragmentActivity) : FragmentStateAdapter(fragmentActivity) {

    private val fragments = listOf(
        ReeleasyFragment(),
        PalmboxFragment(),
        CustomFragment()
    )

    private val tabTitles = listOf("reeleasy", "palmbox", "自定义")

    override fun getItemCount(): Int = fragments.size

    override fun createFragment(position: Int): Fragment = fragments[position]

    fun getTabTitle(position: Int): String = tabTitles[position]
}
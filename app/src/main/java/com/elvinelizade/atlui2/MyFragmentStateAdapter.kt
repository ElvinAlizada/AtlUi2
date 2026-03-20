package com.elvinelizade.atlui2

import androidx.fragment.app.Fragment
import androidx.fragment.app.FragmentManager
import androidx.lifecycle.Lifecycle
import androidx.viewpager2.adapter.FragmentStateAdapter
import com.elvinelizade.atlui2.fragments.ClientsFragment
import com.elvinelizade.atlui2.fragments.ProductsFragment

class MyFragmentStateAdapter(val list: List<String>,fragment: Fragment) :
    FragmentStateAdapter(fragment){

    override fun getItemCount(): Int {
        return list.size
    }

    override fun createFragment(position: Int): Fragment {
        return when (position) {
            0 -> ProductsFragment()
            1 -> ClientsFragment()
            else -> Fragment()
        }
    }
}
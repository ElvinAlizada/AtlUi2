package com.elvinelizade.atlui2.fragments

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import com.elvinelizade.atlui2.MyFragmentStateAdapter
import com.elvinelizade.atlui2.R
import com.elvinelizade.atlui2.databinding.FragmentTabBinding
import com.google.android.material.tabs.TabLayoutMediator

class TabFragment : Fragment() {

    private var _binding : FragmentTabBinding? = null
    private val binding get() = _binding!!

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        _binding = FragmentTabBinding.inflate(inflater,container,false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val list = listOf("Products","Clients")

        val adapter = MyFragmentStateAdapter(list,this)
        binding.viewPager.adapter = adapter

        TabLayoutMediator(binding.tabLayout,binding.viewPager){tab,position ->
            tab.text = list[position]
        }.attach()

    }

}
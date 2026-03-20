package com.elvinelizade.atlui2.activities

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.elvinelizade.atlui2.R
import com.elvinelizade.atlui2.databinding.ActivityMainBinding
import com.elvinelizade.atlui2.fragments.TabFragment

class MainActivity : AppCompatActivity() {

    lateinit var binding : ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding =ActivityMainBinding.inflate(layoutInflater)
        val view = binding.root

        setContentView(view)

        val tabFragment = TabFragment()

        supportFragmentManager.beginTransaction().apply {

            replace(R.id.mainView,tabFragment)
            commit()

        }
    }
}
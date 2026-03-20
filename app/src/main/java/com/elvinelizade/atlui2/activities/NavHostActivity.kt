package com.elvinelizade.atlui2.activities

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.elvinelizade.atlui2.R
import com.elvinelizade.atlui2.databinding.ActivityMainBinding
import com.elvinelizade.atlui2.databinding.ActivityNavHostBinding

class NavHostActivity : AppCompatActivity() {

    lateinit var binding : ActivityNavHostBinding
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityNavHostBinding.inflate(layoutInflater)
        val view = binding.root

        setContentView(view)
    }
}
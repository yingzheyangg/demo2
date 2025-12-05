package com.example.demo2.ui

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import com.example.demo2.R
import com.example.demo2.ui.home.HomeFragment
import com.example.demo2.ui.info.InfoListFragment
import com.example.demo2.ui.profile.ProfileFragment
import com.google.android.material.bottomnavigation.BottomNavigationView

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        val bottomNav = findViewById<BottomNavigationView>(R.id.bottomNav)
        bottomNav.setOnItemSelectedListener { item ->
            when (item.itemId) {
                R.id.menu_home -> {
                    supportFragmentManager.beginTransaction()
                        .replace(R.id.fragmentContainer, HomeFragment())
                        .commit()
                    true
                }
                R.id.menu_info -> {
                    supportFragmentManager.beginTransaction()
                        .replace(R.id.fragmentContainer, InfoListFragment())
                        .commit()
                    true
                }
                R.id.menu_profile -> {
                    supportFragmentManager.beginTransaction()
                        .replace(R.id.fragmentContainer, ProfileFragment())
                        .commit()
                    true
                }
                else -> false
            }
        }

        val openTab = intent.getStringExtra(EXTRA_OPEN_TAB)
        val initialItem = when (openTab) {
            null -> R.id.menu_home
            TAB_PROFILE -> R.id.menu_profile
            TAB_INFO -> R.id.menu_info

            else -> R.id.menu_home
        }
        bottomNav.selectedItemId = initialItem
    }

    companion object {
        const val EXTRA_OPEN_TAB = "open_tab"
        const val TAB_HOME = "home"
        const val TAB_INFO = "info"
        const val TAB_PROFILE = "profile"
    }
}


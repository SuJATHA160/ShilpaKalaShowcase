package com.shilpakala.app

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.LinearLayout
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.bottomnavigation.BottomNavigationView

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // Check if user is logged in
        val prefs = getSharedPreferences("ShilpaKala", MODE_PRIVATE)
        val isLoggedIn = prefs.getBoolean("isLoggedIn", false)
        if (!isLoggedIn) {
            startActivity(Intent(this, LoginActivity::class.java))
            finish()
            return
        }

        // Show first letter of logged in user's name on profile icon
        val userName = prefs.getString("userName", "Me") ?: "Me"
        findViewById<TextView>(R.id.txtProfileInitial).text = userName.first().toString()

        // Profile icon click — opens ProfileActivity
        findViewById<LinearLayout>(R.id.btnProfileIcon).setOnClickListener {
            startActivity(Intent(this, ProfileActivity::class.java))
        }

        // Buttons
        findViewById<Button>(R.id.btnViewGallery).setOnClickListener {
            startActivity(Intent(this, GalleryActivity::class.java))
        }

        findViewById<Button>(R.id.btnViewTimeline).setOnClickListener {
            startActivity(Intent(this, TimelineActivity::class.java))
        }

        findViewById<Button>(R.id.btnViewHeritage).setOnClickListener {
            startActivity(Intent(this, HeritageActivity::class.java))
        }

        // AI Chat Button
        findViewById<Button>(R.id.btnAiChat).setOnClickListener {
            startActivity(Intent(this, AiChatActivity::class.java))
        }

        // Bottom Navigation
        val bottomNav = findViewById<BottomNavigationView>(R.id.bottomNavigation)
        bottomNav.selectedItemId = R.id.nav_home

        bottomNav.setOnItemSelectedListener { item ->
            when (item.itemId) {
                R.id.nav_home -> true
                R.id.nav_gallery -> {
                    startActivity(Intent(this, GalleryActivity::class.java))
                    true
                }
                R.id.nav_timeline -> {
                    startActivity(Intent(this, TimelineActivity::class.java))
                    true
                }
                R.id.nav_heritage -> {
                    startActivity(Intent(this, HeritageActivity::class.java))
                    true
                }
                R.id.nav_profile -> {
                    startActivity(Intent(this, ProfileActivity::class.java))
                    true
                }
                else -> false
            }
        }
    }
}
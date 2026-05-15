package com.shilpakala.app

import android.widget.Toast
import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class ProfileActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_profile)

        findViewById<TextView>(R.id.btnBack).setOnClickListener {
            finish()
        }

        // Load current logged in user data
        val prefs = getSharedPreferences("ShilpaKala", MODE_PRIVATE)
        val userEmail = prefs.getString("userEmail", "") ?: ""
        val userName = prefs.getString("userName", "Guest User") ?: "Guest User"
        val userPhone = prefs.getString("userPhone", "Not provided") ?: "Not provided"

        // Show user data on screen
        findViewById<TextView>(R.id.txtProfileName).text = userName
        findViewById<TextView>(R.id.txtProfileEmail).text = if (userEmail.isEmpty()) "No email" else userEmail
        findViewById<TextView>(R.id.txtProfilePhone).text = if (userPhone.isEmpty()) "Not provided" else userPhone

        // Logout button — clears session only, keeps account data
        findViewById<Button>(R.id.btnLogout).setOnClickListener {
            prefs.edit().apply {
                putBoolean("isLoggedIn", false)
                remove("userEmail")
                remove("userName")
                remove("userPhone")
                apply()
            }
            Toast.makeText(this, "Logged out successfully!", Toast.LENGTH_SHORT).show()
            val intent = Intent(this, LoginActivity::class.java)
            intent.flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
            startActivity(intent)
            finish()
        }
    }
}
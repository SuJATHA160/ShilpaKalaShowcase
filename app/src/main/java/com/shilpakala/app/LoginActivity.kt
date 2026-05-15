package com.shilpakala.app

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.EditText
import android.widget.LinearLayout
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class LoginActivity : AppCompatActivity() {

    private var isLoginMode = true
    private var userType = "Artist" // Default selected

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_login)

        val tabLogin = findViewById<TextView>(R.id.tabLogin)
        val tabRegister = findViewById<TextView>(R.id.tabRegister)
        val layoutLogin = findViewById<LinearLayout>(R.id.layoutLogin)
        val layoutRegister = findViewById<LinearLayout>(R.id.layoutRegister)
        val btnLogin = findViewById<Button>(R.id.btnLogin)
        val btnRegister = findViewById<Button>(R.id.btnRegister)
        val btnArtist = findViewById<TextView>(R.id.btnArtist)
        val btnBuyer = findViewById<TextView>(R.id.btnBuyer)

        // Artist/Buyer toggle
        btnArtist.setOnClickListener {
            userType = "Artist"
            btnArtist.setBackgroundColor(getColor(R.color.gold_accent))
            btnArtist.setTextColor(getColor(R.color.black))
            btnBuyer.setBackgroundColor(getColor(R.color.card_bg))
            btnBuyer.setTextColor(getColor(R.color.text_secondary))
            Toast.makeText(this, "Selected: Artist 🎨", Toast.LENGTH_SHORT).show()
        }

        btnBuyer.setOnClickListener {
            userType = "Buyer"
            btnBuyer.setBackgroundColor(getColor(R.color.gold_accent))
            btnBuyer.setTextColor(getColor(R.color.black))
            btnArtist.setBackgroundColor(getColor(R.color.card_bg))
            btnArtist.setTextColor(getColor(R.color.text_secondary))
            Toast.makeText(this, "Selected: Buyer 🛒", Toast.LENGTH_SHORT).show()
        }

        // Tab switching
        tabLogin.setOnClickListener {
            isLoginMode = true
            tabLogin.setBackgroundColor(getColor(R.color.gold_accent))
            tabLogin.setTextColor(getColor(R.color.black))
            tabRegister.setBackgroundColor(getColor(R.color.card_bg))
            tabRegister.setTextColor(getColor(R.color.text_secondary))
            layoutLogin.visibility = View.VISIBLE
            layoutRegister.visibility = View.GONE
        }

        tabRegister.setOnClickListener {
            isLoginMode = false
            tabRegister.setBackgroundColor(getColor(R.color.gold_accent))
            tabRegister.setTextColor(getColor(R.color.black))
            tabLogin.setBackgroundColor(getColor(R.color.card_bg))
            tabLogin.setTextColor(getColor(R.color.text_secondary))
            layoutLogin.visibility = View.GONE
            layoutRegister.visibility = View.VISIBLE
        }

        // Login button
        btnLogin.setOnClickListener {
            val email = findViewById<EditText>(R.id.etLoginEmail).text.toString().trim()
            val password = findViewById<EditText>(R.id.etLoginPassword).text.toString().trim()

            if (email.isEmpty() || password.isEmpty()) {
                Toast.makeText(this, "Please fill all fields!", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            // Check if user exists
            val userPrefs = getSharedPreferences("Users_$email", MODE_PRIVATE)
            val savedPassword = userPrefs.getString("password", "")
            val savedName = userPrefs.getString("userName", "")

            if (savedPassword.isNullOrEmpty()) {
                Toast.makeText(this, "Account not found! Please register first.", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            if (savedPassword != password) {
                Toast.makeText(this, "Wrong password! Try again.", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            // Save current logged in user session
            val sessionPrefs = getSharedPreferences("ShilpaKala", MODE_PRIVATE)
            sessionPrefs.edit().apply {
                putBoolean("isLoggedIn", true)
                putString("userEmail", email)
                putString("userName", savedName)
                putString("userPhone", userPrefs.getString("userPhone", ""))
                putString("userType", userPrefs.getString("userType", "Artist"))
                apply()
            }

            Toast.makeText(this, "Welcome back $savedName! 🎨", Toast.LENGTH_SHORT).show()
            startActivity(Intent(this, MainActivity::class.java))
            finish()
        }

        // Register button
        btnRegister.setOnClickListener {
            val name = findViewById<EditText>(R.id.etRegisterName).text.toString().trim()
            val email = findViewById<EditText>(R.id.etRegisterEmail).text.toString().trim()
            val phone = findViewById<EditText>(R.id.etRegisterPhone).text.toString().trim()
            val password = findViewById<EditText>(R.id.etRegisterPassword).text.toString().trim()

            if (name.isEmpty() || email.isEmpty() || phone.isEmpty() || password.isEmpty()) {
                Toast.makeText(this, "Please fill all fields!", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            if (password.length < 8) {
                Toast.makeText(this, "Password must be at least 8 characters!", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            if (phone.length != 10) {
                Toast.makeText(this, "Please enter valid 10 digit phone number!", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            // Check if account already exists
            val userPrefs = getSharedPreferences("Users_$email", MODE_PRIVATE)
            if (!userPrefs.getString("password", "").isNullOrEmpty()) {
                Toast.makeText(this, "Account already exists! Please login.", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            // Save user data separately for each email
            userPrefs.edit().apply {
                putString("userName", name)
                putString("userEmail", email)
                putString("userPhone", phone)
                putString("password", password)
                putString("userType", userType) // Save Artist or Buyer
                apply()
            }

            // Save current session
            val sessionPrefs = getSharedPreferences("ShilpaKala", MODE_PRIVATE)
            sessionPrefs.edit().apply {
                putBoolean("isLoggedIn", true)
                putString("userEmail", email)
                putString("userName", name)
                putString("userPhone", phone)
                putString("userType", userType)
                apply()
            }

            Toast.makeText(this, "Account created as $userType! 🎉", Toast.LENGTH_SHORT).show()
            startActivity(Intent(this, MainActivity::class.java))
            finish()
        }
    }
}
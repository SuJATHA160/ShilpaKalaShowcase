package com.shilpakala.app

import android.os.Bundle
import android.widget.ImageView
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import com.bumptech.glide.Glide

class HeritageActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_heritage)

        // Back button fix for mobile
        findViewById<TextView>(R.id.btnBack).setOnClickListener {
            finish()
        }

        val img = findViewById<ImageView>(R.id.imgHeritage)
        Glide.with(this)
            .load("https://picsum.photos/seed/heritage/800/400")
            .centerCrop()
            .into(img)
    }
}
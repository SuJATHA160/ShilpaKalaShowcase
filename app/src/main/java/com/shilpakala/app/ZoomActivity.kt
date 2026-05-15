package com.shilpakala.app

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.bumptech.glide.Glide
import com.github.chrisbanes.photoview.PhotoView

class ZoomActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_zoom)

        val photoView = findViewById<PhotoView>(R.id.photoView)
        val imageUrl = intent.getStringExtra("imageUrl") ?: ""

        Glide.with(this)
            .load(imageUrl)
            .into(photoView)
    }
}
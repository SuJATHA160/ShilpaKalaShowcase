package com.shilpakala.app

import android.os.Bundle
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class GalleryActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        Thread {
            com.bumptech.glide.Glide.get(this).clearDiskCache()
        }.start()
        setContentView(R.layout.activity_gallery)
        com.bumptech.glide.Glide.get(this).clearMemory()

        findViewById<TextView>(R.id.btnBack).setOnClickListener {
            finish()
        }

        val recycler = findViewById<RecyclerView>(R.id.recyclerGallery)
        recycler.layoutManager = LinearLayoutManager(this)
        recycler.adapter = SculptureAdapter(SculptureData.sculptures)
    }
}
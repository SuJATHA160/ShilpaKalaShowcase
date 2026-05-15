package com.shilpakala.app

import android.os.Bundle
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class TimelineActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_timeline)

        // Back button fix for mobile
        findViewById<TextView>(R.id.btnBack).setOnClickListener {
            finish()
        }

        val recycler = findViewById<RecyclerView>(R.id.recyclerTimeline)

        val steps = listOf(
            TimelineStep("STEP 1 · RAW STONE",
                "Selecting the right granite block from the quarry",
                "https://picsum.photos/seed/stone1/400/300"),
            TimelineStep("STEP 2 · ROUGH SHAPE",
                "Chiseling the basic form — removing excess stone",
                "https://picsum.photos/seed/stone2/400/300"),
            TimelineStep("STEP 3 · FINE DETAILING",
                "Intricate Hoysala-style carvings being added",
                "https://picsum.photos/seed/stone3/400/300"),
            TimelineStep("STEP 4 · FINISHED WORK",
                "Final polishing and quality inspection",
                "https://picsum.photos/seed/stone4/400/300")
        )

        recycler.layoutManager = LinearLayoutManager(this)
        recycler.adapter = TimelineAdapter(steps)
    }
}

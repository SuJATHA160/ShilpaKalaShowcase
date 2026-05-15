package com.shilpakala.app

data class Sculpture(
    val id: String,
    val name: String,
    val imageUrl: String,
    val price: String,
    val style: String,
    val description: String,
    val timelineSteps: List<TimelineStep>,
    val heritageStory: String,
    val imageId: Int = 0
)

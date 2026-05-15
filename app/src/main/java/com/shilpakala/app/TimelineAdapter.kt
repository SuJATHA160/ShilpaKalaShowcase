package com.shilpakala.app

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide

class TimelineAdapter(private val steps: List<TimelineStep>) :
    RecyclerView.Adapter<TimelineAdapter.ViewHolder>() {

    class ViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val step: TextView = view.findViewById(R.id.txtStep)
        val description: TextView = view.findViewById(R.id.txtDescription)
        val image: ImageView = view.findViewById(R.id.imgStep)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_timeline, parent, false)
        return ViewHolder(view)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val step = steps[position]
        holder.step.text = step.stepNumber
        holder.description.text = step.description
        Glide.with(holder.image.context)
            .load(step.imageUrl)
            .placeholder(R.color.divider)
            .centerCrop()
            .into(holder.image)
    }

    override fun getItemCount() = steps.size
}

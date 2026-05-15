package com.shilpakala.app

import android.content.Intent
import android.net.Uri
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide

class SculptureAdapter(private val sculptures: List<Sculpture>) :
    RecyclerView.Adapter<SculptureAdapter.ViewHolder>() {

    private val imageMap = mapOf(
        "SK001" to R.drawable.sculpture01,
        "SK002" to R.drawable.sculpture02,
        "SK003" to R.drawable.sculpture03,
        "SK004" to R.drawable.sculpture04,
        "SK005" to R.drawable.sculpture05,
        "SK006" to R.drawable.sculpture06,
        "SK007" to R.drawable.sculpture07,
        "SK008" to R.drawable.sculpture08,
        "SK009" to R.drawable.sculpture09,
        "SK010" to R.drawable.sculpture10,
        "SK011" to R.drawable.sculpture11,
        "SK012" to R.drawable.sculpture12,
        "SK013" to R.drawable.sculpture13,
        "SK014" to R.drawable.sculpture14,
        "SK015" to R.drawable.sculpture15,
        "SK016" to R.drawable.sculpture16,
        "SK017" to R.drawable.sculpture17,
        "SK018" to R.drawable.sculpture18,
        "SK019" to R.drawable.sculpture19,
        "SK020" to R.drawable.sculpture20
    )

    class ViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val image: ImageView = view.findViewById(R.id.imgSculpture)
        val name: TextView = view.findViewById(R.id.txtSculptureName)
        val productId: TextView = view.findViewById(R.id.txtProductId)
        val description: TextView = view.findViewById(R.id.txtDescription)
        val price: TextView = view.findViewById(R.id.txtPrice)
        val style: TextView = view.findViewById(R.id.txtStyle)
        val btnEnquire: Button = view.findViewById(R.id.btnEnquire)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_sculpture, parent, false)
        return ViewHolder(view)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val sculpture = sculptures[position]

        holder.name.text = sculpture.name
        holder.productId.text = "Product ID: ${sculpture.id}"
        holder.description.text = sculpture.description
        holder.price.text = sculpture.price
        holder.style.text = sculpture.style

        // Clear old image
        holder.image.setImageDrawable(null)
        Glide.with(holder.image.context).clear(holder.image)

        // Load correct image using ID map
        val drawableId = imageMap[sculpture.id] ?: R.drawable.sculpture01

        Glide.with(holder.image.context)
            .load(drawableId)
            .placeholder(R.color.divider)
            .override(400, 400)
            .centerCrop()
            .into(holder.image)

        // Open zoom when image tapped
        holder.image.setOnClickListener {
            val intent = Intent(holder.itemView.context, ZoomActivity::class.java)
            intent.putExtra("imageUrl", drawableId.toString())
            holder.itemView.context.startActivity(intent)
        }

        // WhatsApp enquiry button
        holder.btnEnquire.setOnClickListener {
            val message = "Hello! I am interested in your sculpture:\n" +
                    "Name: ${sculpture.name}\n" +
                    "Product ID: ${sculpture.id}\n" +
                    "Style: ${sculpture.style}\n" +
                    "Price: ${sculpture.price}\n" +
                    "Please share more details."
            val encodedMessage = Uri.encode(message)
            try {
                val intent = Intent(Intent.ACTION_VIEW)
                intent.data = Uri.parse("https://api.whatsapp.com/send?phone=918951449669&text=$encodedMessage")
                intent.setPackage("com.whatsapp")
                holder.itemView.context.startActivity(intent)
            } catch (e: Exception) {
                val intent = Intent(Intent.ACTION_VIEW)
                intent.data = Uri.parse("https://wa.me/918951449669?text=$encodedMessage")
                holder.itemView.context.startActivity(intent)
            }
        }
    }

    override fun getItemCount() = sculptures.size

    override fun getItemId(position: Int): Long {
        return sculptures[position].id.hashCode().toLong()
    }

    init {
        setHasStableIds(true)
    }
}
package com.codepath.randompet

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import android.widget.Toast
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide

class PetAdapter(private val petList: List<String>) :
    RecyclerView.Adapter<PetAdapter.ViewHolder>() {

    class ViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val petImage: ImageView
        val petBreed: TextView

        init {
            // Find our RecyclerView item's views for future use
            petImage = view.findViewById(R.id.pet_image)
            petBreed = view.findViewById(R.id.pet_breed)
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        // Create a new view, which defines the UI of the list item
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.pet_item, parent, false)

        return ViewHolder(view)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val imageUrl = petList[position]

        // Load the image URL at this position into the item's ImageView
        Glide.with(holder.itemView)
            .load(imageUrl)
            .centerCrop()
            .into(holder.petImage)

        // Show the breed name pulled from the image URL
        holder.petBreed.text = getBreedName(imageUrl)

        // Show a Toast with the position when an image is tapped
        holder.petImage.setOnClickListener {
            Toast.makeText(
                holder.itemView.context,
                "Doggo at position $position clicked",
                Toast.LENGTH_SHORT
            ).show()
        }
    }

    override fun getItemCount() = petList.size

    // Turns ".../breeds/terrier-wheaten/xyz.jpg" into "Wheaten Terrier"
    private fun getBreedName(url: String): String {
        val parts = url.split("/")
        val breedIndex = parts.indexOf("breeds") + 1
        if (breedIndex <= 0 || breedIndex >= parts.size) return "Unknown Breed"

        return parts[breedIndex]
            .split("-")
            .reversed()
            .joinToString(" ") { word -> word.replaceFirstChar { it.uppercase() } }
    }
}
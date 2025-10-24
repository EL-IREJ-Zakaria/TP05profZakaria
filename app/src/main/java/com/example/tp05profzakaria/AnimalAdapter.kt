package com.example.tp05profzakaria

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageButton
import android.widget.ImageView
import android.widget.TextView
import android.widget.Toast
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.google.android.material.dialog.MaterialAlertDialogBuilder

class AnimalAdapter(private val animals: MutableList<Animal>) : RecyclerView.Adapter<AnimalAdapter.AnimalViewHolder>() {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): AnimalViewHolder {
        val view = LayoutInflater.from(parent.context).inflate(R.layout.animal_item, parent, false)
        return AnimalViewHolder(view)
    }

    override fun onBindViewHolder(holder: AnimalViewHolder, position: Int) {
        val animal = animals[position]
        holder.animalName.text = animal.name
        holder.animalSpecies.text = animal.species

        Glide.with(holder.itemView.context)
            .load(animal.image)
            .into(holder.animalImage)

        holder.detailsButton.setOnClickListener {
            Toast.makeText(holder.itemView.context, "Name: ${animal.name}, Species: ${animal.species}", Toast.LENGTH_SHORT).show()
        }

        holder.deleteButton.setOnClickListener {
            val context = holder.itemView.context
            MaterialAlertDialogBuilder(context)
                .setTitle("Confirmation de suppression")
                .setMessage("Êtes-vous sûr de vouloir supprimer cet animal ?")
                .setIcon(android.R.drawable.ic_dialog_alert) // Ajout d'une icône
                .setNegativeButton("Non", null)
                .setPositiveButton("Oui") { _, _ ->
                    val currentPosition = holder.adapterPosition
                    if (currentPosition != RecyclerView.NO_POSITION) {
                        animals.removeAt(currentPosition)
                        notifyItemRemoved(currentPosition)
                        notifyItemRangeChanged(currentPosition, animals.size)
                    }
                }
                .show()
        }
    }

    override fun getItemCount() = animals.size

    class AnimalViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val animalImage: ImageView = itemView.findViewById(R.id.animal_image)
        val animalName: TextView = itemView.findViewById(R.id.animal_name)
        val animalSpecies: TextView = itemView.findViewById(R.id.animal_species)
        val detailsButton: ImageButton = itemView.findViewById(R.id.details_button)
        val deleteButton: ImageButton = itemView.findViewById(R.id.delete_button)
    }
}

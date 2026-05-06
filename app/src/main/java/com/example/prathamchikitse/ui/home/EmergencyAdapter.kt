package com.example.prathamchikitse.ui.home

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.prathamchikitse.R
import com.example.prathamchikitse.databinding.ItemEmergencyBinding

class EmergencyAdapter(
    private val items: List<String>,
    private val onClick: (String) -> Unit
) : RecyclerView.Adapter<EmergencyAdapter.ViewHolder>() {

    private var filteredList = items.toMutableList()

    class ViewHolder(val binding: ItemEmergencyBinding) :
        RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val binding = ItemEmergencyBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
        return ViewHolder(binding)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val item = filteredList[position]

        // Title
        holder.binding.textEmergency.text =
            item.replace("_", " ").replaceFirstChar { it.uppercase() }

        // 🔥 ICON MAPPING
        val iconRes = when (item) {
            "snake_bite" -> R.drawable.ic_snake
            "burn" -> R.drawable.ic_burn
            "choking" -> R.drawable.ic_choking
            "fracture" -> R.drawable.ic_fracture
            "heart_attack" -> R.drawable.ic_heart
            "electric_shock" -> R.drawable.ic_electric
            "drowning" -> R.drawable.ic_drowning
            "poisoning" -> R.drawable.ic_poison
            "bleeding" -> R.drawable.ic_bleeding
            "nosebleed" -> R.drawable.ic_nose
            "fainting" -> R.drawable.ic_faint
            "heatstroke" -> R.drawable.ic_heat
            "hypothermia" -> R.drawable.ic_cold
            "seizure" -> R.drawable.ic_seizure
            "allergic_reaction" -> R.drawable.ic_allergy
            "asthma" -> R.drawable.ic_asthma
            "eye_injury" -> R.drawable.ic_eye
            "head_injury" -> R.drawable.ic_head
            "dog_bite" -> R.drawable.ic_dog
            "insect_bite" -> R.drawable.ic_insect
            else -> R.drawable.ic_launcher_foreground
        }

        holder.binding.imgEmergency.setImageResource(iconRes)

        holder.itemView.setOnClickListener {
            onClick(item)
        }
    }

    override fun getItemCount(): Int = filteredList.size

    fun filter(query: String) {
        filteredList = if (query.isEmpty()) {
            items.toMutableList()
        } else {
            items.filter {
                it.replace("_", " ").contains(query, ignoreCase = true)
            }.toMutableList()
        }
        notifyDataSetChanged()
    }
}
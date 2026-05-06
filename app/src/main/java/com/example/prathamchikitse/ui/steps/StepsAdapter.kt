package com.example.prathamchikitse.ui.steps

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.prathamchikitse.R
import com.example.prathamchikitse.data.model.StepModel
import com.example.prathamchikitse.databinding.ItemStepBinding

class StepsAdapter(
    private val steps: List<StepModel>,
    private var isKannada: Boolean,
    private val type: String
) : RecyclerView.Adapter<StepsAdapter.StepViewHolder>() {

    class StepViewHolder(val binding: ItemStepBinding) :
        RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): StepViewHolder {
        val binding = ItemStepBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
        return StepViewHolder(binding)
    }

    override fun onBindViewHolder(holder: StepViewHolder, position: Int) {
        val step = steps[position]
        val context = holder.itemView.context

        // Language and String formatting using resources
        if (isKannada) {
            holder.binding.textStep.text = context.getString(R.string.step_label_kn, position + 1, step.step_kn)
            holder.binding.textDo.text = context.getString(R.string.do_instruction_kn, step.do_kn)
            holder.binding.textDont.text = context.getString(R.string.dont_instruction_kn, step.dont_kn)
        } else {
            holder.binding.textStep.text = context.getString(R.string.step_label, position + 1, step.step_en)
            holder.binding.textDo.text = context.getString(R.string.do_instruction, step.do_en)
            holder.binding.textDont.text = context.getString(R.string.dont_instruction, step.dont_en)
        }

        // 🔥 IMAGE BASED ON EMERGENCY TYPE (Mapping to existing ic_ drawables)
        val imageRes = when (type) {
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
            "seizure" -> R.drawable.ic_seizure
            else -> R.drawable.ic_launcher_background
        }

        holder.binding.imgStep.setImageResource(imageRes)
    }

    override fun getItemCount(): Int = steps.size

    fun toggleLanguage(isKn: Boolean) {
        isKannada = isKn
        notifyDataSetChanged()
    }
}

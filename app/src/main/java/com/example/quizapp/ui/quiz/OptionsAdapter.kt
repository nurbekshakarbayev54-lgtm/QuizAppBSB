package com.example.quizapp.ui.quiz

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.core.content.ContextCompat
import androidx.recyclerview.widget.RecyclerView
import com.example.quizapp.R
import com.example.quizapp.databinding.ItemOptionBinding
import com.google.android.material.card.MaterialCardView

class OptionsAdapter(
    private var items: List<OptionUi>,
    private val onClick: (position: Int) -> Unit
) : RecyclerView.Adapter<OptionsAdapter.VH>() {

    inner class VH(val b: ItemOptionBinding) : RecyclerView.ViewHolder(b.root) {
        init {
            b.root.setOnClickListener {
                val pos = bindingAdapterPosition
                if (pos != RecyclerView.NO_POSITION) onClick(pos)
            }
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): VH {
        val b = ItemOptionBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return VH(b)
    }

    override fun onBindViewHolder(holder: VH, position: Int) {
        val ctx = holder.itemView.context
        val item = items[position]

        holder.b.tvText.text = item.text

        val card = holder.b.card as MaterialCardView
        val iconWrap = holder.b.iconWrap
        val icon = holder.b.ivIcon

        card.setCardBackgroundColor(ContextCompat.getColor(ctx, R.color.opt_bg))
        card.strokeColor = ContextCompat.getColor(ctx, android.R.color.transparent)
        card.strokeWidth = ctx.resources.getDimensionPixelSize(R.dimen.opt_stroke)
        iconWrap.setCardBackgroundColor(ContextCompat.getColor(ctx, R.color.opt_icon_bg))
        icon.visibility = View.GONE

        when (item.state) {
            OptionState.NORMAL -> Unit
            OptionState.DISABLED -> Unit

            OptionState.CORRECT -> {
                card.setCardBackgroundColor(ContextCompat.getColor(ctx, R.color.opt_correct_bg))
                card.strokeColor = ContextCompat.getColor(ctx, R.color.opt_correct_stroke)
                iconWrap.setCardBackgroundColor(ContextCompat.getColor(ctx, R.color.opt_check_bg))
                icon.setImageResource(android.R.drawable.checkbox_on_background)
                icon.visibility = View.VISIBLE
            }

            OptionState.WRONG -> {
                card.strokeColor = ContextCompat.getColor(ctx, R.color.opt_wrong_stroke)
                iconWrap.setCardBackgroundColor(ContextCompat.getColor(ctx, R.color.opt_x_bg))
                icon.setImageResource(android.R.drawable.ic_delete)
                icon.visibility = View.VISIBLE
            }
        }
    }

    override fun getItemCount(): Int = items.size

    fun submit(newItems: List<OptionUi>) {
        items = newItems
        notifyDataSetChanged()
    }
}


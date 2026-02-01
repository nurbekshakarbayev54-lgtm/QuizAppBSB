package com.example.quizapp.ui.intro

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.quizapp.databinding.ItemIntroPageBinding

class IntroPagerAdapter(
    private val pages: List<IntroPage>
) : RecyclerView.Adapter<IntroPagerAdapter.VH>() {

    inner class VH(val b: ItemIntroPageBinding) : RecyclerView.ViewHolder(b.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): VH {
        val b = ItemIntroPageBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return VH(b)
    }

    override fun onBindViewHolder(holder: VH, position: Int) {
        val page = pages[position]
        holder.b.tvTitle.text = page.title
        holder.b.tvDesc.text = page.desc
    }

    override fun getItemCount(): Int = pages.size
}


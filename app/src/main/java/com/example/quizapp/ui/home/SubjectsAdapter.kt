package com.example.quizapp.ui.home

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.quizapp.databinding.ItemSubjectBinding
import com.example.quizapp.domain.Subject

class SubjectsAdapter(
    private val items: List<Subject>,
    private val onClick: (Subject) -> Unit
) : RecyclerView.Adapter<SubjectsAdapter.VH>() {

    inner class VH(val b: ItemSubjectBinding) : RecyclerView.ViewHolder(b.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): VH {
        val b = ItemSubjectBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return VH(b)
    }

    override fun onBindViewHolder(holder: VH, position: Int) {
        val s = items[position]
        holder.b.tvSubject.text = s.title
        holder.b.root.setOnClickListener { onClick(s) }
    }

    override fun getItemCount(): Int = items.size
}


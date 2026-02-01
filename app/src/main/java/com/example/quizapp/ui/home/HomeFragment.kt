package com.example.quizapp.ui.home

import android.os.Bundle
import android.view.View
import androidx.core.content.ContextCompat
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.findNavController
import androidx.recyclerview.widget.GridLayoutManager
import com.example.quizapp.R
import com.example.quizapp.data.AppPrefs
import com.example.quizapp.data.QuestionBank
import com.example.quizapp.databinding.FragmentHomeBinding

class HomeFragment : Fragment(R.layout.fragment_home) {

    private var _b: FragmentHomeBinding? = null
    private val b get() = _b!!

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        _b = FragmentHomeBinding.bind(view)

        val adapter = SubjectsAdapter(QuestionBank.subjects) { subject ->
            val bundle = Bundle().apply { putString("subjectId", subject.id) }
            findNavController().navigate(R.id.action_home_to_quiz, bundle)
        }

        b.rvSubjects.layoutManager = GridLayoutManager(requireContext(), 3)
        b.rvSubjects.adapter = adapter

        updateAverageCircle()
    }

    override fun onResume() {
        super.onResume()
        updateAverageCircle()
    }

    private fun updateAverageCircle() {
        val prefs = AppPrefs(requireContext())
        val percents = QuestionBank.subjects.map { s -> prefs.getSubjectPercent(s.id) }
        val avg = if (percents.isEmpty()) 0 else (percents.sum() / percents.size)

        b.tvAvgPercent.text = "${avg}%"

        val colorRes = when {
            avg < 50 -> R.color.avg_red
            avg < 80 -> R.color.avg_yellow
            else -> R.color.avg_green
        }
        b.cardAverage.strokeColor = ContextCompat.getColor(requireContext(), colorRes)
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _b = null
    }
}


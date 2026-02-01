package com.example.quizapp.ui.result

import android.os.Bundle
import android.view.View
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.findNavController
import com.example.quizapp.R
import com.example.quizapp.data.AppPrefs
import com.example.quizapp.data.QuestionBank
import com.example.quizapp.databinding.FragmentResultBinding

class ResultFragment : Fragment(R.layout.fragment_result) {

    private var _b: FragmentResultBinding? = null
    private val b get() = _b!!

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        _b = FragmentResultBinding.bind(view)

        val subjectId = arguments?.getString("subjectId").orEmpty()
        val score = arguments?.getInt("score") ?: 0
        val total = arguments?.getInt("total") ?: 0

        val percent = if (total == 0) 0 else ((score * 100) / total)
        AppPrefs(requireContext()).saveSubjectPercent(subjectId, percent)

        b.tvSubject.text = "Fan: ${QuestionBank.subjectTitle(subjectId)}"
        b.tvScore.text = "Score: $score/$total ($percent%)"

        b.btnHome.setOnClickListener {
            findNavController().popBackStack(R.id.homeFragment, false)
        }

        b.btnRetry.setOnClickListener {
            val bundle = Bundle().apply { putString("subjectId", subjectId) }
            findNavController().navigate(R.id.quizFragment, bundle)
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _b = null
    }
}


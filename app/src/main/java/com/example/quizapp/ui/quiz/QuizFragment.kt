package com.example.quizapp.ui.quiz

import android.os.Bundle
import android.view.View
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.findNavController
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.quizapp.R
import com.example.quizapp.data.QuestionBank
import com.example.quizapp.databinding.FragmentQuizBinding
import com.example.quizapp.domain.Question

class QuizFragment : Fragment(R.layout.fragment_quiz) {

    private var _b: FragmentQuizBinding? = null
    private val b get() = _b!!

    private lateinit var subjectId: String
    private lateinit var questions: List<Question>

    private var index = 0
    private var score = 0

    private var answered = false
    private lateinit var adapter: OptionsAdapter

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        _b = FragmentQuizBinding.bind(view)

        subjectId = arguments?.getString("subjectId").orEmpty()
        questions = QuestionBank.questionsBySubject(subjectId)

        if (questions.isEmpty()) {
            Toast.makeText(requireContext(), "Savollar topilmadi", Toast.LENGTH_SHORT).show()
            findNavController().popBackStack()
            return
        }

        b.tvHeader.text = QuestionBank.subjectTitle(subjectId)

        adapter = OptionsAdapter(emptyList()) { pos ->
            onOptionClicked(pos)
        }

        b.rvOptions.layoutManager = LinearLayoutManager(requireContext())
        b.rvOptions.adapter = adapter

        b.btnNext.isEnabled = false
        b.btnNext.alpha = 0.6f

        renderQuestion()

        b.btnNext.setOnClickListener {
            if (!answered) {
                Toast.makeText(requireContext(), "Variant tanlang", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            index++
            if (index >= questions.size) {
                val bundle = Bundle().apply {
                    putString("subjectId", subjectId)
                    putInt("score", score)
                    putInt("total", questions.size)
                }
                findNavController().navigate(R.id.action_quiz_to_result, bundle)
            } else {
                renderQuestion()
            }
        }
    }

    private fun renderQuestion() {
        answered = false
        b.btnNext.isEnabled = false
        b.btnNext.alpha = 0.6f

        val q = questions[index]
        b.tvProgress.text = "${index + 1}/${questions.size}"
        b.tvQuestion.text = q.text
        b.btnNext.text = if (index == questions.lastIndex) "Finish" else "Next"

        adapter.submit(q.options.map { OptionUi(it, OptionState.NORMAL) })
    }

    private fun onOptionClicked(selectedIndex: Int) {
        if (answered) return

        answered = true
        b.btnNext.isEnabled = true
        b.btnNext.alpha = 1f

        val q = questions[index]
        val correct = q.correctIndex

        if (selectedIndex == correct) score++

        val newUi = q.options.mapIndexed { i, text ->
            when {
                i == correct -> OptionUi(text, OptionState.CORRECT)
                i == selectedIndex && selectedIndex != correct -> OptionUi(text, OptionState.WRONG)
                else -> OptionUi(text, OptionState.DISABLED)
            }
        }
        adapter.submit(newUi)
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _b = null
    }
}


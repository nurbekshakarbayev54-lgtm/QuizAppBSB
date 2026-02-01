package com.example.quizapp.ui.intro

import android.os.Bundle
import android.view.View
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.findNavController
import com.example.quizapp.R
import com.example.quizapp.data.AppPrefs
import com.example.quizapp.databinding.FragmentIntroBinding

class IntroFragment : Fragment(R.layout.fragment_intro) {

    private var _b: FragmentIntroBinding? = null
    private val b get() = _b!!

    private val pages = listOf(
        IntroPage("Fanlar bo‘yicha viktorina", "Kimyo, biologiya, fizika va boshqa fanlardan savol-javob."),
        IntroPage("Qoidalar", "Har savolda bitta variant tanlang. Natijani yakunda ko‘rasiz."),
        IntroPage("Boshlaymiz", "Fan tanlang va testni boshlang.")
    )

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        _b = FragmentIntroBinding.bind(view)

        b.pager.adapter = IntroPagerAdapter(pages)

        b.btnSkip.setOnClickListener { finishIntro() }

        b.btnNext.setOnClickListener {
            val last = pages.lastIndex
            val cur = b.pager.currentItem
            if (cur < last) {
                b.pager.currentItem = cur + 1
            } else {
                finishIntro()
            }
        }

        b.pager.registerOnPageChangeCallback(object : androidx.viewpager2.widget.ViewPager2.OnPageChangeCallback() {
            override fun onPageSelected(position: Int) {
                b.btnNext.text = if (position == pages.lastIndex) "Start" else "Next"
            }
        })
    }

    private fun finishIntro() {
        AppPrefs(requireContext()).setFirstRunFalse()
        findNavController().navigate(R.id.action_intro_to_home)
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _b = null
    }
}


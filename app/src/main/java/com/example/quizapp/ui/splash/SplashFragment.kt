package com.example.quizapp.ui.splash

import android.os.Bundle
import android.view.View
import androidx.fragment.app.Fragment
import androidx.lifecycle.lifecycleScope
import androidx.navigation.fragment.findNavController
import com.example.quizapp.R
import com.example.quizapp.data.AppPrefs
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

class SplashFragment : Fragment(R.layout.fragment_splash) {

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        viewLifecycleOwner.lifecycleScope.launch {
            delay(3000)
            val prefs = AppPrefs(requireContext())
            if (prefs.isFirstRun()) {
                findNavController().navigate(R.id.action_splash_to_intro)
            } else {
                findNavController().navigate(R.id.action_splash_to_home)
            }
        }
    }
}


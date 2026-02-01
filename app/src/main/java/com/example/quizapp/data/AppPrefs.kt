package com.example.quizapp.data

import android.content.Context

class AppPrefs(context: Context) {
    private val prefs = context.getSharedPreferences("quiz_prefs", Context.MODE_PRIVATE)

    fun isFirstRun(): Boolean = prefs.getBoolean(KEY_FIRST_RUN, true)

    fun setFirstRunFalse() {
        prefs.edit().putBoolean(KEY_FIRST_RUN, false).apply()
    }

    fun saveSubjectPercent(subjectId: String, percent: Int) {
        prefs.edit().putInt(KEY_SUBJECT_PREFIX + subjectId, percent).apply()
    }

    fun getSubjectPercent(subjectId: String): Int {
        return prefs.getInt(KEY_SUBJECT_PREFIX + subjectId, 0)
    }

    companion object {
        private const val KEY_FIRST_RUN = "first_run"
        private const val KEY_SUBJECT_PREFIX = "subject_percent_"
    }
}


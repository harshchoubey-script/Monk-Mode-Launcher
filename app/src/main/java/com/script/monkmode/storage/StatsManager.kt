package com.script.monkmode.storage

import android.content.Context

class StatsManager(
    context: Context
) {

    private val prefs =
        context.getSharedPreferences(
            "stats_prefs",
            Context.MODE_PRIVATE
        )

    companion object {

        private const val TOTAL_FOCUS_MINUTES =
            "total_focus_minutes"

        private const val TOTAL_SESSIONS =
            "total_sessions"

        private const val LONGEST_SESSION =
            "longest_session"
    }

    fun recordSession(
        minutes: Int
    ) {

        val totalMinutes =
            prefs.getInt(
                TOTAL_FOCUS_MINUTES,
                0
            )

        val sessions =
            prefs.getInt(
                TOTAL_SESSIONS,
                0
            )

        val longest =
            prefs.getInt(
                LONGEST_SESSION,
                0
            )

        prefs.edit()
            .putInt(
                TOTAL_FOCUS_MINUTES,
                totalMinutes + minutes
            )
            .putInt(
                TOTAL_SESSIONS,
                sessions + 1
            )
            .putInt(
                LONGEST_SESSION,
                maxOf(
                    longest,
                    minutes
                )
            )
            .apply()
    }

    fun getTotalMinutes(): Int {

        return prefs.getInt(
            TOTAL_FOCUS_MINUTES,
            0
        )
    }

    fun getTotalSessions(): Int {

        return prefs.getInt(
            TOTAL_SESSIONS,
            0
        )
    }

    fun getLongestSession(): Int {

        return prefs.getInt(
            LONGEST_SESSION,
            0
        )
    }
}
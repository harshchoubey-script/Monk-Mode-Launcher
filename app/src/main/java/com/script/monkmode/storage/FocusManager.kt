package com.script.monkmode.storage

import android.content.Context

class FocusManager(
    context: Context
) {

    private val prefs =
        context.getSharedPreferences(
            "focus_prefs",
            Context.MODE_PRIVATE
        )

    companion object {

        private const val FOCUS_ACTIVE =
            "focus_active"

        private const val FOCUS_END_TIME =
            "focus_end_time"

        private const val ALLOWED_APPS =
            "allowed_apps"
    }

    fun startFocus(
        minutes: Int
    ) {

        val endTime =
            System.currentTimeMillis() +
                    (minutes * 60 * 1000L)

        prefs.edit()
            .putBoolean(
                FOCUS_ACTIVE,
                true
            )
            .putLong(
                FOCUS_END_TIME,
                endTime
            )
            .apply()
    }

    fun stopFocus() {

        prefs.edit()
            .putBoolean(
                FOCUS_ACTIVE,
                false
            )
            .remove(
                FOCUS_END_TIME
            )
            .apply()
    }

    fun isFocusActive(): Boolean {

        val active =
            prefs.getBoolean(
                FOCUS_ACTIVE,
                false
            )

        if (!active) {
            return false
        }

        val endTime =
            prefs.getLong(
                FOCUS_END_TIME,
                0
            )

        if (
            System.currentTimeMillis()
            >= endTime
        ) {

            stopFocus()

            return false
        }

        return true
    }

    fun getRemainingMillis(): Long {

        val endTime =
            prefs.getLong(
                FOCUS_END_TIME,
                0
            )

        return maxOf(
            0,
            endTime - System.currentTimeMillis()
        )
    }

    fun getAllowedApps(): Set<String> {

        return prefs.getStringSet(
            ALLOWED_APPS,
            emptySet()
        ) ?: emptySet()
    }

    fun isAllowed(
        packageName: String
    ): Boolean {

        return getAllowedApps()
            .contains(packageName)
    }

    fun allowApp(
        packageName: String
    ) {

        val apps =
            getAllowedApps().toMutableSet()

        apps.add(packageName)

        prefs.edit()
            .putStringSet(
                ALLOWED_APPS,
                apps
            )
            .apply()
    }

    fun removeAllowedApp(
        packageName: String
    ) {

        val apps =
            getAllowedApps().toMutableSet()

        apps.remove(packageName)

        prefs.edit()
            .putStringSet(
                ALLOWED_APPS,
                apps
            )
            .apply()
    }
}
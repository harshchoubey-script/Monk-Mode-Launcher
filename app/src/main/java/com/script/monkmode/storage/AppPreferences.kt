package com.script.monkmode.storage

import android.content.Context

class AppPreferences(context: Context) {

    private val prefs =
        context.getSharedPreferences(
            "monk_mode_prefs",
            Context.MODE_PRIVATE
        )

    companion object {
        private const val PINNED_APPS = "pinned_apps"
        private const val HIDDEN_APPS = "hidden_apps"
    }

    fun getPinnedApps(): MutableSet<String> {
        return prefs.getStringSet(
            PINNED_APPS,
            mutableSetOf()
        )?.toMutableSet() ?: mutableSetOf()
    }

    fun getHiddenApps(): MutableSet<String> {
        return prefs.getStringSet(
            HIDDEN_APPS,
            mutableSetOf()
        )?.toMutableSet() ?: mutableSetOf()
    }

    fun pinApp(packageName: String) {
        val pinned = getPinnedApps()
        pinned.add(packageName)

        prefs.edit()
            .putStringSet(PINNED_APPS, pinned)
            .apply()
    }

    fun unpinApp(packageName: String) {
        val pinned = getPinnedApps()
        pinned.remove(packageName)

        prefs.edit()
            .putStringSet(PINNED_APPS, pinned)
            .apply()
    }

    fun hideApp(packageName: String) {
        val hidden = getHiddenApps()
        hidden.add(packageName)

        prefs.edit()
            .putStringSet(HIDDEN_APPS, hidden)
            .apply()
    }

    fun unhideApp(packageName: String) {
        val hidden = getHiddenApps()
        hidden.remove(packageName)

        prefs.edit()
            .putStringSet(HIDDEN_APPS, hidden)
            .apply()
    }

    fun isPinned(packageName: String): Boolean {
        return getPinnedApps().contains(packageName)
    }

    fun isHidden(packageName: String): Boolean {
        return getHiddenApps().contains(packageName)
    }
}
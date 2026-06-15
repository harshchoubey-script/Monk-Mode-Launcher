package com.script.monkmode.viewmodel

import android.content.Intent
import android.content.pm.PackageManager
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import com.script.monkmode.data.AppInfo
import com.script.monkmode.storage.AppPreferences

class HomeViewModel : ViewModel() {

    var apps by mutableStateOf<List<AppInfo>>(emptyList())
        private set

    var refreshTrigger by mutableIntStateOf(0)
        private set

    fun loadApps(
        pm: PackageManager
    ) {

        val intent = Intent(Intent.ACTION_MAIN).apply {
            addCategory(Intent.CATEGORY_LAUNCHER)
        }

        apps =
            pm.queryIntentActivities(
                intent,
                PackageManager.MATCH_ALL
            )
                .map {
                    AppInfo(
                        appName = it.loadLabel(pm).toString(),
                        packageName = it.activityInfo.packageName,
                        icon = it.loadIcon(pm)
                    )
                }
                .distinctBy {
                    it.packageName
                }
                .sortedBy {
                    it.appName.lowercase()
                }
    }

    fun pinOrUnpin(
        preferences: AppPreferences,
        packageName: String
    ) {

        if (
            preferences.isPinned(packageName)
        ) {
            preferences.unpinApp(packageName)
        } else {
            preferences.pinApp(packageName)
        }

        refreshTrigger++
    }

    fun hideApp(
        preferences: AppPreferences,
        packageName: String
    ) {

        preferences.hideApp(packageName)

        refreshTrigger++
    }

    fun unhideApp(
        preferences: AppPreferences,
        packageName: String
    ) {

        preferences.unhideApp(packageName)

        refreshTrigger++
    }
}
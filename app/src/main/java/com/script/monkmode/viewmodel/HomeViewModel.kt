package com.script.monkmode.viewmodel

import android.app.Application
import android.content.Intent
import androidx.lifecycle.AndroidViewModel
import com.script.monkmode.data.AppInfo

class HomeViewModel(application: Application) :
    AndroidViewModel(application) {

    fun getInstalledApps(): List<AppInfo> {

        val pm = getApplication<Application>().packageManager

        val intent = Intent(Intent.ACTION_MAIN, null)
        intent.addCategory(Intent.CATEGORY_LAUNCHER)

        val apps = pm.queryIntentActivities(intent, 0)

        return apps.map {
            AppInfo(
                appName = it.loadLabel(pm).toString(),
                packageName = it.activityInfo.packageName
            )
        }.sortedBy { it.appName }
    }
}
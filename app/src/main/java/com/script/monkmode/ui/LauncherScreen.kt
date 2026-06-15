package com.script.monkmode.ui

import android.content.Intent
import android.content.pm.PackageManager
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.input.TextFieldValue
import androidx.compose.ui.unit.dp
import com.script.monkmode.data.AppInfo
import com.script.monkmode.storage.AppPreferences
import com.script.monkmode.storage.FocusManager
import com.script.monkmode.storage.StatsManager
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.delay
import kotlinx.coroutines.withContext

@Composable
fun LauncherScreen(
    pm: PackageManager
) {

    val context = LocalContext.current

    val preferences = remember {
        AppPreferences(context)
    }

    val focusManager = remember {
        FocusManager(context)
    }

    val statsManager = remember {
        StatsManager(context)
    }

    var activeFocusMinutes by remember {
        mutableIntStateOf(0)
    }

    var apps by remember {
        mutableStateOf<List<AppInfo>>(emptyList())
    }

    var searchText by remember {
        mutableStateOf(TextFieldValue(""))
    }

    var selectedApp by remember {
        mutableStateOf<AppInfo?>(null)
    }

    var showAppDialog by remember {
        mutableStateOf(false)
    }

    var showHiddenAppsDialog by remember {
        mutableStateOf(false)
    }

    var showFocusDialog by remember {
        mutableStateOf(false)
    }

    var showCustomTimerDialog by remember {
        mutableStateOf(false)
    }

    var customMinutes by remember {
        mutableStateOf("")
    }

    var refreshTrigger by remember {
        mutableIntStateOf(0)
    }

    var showBlockedDialog by remember {
        mutableStateOf(false)
    }

    var showFocusCompletedDialog by remember {
        mutableStateOf(false)
    }

    var focusSessionRecorded by remember {
        mutableStateOf(false)
    }

    var focusStoppedManually by remember {
        mutableStateOf(false)
    }

    var completedMinutes by remember {
        mutableIntStateOf(0)
    }

    var focusText by remember {
        mutableStateOf("FOCUS: OFF")
    }

    var showStatsDialog by remember {
        mutableStateOf(false)
    }

    LaunchedEffect(Unit) {

        while (true) {

            if (focusManager.isFocusActive()) {

                val remaining =
                    focusManager.getRemainingMillis()

                val hours =
                    remaining / (1000 * 60 * 60)

                val minutes =
                    (remaining / (1000 * 60)) % 60

                val seconds =
                    (remaining / 1000) % 60

                focusText =
                    String.format(
                        "FOCUS: %02d:%02d:%02d",
                        hours,
                        minutes,
                        seconds
                    )

            } else {

                if (
                    activeFocusMinutes > 0 &&
                    !focusSessionRecorded &&
                    !focusStoppedManually
                ) {

                    completedMinutes =
                        activeFocusMinutes

                    showFocusCompletedDialog = true

                    focusSessionRecorded = true
                }

                focusText = "FOCUS: OFF"
            }

            delay(1000)
        }
    }

    LaunchedEffect(refreshTrigger) {

        apps = withContext(Dispatchers.IO) {

            val intent = Intent(Intent.ACTION_MAIN).apply {
                addCategory(Intent.CATEGORY_LAUNCHER)
            }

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
    }

    val hiddenApps = preferences.getHiddenApps()
    val pinnedPackages = preferences.getPinnedApps()

    val visibleApps = apps.filter {
        !hiddenApps.contains(it.packageName)
    }

    val searchedApps = visibleApps.filter {
        it.appName.contains(
            searchText.text,
            ignoreCase = true
        )
    }

    val pinnedApps = searchedApps.filter {
        pinnedPackages.contains(it.packageName)
    }

    val normalApps = searchedApps.filter {
        !pinnedPackages.contains(it.packageName)
    }

    Surface(
        modifier = Modifier.fillMaxSize(),
        color = Color.Black
    ) {

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(20.dp)
        ) {

            HeaderSection(
                focusText = focusText,

                onLongPress = {
                    if(
                        focusManager.isFocusActive()
                    ){
                        return@HeaderSection
                    }
                    showHiddenAppsDialog = true
                },

                onFocusLongPress = {
                    showFocusDialog = true
                },

                onStatsClick = {
                    showStatsDialog = true
                }
            )

            OutlinedTextField(
                value = searchText,
                onValueChange = {
                    searchText = it
                },
                modifier = Modifier.fillMaxWidth(),
                label = {
                    Text(
                        "Search",
                        color = Color.LightGray
                    )
                },
                textStyle = TextStyle(
                    color = Color.White
                ),
                colors = OutlinedTextFieldDefaults.colors(
                    focusedTextColor = Color.White,
                    unfocusedTextColor = Color.White,
                    cursorColor = Color.White,
                    focusedBorderColor = Color.Gray,
                    unfocusedBorderColor = Color.DarkGray
                )
            )

            Spacer(
                modifier = Modifier.height(16.dp)
            )

            AppList(
                pinnedApps = pinnedApps,
                normalApps = normalApps,

                onAppClick = { app ->
                    if(
                        focusManager.isFocusActive()&&
                        !focusManager.isAllowed(
                            app.packageName
                        )
                    ){
                        selectedApp=app
                        showBlockedDialog = true
                    } else {


                        pm.getLaunchIntentForPackage(
                            app.packageName
                        )?.let {
                            context.startActivity(it)
                        }
                    }
                },

                onAppLongClick = { app ->
                    if(
                        focusManager.isFocusActive()
                    ){
                        return@AppList
                    }
                    selectedApp = app
                    showAppDialog = true
                }
            )
        }
    }

    selectedApp?.let { app ->

        if (showAppDialog) {

            AppOptionsDialog(
                app = app,


            isPinned = preferences.isPinned(
                app.packageName
            ),

            isFocusAllowed =
                focusManager.isAllowed(
                    app.packageName
                ),

            focusLocked =
                focusManager.isFocusActive(),

            onPinToggle = {

                if (
                    preferences.isPinned(
                        app.packageName
                    )
                ) {
                    preferences.unpinApp(
                        app.packageName
                    )
                } else {
                    preferences.pinApp(
                        app.packageName
                    )
                }

                refreshTrigger++
                showAppDialog = false
            },

            onHide = {

                preferences.hideApp(
                    app.packageName
                )

                refreshTrigger++
                showAppDialog = false
            },

            onFocusToggle = {

                if (
                    focusManager.isAllowed(
                        app.packageName
                    )
                ) {

                    focusManager.removeAllowedApp(
                        app.packageName
                    )

                } else {

                    focusManager.allowApp(
                        app.packageName
                    )
                }

                showAppDialog = false
            },

            onDismiss = {
                showAppDialog = false
            }

            )

        }
    }

    if (showHiddenAppsDialog) {

        HiddenAppsDialog(
            apps = apps,
            hiddenApps = hiddenApps,

            onUnhide = { packageName ->

                preferences.unhideApp(
                    packageName
                )

                refreshTrigger++
            },

            onDismiss = {
                showHiddenAppsDialog = false
            }
        )
    }

    if (showFocusDialog) {

        FocusDialog(

            onStart30 = {
                activeFocusMinutes = 30
                focusSessionRecorded = false
                focusStoppedManually = false
                focusManager.startFocus(30)
                showFocusDialog = false
            },

            onStart60 = {
                activeFocusMinutes = 60
                focusSessionRecorded = false
                focusStoppedManually = false
                focusManager.startFocus(60)
                showFocusDialog = false
            },

            onStart90 = {
                activeFocusMinutes = 90
                focusSessionRecorded = false
                focusStoppedManually = false
                focusManager.startFocus(90)
                showFocusDialog = false
            },

            onCustomTimer = {
                showFocusDialog = false
                showCustomTimerDialog = true
            },

            onStopFocus = {
                focusStoppedManually = true
                focusManager.stopFocus()
                showFocusDialog = false
            },

            onDismiss = {
                showFocusDialog = false
            }
        )
    }

    if (
        showBlockedDialog &&
        selectedApp != null
    ) {

        BlockedAppDialog(

            appName = selectedApp!!.appName,

            onDismiss = {
                showBlockedDialog = false
            }
        )
    }

    if (showCustomTimerDialog) {

        CustomTimerDialog(

            customMinutes = customMinutes,

            onMinutesChange = {
                customMinutes = it
            },

            onStart = {

                val minutes =
                    customMinutes.toIntOrNull()

                if (
                    minutes != null &&
                    minutes > 0
                ) {
                    activeFocusMinutes = minutes

                    focusSessionRecorded = false

                    focusStoppedManually = false

                    focusManager.startFocus(
                        minutes
                    )

                    customMinutes = ""

                    showCustomTimerDialog = false
                }
            },

            onDismiss = {
                showCustomTimerDialog = false
            }
        )
    }

    if (showFocusCompletedDialog) {

        FocusCompletedDialog(

            completedMinutes = completedMinutes,

            onDismiss = {

                statsManager.recordSession(
                    completedMinutes
                )

                showFocusCompletedDialog = false
            }
        )
    }

    if (showStatsDialog) {

        StatsDialog(

            totalMinutes =
                statsManager.getTotalMinutes(),

            totalSessions =
                statsManager.getTotalSessions(),

            longestSession =
                statsManager.getLongestSession(),

            onDismiss = {
                showStatsDialog = false
            }
        )
    }
}
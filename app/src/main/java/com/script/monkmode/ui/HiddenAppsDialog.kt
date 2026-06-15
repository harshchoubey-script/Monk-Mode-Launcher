package com.script.monkmode.ui

import androidx.compose.foundation.layout.Column
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import com.script.monkmode.data.AppInfo

@Composable
fun HiddenAppsDialog(
    apps: List<AppInfo>,
    hiddenApps: Set<String>,
    onUnhide: (String) -> Unit,
    onDismiss: () -> Unit
) {

    AlertDialog(
        onDismissRequest = onDismiss,
        title = {
            Text("Hidden Apps")
        },
        text = {

            Column {

                hiddenApps.forEach { packageName ->

                    val app =
                        apps.find {
                            it.packageName == packageName
                        }

                    if (app != null) {

                        TextButton(
                            onClick = {
                                onUnhide(packageName)
                            }
                        ) {
                            Text(
                                "Unhide ${app.appName}"
                            )
                        }
                    }
                }

                if (hiddenApps.isEmpty()) {

                    Text(
                        "No Hidden Apps"
                    )
                }
            }
        },
        confirmButton = {

            TextButton(
                onClick = onDismiss
            ) {
                Text("Close")
            }
        }
    )
}
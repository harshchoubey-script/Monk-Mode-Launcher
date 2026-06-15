package com.script.monkmode.ui

import androidx.compose.foundation.layout.Column
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable

@Composable
fun FocusDialog(
    onStart30: () -> Unit,
    onStart60: () -> Unit,
    onStart90: () -> Unit,
    onCustomTimer: () -> Unit,
    onStopFocus: () -> Unit,
    onDismiss: () -> Unit
) {

    AlertDialog(

        onDismissRequest = onDismiss,

        title = {
            Text("Focus Mode")
        },

        text = {

            Column {

                TextButton(onClick = onStart30) {
                    Text("30 Minutes")
                }

                TextButton(onClick = onStart60) {
                    Text("60 Minutes")
                }

                TextButton(onClick = onStart90) {
                    Text("90 Minutes")
                }

                TextButton(onClick = onCustomTimer) {
                    Text("Custom Timer")
                }

                TextButton(onClick = onStopFocus) {
                    Text("Stop Focus")
                }
            }
        },

        confirmButton = {}
    )
}
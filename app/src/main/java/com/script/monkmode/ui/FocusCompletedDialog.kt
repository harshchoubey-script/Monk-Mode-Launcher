package com.script.monkmode.ui

import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable

@Composable
fun FocusCompletedDialog(

    completedMinutes: Int,

    onDismiss: () -> Unit

) {

    AlertDialog(

        onDismissRequest = onDismiss,

        title = {
            Text("MONK MODE")
        },

        text = {

            Text(
                "Focus session completed.\n\nDuration: $completedMinutes minutes"
            )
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
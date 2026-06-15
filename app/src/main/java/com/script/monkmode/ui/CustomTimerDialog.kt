package com.script.monkmode.ui

import androidx.compose.material3.AlertDialog
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable

@Composable
fun CustomTimerDialog(
    customMinutes: String,
    onMinutesChange: (String) -> Unit,
    onStart: () -> Unit,
    onDismiss: () -> Unit
) {

    AlertDialog(

        onDismissRequest = onDismiss,

        title = {
            Text("Custom Timer")
        },

        text = {

            OutlinedTextField(
                value = customMinutes,
                onValueChange = onMinutesChange,
                label = {
                    Text("Minutes")
                }
            )
        },

        confirmButton = {

            TextButton(
                onClick = onStart
            ) {
                Text("Start")
            }
        },

        dismissButton = {

            TextButton(
                onClick = onDismiss
            ) {
                Text("Cancel")
            }
        }
    )
}
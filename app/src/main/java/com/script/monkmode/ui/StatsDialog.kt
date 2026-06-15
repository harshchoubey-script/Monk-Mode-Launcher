package com.script.monkmode.ui

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.unit.dp

@Composable
fun StatsDialog(

    totalMinutes: Int,

    totalSessions: Int,

    longestSession: Int,

    onDismiss: () -> Unit

) {

    AlertDialog(

        onDismissRequest = onDismiss,

        title = {
            Text("MONK MODE STATS")
        },

        text = {

            Column {

                Text(
                    "Total Focus Time: $totalMinutes min"
                )

                Spacer(
                    modifier = androidx.compose.ui.Modifier.height(8.dp)
                )

                Text(
                    "Total Sessions: $totalSessions"
                )

                Spacer(
                    modifier = androidx.compose.ui.Modifier.height(8.dp)
                )

                Text(
                    "Longest Session: $longestSession min"
                )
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
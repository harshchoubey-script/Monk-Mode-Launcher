package com.script.monkmode.ui

import androidx.compose.foundation.layout.Column
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import com.script.monkmode.data.AppInfo

@Composable
fun AppOptionsDialog(
    app: AppInfo,
    isPinned: Boolean,
    isFocusAllowed: Boolean,
    focusLocked: Boolean,
    onPinToggle: () -> Unit,
    onHide: () -> Unit,
    onFocusToggle: () -> Unit,
    onDismiss: () -> Unit
) {


    AlertDialog(
        onDismissRequest = onDismiss,

        title = {
            Text(app.appName)
        },

        text = {

            Column {

                if (focusLocked) {

                    Text(
                        "Focus Mode is active.\nFocus settings are locked."
                    )

                } else {

                    Text("Choose Action")

                    TextButton(
                        onClick = onFocusToggle
                    ) {

                        Text(
                            if (isFocusAllowed)
                                "Remove From Focus List"
                            else
                                "Allow During Focus"
                        )
                    }
                }
            }
        },

        confirmButton = {

            TextButton(
                onClick = onPinToggle
            ) {

                Text(
                    if (isPinned)
                        "Unpin"
                    else
                        "Pin"
                )
            }
        },

        dismissButton = {

            TextButton(
                onClick = onHide
            ) {
                Text("Hide")
            }
        }
    )


}

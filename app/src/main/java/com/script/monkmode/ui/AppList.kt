package com.script.monkmode.ui

import androidx.compose.foundation.ExperimentalFoundationApi
import androidx.compose.foundation.combinedClickable
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.script.monkmode.data.AppInfo

@OptIn(ExperimentalFoundationApi::class)
@Composable
fun AppList(
    pinnedApps: List<AppInfo>,
    normalApps: List<AppInfo>,
    onAppClick: (AppInfo) -> Unit,
    onAppLongClick: (AppInfo) -> Unit
) {

    LazyColumn {

        if (pinnedApps.isNotEmpty()) {

            item {

                Text(
                    text = "PINNED",
                    color = Color.Gray,
                    fontSize = 14.sp
                )
            }

            items(pinnedApps) { app ->

                Text(
                    text = app.appName,
                    color = Color.White,
                    fontSize = 20.sp,
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 10.dp)
                        .combinedClickable(
                            onClick = {
                                onAppClick(app)
                            },
                            onLongClick = {
                                onAppLongClick(app)
                            }
                        )
                )
            }

            item {

                Text(
                    text = "ALL APPS",
                    color = Color.Gray,
                    fontSize = 14.sp,
                    modifier = Modifier.padding(top = 16.dp)
                )
            }
        }

        items(normalApps) { app ->

            Text(
                text = app.appName,
                color = Color.White,
                fontSize = 20.sp,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 10.dp)
                    .combinedClickable(
                        onClick = {
                            onAppClick(app)
                        },
                        onLongClick = {
                            onAppLongClick(app)
                        }
                    )
            )
        }
    }
}
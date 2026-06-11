package com.script.monkmode

import android.content.Intent
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.script.monkmode.data.AppInfo
import com.script.monkmode.ui.theme.MonkModeTheme

class MainActivity : ComponentActivity() {


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        val apps = getInstalledApps()
        println("TOTAL APPS = ${apps.size}")

        setContent {
            MonkModeTheme {
                LauncherScreen(apps)
            }
        }
    }

    private fun getInstalledApps(): List<AppInfo> {

        val pm = packageManager

        val intent = Intent(Intent.ACTION_MAIN, null)
        intent.addCategory(Intent.CATEGORY_LAUNCHER)

        return pm.queryIntentActivities(intent, 0)
            .map {
                AppInfo(
                    appName = it.loadLabel(pm).toString(),
                    packageName = it.activityInfo.packageName
                )
            }
            .sortedBy { it.appName }
    }


}

@Composable
fun LauncherScreen(apps: List<AppInfo>) {


    val context = LocalContext.current
    var searchText by remember { mutableStateOf("") }

    val filteredApps = apps.filter {
        it.appName.contains(searchText, ignoreCase = true)
    }

    Scaffold(
        modifier = Modifier.fillMaxSize()
    ) { innerPadding ->

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .padding(16.dp)
        ) {

            Text(
                text = "MONK MODE",
                style = MaterialTheme.typography.headlineLarge
            )

            Spacer(modifier = Modifier.height(16.dp))

            OutlinedTextField(
                value = searchText,
                onValueChange = { searchText = it },
                label = { Text("Search Apps") },
                modifier = Modifier.fillMaxWidth()
            )

            Spacer(modifier = Modifier.height(16.dp))

            LazyColumn {

                items(filteredApps) { app ->

                    Text(
                        text = app.appName,
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(vertical = 12.dp)
                            .clickable {

                                val launchIntent =
                                    context.packageManager
                                        .getLaunchIntentForPackage(
                                            app.packageName
                                        )

                                launchIntent?.let {
                                    context.startActivity(it)
                                }
                            }
                    )
                }
            }
        }
    }


}

@Preview(showBackground = true)
@Composable
fun PreviewScreen() {


    MonkModeTheme {

        LauncherScreen(
            listOf(
                AppInfo("Play Store", "com.android.vending"),
                AppInfo("Settings", "com.android.settings")
            )
        )
    }


}

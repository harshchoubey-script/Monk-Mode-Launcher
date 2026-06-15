package com.script.monkmode.ui

import androidx.compose.foundation.ExperimentalFoundationApi
import androidx.compose.foundation.combinedClickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import kotlinx.coroutines.delay
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

@OptIn(ExperimentalFoundationApi::class)
@Composable
fun HeaderSection(
    focusText: String,
    onLongPress: () -> Unit,
    onFocusLongPress: () -> Unit,
    onStatsClick: () -> Unit
) {

    var currentTime by remember {
        mutableStateOf(System.currentTimeMillis())
    }

    LaunchedEffect(Unit) {

        while (true) {

            currentTime =
                System.currentTimeMillis()

            delay(1000)
        }
    }

    val dateFormatter =
        SimpleDateFormat(
            "dd MMMM yyyy",
            Locale.getDefault()
        )

    val timeFormatter =
        SimpleDateFormat(
            "hh:mm:ss a",
            Locale.getDefault()
        )

    Spacer(
        modifier = Modifier.height(30.dp)
    )

    Column {

        Text(
            text = "MONK MODE",
            color = Color.White,
            fontSize = 30.sp,
            modifier = Modifier.combinedClickable(
                onClick = {},
                onLongClick = onLongPress
            )
        )

        Spacer(
            modifier = Modifier.height(6.dp)
        )

        Text(
            text = dateFormatter.format(
                Date(currentTime)
            ),
            color = Color.Gray,
            fontSize = 14.sp
        )

        Text(
            text = timeFormatter.format(
                Date(currentTime)
            ),
            color = Color.Gray,
            fontSize = 14.sp
        )

        Spacer(
            modifier = Modifier.height(8.dp)
        )

        Text(
            text = focusText,
            color = Color(0xFF4CAF50),
            fontSize = 14.sp,
            modifier = Modifier.combinedClickable(
                onClick = {},
                onLongClick = onFocusLongPress
            )
        )

        Text(
            text = "STATS",
            color = Color.Gray,
            fontSize = 14.sp,
            modifier = Modifier.combinedClickable(
                onClick = onStatsClick,
                onLongClick = {}
            )
        )

        Spacer(
            modifier = Modifier.height(20.dp)
        )
    }
}
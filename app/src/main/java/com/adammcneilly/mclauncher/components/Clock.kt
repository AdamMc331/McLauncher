package com.adammcneilly.mclauncher.components

import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import android.content.IntentFilter
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.material3.LocalContentColor
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.adammcneilly.mclauncher.PaparazziConfig
import com.adammcneilly.mclauncher.theme.goldmanFontFamily
import java.time.LocalDateTime
import java.time.format.DateTimeFormatter

private fun getFormattedTime(
    time: LocalDateTime,
): String {
    return DateTimeFormatter.ofPattern("hh\nmm").format(time)
}

private fun getFormattedDate(
    date: LocalDateTime,
): String {
    return DateTimeFormatter.ofPattern("EEEE, MMMM dd, yyyy").format(date)
}

@Composable
fun Clock(
    currentTimeProvider: () -> LocalDateTime,
    modifier: Modifier = Modifier,
    color: Color = Color.White,
) {
    val context = LocalContext.current

    var timeText by remember {
        mutableStateOf(
            getFormattedTime(currentTimeProvider()),
        )
    }

    var dateText by remember {
        mutableStateOf(
            getFormattedDate(currentTimeProvider()),
        )
    }

    DisposableEffect(context) {
        val receiver = object : BroadcastReceiver() {
            override fun onReceive(
                ctx: Context?,
                intent: Intent?,
            ) {
                timeText = getFormattedTime(currentTimeProvider())
                dateText = getFormattedDate(currentTimeProvider())
            }
        }

        val filter = IntentFilter().apply {
            addAction(Intent.ACTION_TIME_TICK)
            addAction(Intent.ACTION_TIME_CHANGED)
            addAction(Intent.ACTION_TIMEZONE_CHANGED)
        }

        context.registerReceiver(receiver, filter)

        onDispose {
            context.unregisterReceiver(receiver)
        }
    }

    CompositionLocalProvider(
        LocalContentColor provides color,
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(8.dp),
            modifier = modifier,
        ) {
            Text(
                text = timeText,
                style = MaterialTheme.typography.displayLargeEmphasized.copy(
                    lineHeight = 75.sp,
                ),
                fontSize = 100.sp,
                fontFamily = goldmanFontFamily,
            )

            Text(
                text = dateText,
                style = MaterialTheme.typography.titleMediumEmphasized,
                fontFamily = goldmanFontFamily,
            )
        }
    }
}

@Composable
@Preview
@PaparazziConfig(0.0)
fun ClockPreview() {
    Clock(
        currentTimeProvider = {
            LocalDateTime.now()
        },
    )
}

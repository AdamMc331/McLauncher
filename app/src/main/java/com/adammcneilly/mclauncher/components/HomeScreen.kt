package com.adammcneilly.mclauncher.components

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.systemBarsPadding
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.PreviewLightDark
import androidx.compose.ui.unit.dp
import java.time.LocalDateTime

@Composable
fun HomeScreen(
    currentTimeProvider: () -> LocalDateTime,
    modifier: Modifier = Modifier,
) {
    Box(
        modifier = modifier
            .fillMaxSize()
            .systemBarsPadding()
            .padding(16.dp),
    ) {
        Clock(
            currentTimeProvider = currentTimeProvider,
            modifier = Modifier
                .align(Alignment.BottomCenter),
        )
    }
}

@Composable
@PreviewLightDark
private fun HomeScreenPreview() {
    HomeScreen(
        currentTimeProvider = {
            LocalDateTime.now()
        },
    )
}

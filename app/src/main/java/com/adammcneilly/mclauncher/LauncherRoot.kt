package com.adammcneilly.mclauncher

import androidx.compose.foundation.layout.Box
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier

@Composable
fun LauncherRoot(
    viewModel: LauncherViewModel,
    modifier: Modifier = Modifier,
) {
    Box(
        modifier = modifier,
    ) {
        HomeScreen(
            viewModel = viewModel,
        )
    }
}

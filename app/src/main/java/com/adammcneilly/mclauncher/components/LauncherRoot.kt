package com.adammcneilly.mclauncher.components

import androidx.compose.foundation.layout.Box
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.adammcneilly.mclauncher.LauncherViewModel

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

package com.adammcneilly.mclauncher.components

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.gestures.detectVerticalDragGestures
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.input.pointer.pointerInput
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.adammcneilly.mclauncher.LauncherViewModel

@Composable
fun LauncherRoot(
    viewModel: LauncherViewModel,
    modifier: Modifier = Modifier,
) {
    val state = viewModel.state.collectAsStateWithLifecycle()

    BackHandler {
        if (state.value.searching) {
            viewModel.closeSearch()
        }
    }

    HomeScreen(
        state = state.value,
        currentTimeProvider = viewModel::getCurrentTime,
        onSearchQueryChanged = viewModel::onSearchQueryChanged,
        onAppClick = viewModel::launchApp,
        modifier = modifier
            .pointerInput(Unit) {
                detectVerticalDragGestures { _, dragAmount ->
                    if (dragAmount < -8f) {
                        viewModel.openSearch()
                    } else if (dragAmount > 8f) {
                        viewModel.closeSearch()
                    }
                }
            },
    )
}

package com.adammcneilly.mclauncher.components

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

    HomeScreen(
        searching = state.value.searching,
        searchQuery = state.value.searchQuery,
        currentTimeProvider = viewModel::getCurrentTime,
        onSearchQueryChanged = viewModel::onSearchQueryChanged,
        modifier = modifier
            .pointerInput(Unit) {
                detectVerticalDragGestures { _, dragAmount ->
                    if (dragAmount < -8f) {
                        viewModel.onSwipeUp()
                    } else if (dragAmount > 8f) {
                        viewModel.onSwipeDown()
                    }
                }
            },
    )
}

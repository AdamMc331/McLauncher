package com.adammcneilly.mclauncher.components

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.focus.FocusRequester
import androidx.compose.ui.focus.focusRequester
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.adammcneilly.mclauncher.LauncherUiState
import com.adammcneilly.mclauncher.models.App
import com.adammcneilly.mclauncher.models.Profile
import java.time.LocalDateTime

@Composable
fun HomeScreen(
    state: LauncherUiState,
    currentTimeProvider: () -> LocalDateTime,
    onSearchQueryChanged: (String) -> Unit,
    onAppClick: (App) -> Unit,
    modifier: Modifier = Modifier,
) {
    val searchFocusRequester = remember {
        FocusRequester()
    }

    LaunchedEffect(state.searching) {
        if (state.searching) {
            searchFocusRequester.requestFocus()
        }
    }

    Column(
        modifier = modifier
            .fillMaxSize()
            .statusBarsPadding()
            .padding(16.dp),
    ) {
        AnimatedVisibility(state.searching) {
            Column {
                OutlinedTextField(
                    colors = OutlinedTextFieldDefaults.colors(
                        unfocusedBorderColor = Color.White,
                        unfocusedPlaceholderColor = Color.White,
                        focusedBorderColor = Color.White,
                        focusedPlaceholderColor = Color.White,
                        cursorColor = Color.White,
                        focusedTextColor = Color.White,
                    ),
                    value = state.searchQuery,
                    onValueChange = onSearchQueryChanged,
                    modifier = Modifier
                        .fillMaxWidth()
                        .focusRequester(searchFocusRequester),
                    shape = CircleShape,
                    placeholder = {
                        Text(
                            text = "Search Apps",
                        )
                    },
                )

                AppGrid(
                    apps = state.apps,
                    profileType = Profile.Type.Personal,
                    onAppClick = onAppClick,
                )
            }
        }

        Spacer(
            modifier = Modifier
                .weight(1F),
        )

        AnimatedVisibility(
            visible = !state.searching,
            modifier = Modifier
                .align(Alignment.CenterHorizontally),
        ) {
            Clock(
                currentTimeProvider = currentTimeProvider,
                modifier = Modifier
                    .navigationBarsPadding(),
            )
        }
    }
}

@Composable
@Preview
fun HomeScreenPreview() {
    HomeScreen(
        state = LauncherUiState(),
        onSearchQueryChanged = {},
        currentTimeProvider = {
            LocalDateTime.of(2027, 1, 1, 10, 10)
        },
        onAppClick = {},
    )
}

package com.adammcneilly.mclauncher.components

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.systemBarsPadding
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
import java.time.LocalDateTime

@Composable
fun HomeScreen(
    currentTimeProvider: () -> LocalDateTime,
    searching: Boolean,
    searchQuery: String,
    onSearchQueryChanged: (String) -> Unit,
    modifier: Modifier = Modifier,
) {
    val searchFocusRequester = remember {
        FocusRequester()
    }

    LaunchedEffect(searching) {
        if (searching) {
            searchFocusRequester.requestFocus()
        }
    }

    Column(
        modifier = modifier
            .fillMaxSize()
            .systemBarsPadding()
            .padding(16.dp),
    ) {
        if (searching) {
            OutlinedTextField(
                colors = OutlinedTextFieldDefaults.colors(
                    unfocusedBorderColor = Color.White,
                    unfocusedPlaceholderColor = Color.White,
                    focusedBorderColor = Color.White,
                    focusedPlaceholderColor = Color.White,
                    cursorColor = Color.White,
                    focusedTextColor = Color.White,
                ),
                value = searchQuery,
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
        }

        Spacer(
            modifier = Modifier
                .weight(1F),
        )

        Clock(
            currentTimeProvider = currentTimeProvider,
            modifier = Modifier
                .align(Alignment.CenterHorizontally),
        )
    }
}

@Composable
@Preview
fun HomeScreenPreview() {
    HomeScreen(
        searching = false,
        searchQuery = "",
        onSearchQueryChanged = {},
        currentTimeProvider = {
            LocalDateTime.of(2027, 1, 1, 10, 10)
        },
    )
}

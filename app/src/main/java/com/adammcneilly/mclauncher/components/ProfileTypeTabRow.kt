package com.adammcneilly.mclauncher.components

import androidx.compose.material3.PrimaryTabRow
import androidx.compose.material3.Tab
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.adammcneilly.mclauncher.models.Profile

@Composable
fun ProfileTypeTabRow(
    profiles: List<Profile>,
    selectedTabIndex: Int,
    onTabClick: (Int) -> Unit,
    modifier: Modifier = Modifier,
) {
    PrimaryTabRow(
        selectedTabIndex = selectedTabIndex,
        modifier = modifier,
    ) {
        profiles.forEachIndexed { index, profile ->
            Tab(
                selected = (selectedTabIndex == index),
                onClick = {
                    onTabClick.invoke(index)
                },
                text = {
                    Text(
                        text = profile.type.name,
                    )
                },
            )
        }
    }
}

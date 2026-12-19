package com.adammcneilly.mclauncher.components

import androidx.compose.material3.PrimaryTabRow
import androidx.compose.material3.Tab
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.adammcneilly.mclauncher.models.UserProfileType

@Composable
fun ProfileTypeTabRow(
    profileTypes: List<UserProfileType>,
    selectedTabIndex: Int,
    onTabClick: (Int) -> Unit,
    modifier: Modifier = Modifier,
) {
    PrimaryTabRow(
        selectedTabIndex = selectedTabIndex,
        modifier = modifier,
    ) {
        profileTypes.forEachIndexed { index, profileType ->
            Tab(
                selected = (selectedTabIndex == index),
                onClick = {
                    onTabClick.invoke(index)
                },
                text = {
                    Text(
                        text = profileType.name,
                    )
                },
            )
        }
    }
}

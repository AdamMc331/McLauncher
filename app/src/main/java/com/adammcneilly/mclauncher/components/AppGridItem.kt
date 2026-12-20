package com.adammcneilly.mclauncher.components

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.tooling.preview.PreviewParameter
import androidx.compose.ui.tooling.preview.PreviewParameterProvider
import androidx.compose.ui.unit.dp
import com.adammcneilly.mclauncher.R
import com.adammcneilly.mclauncher.models.App
import com.adammcneilly.mclauncher.models.UserProfileType
import com.adammcneilly.mclauncher.theme.McLauncherTheme
import com.google.accompanist.drawablepainter.rememberDrawablePainter

@Composable
fun AppGridItem(
    app: App,
    modifier: Modifier = Modifier,
) {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(8.dp),
        modifier = modifier,
    ) {
        Box {
            Image(
                painter = rememberDrawablePainter(app.icon),
                contentDescription = app.name,
                modifier = Modifier
                    .size(60.dp)
                    .clip(CircleShape),
            )

            if (app.profileTypeIcon != null) {
                Box(
                    modifier = Modifier
                        .offset(x = 2.dp, y = 2.dp)
                        .background(
                            color = MaterialTheme.colorScheme.primaryContainer,
                            shape = CircleShape,
                        ).size(28.dp)
                        .align(Alignment.BottomEnd),
                ) {
                    Icon(
                        imageVector = app.profileTypeIcon,
                        contentDescription = null,
                        tint = MaterialTheme.colorScheme.onPrimaryContainer,
                        modifier = Modifier
                            .size(16.dp)
                            .align(Alignment.Center),
                    )
                }
            }
        }

        Text(
            text = app.name,
            style = MaterialTheme.typography.titleSmall,
            overflow = TextOverflow.Ellipsis,
            maxLines = 1,
        )
    }
}

@Preview
@Composable
fun AppGridItemPreview(
    @PreviewParameter(UserProfileTypePreviewParameterProvider::class) profileType: UserProfileType,
) {
    val app = App(
        name = "Test App",
        packageName = "test.app",
        icon = LocalContext.current.resources.getDrawable(R.drawable.ic_launcher_background, null),
        profileType = profileType,
    )

    McLauncherTheme {
        AppGridItem(
            app = app,
        )
    }
}

private class UserProfileTypePreviewParameterProvider : PreviewParameterProvider<UserProfileType> {
    override val values = UserProfileType.entries.asSequence()

    override fun getDisplayName(
        index: Int,
    ): String {
        return UserProfileType.entries[index].name
    }
}

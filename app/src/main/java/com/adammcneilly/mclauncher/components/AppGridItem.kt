package com.adammcneilly.mclauncher.components

import android.content.ComponentName
import android.os.UserHandle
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
import com.adammcneilly.mclauncher.models.LauncherApp
import com.adammcneilly.mclauncher.models.Profile
import com.adammcneilly.mclauncher.theme.McLauncherTheme
import com.google.accompanist.drawablepainter.rememberDrawablePainter

@Composable
fun AppGridItem(
    app: LauncherApp,
    profileType: Profile.Type,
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
                contentDescription = app.label,
                modifier = Modifier
                    .size(60.dp)
                    .clip(CircleShape),
            )

            val profileTypeIcon = profileType.icon

            if (profileTypeIcon != null) {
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
                        imageVector = profileTypeIcon,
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
            text = app.label,
            style = MaterialTheme.typography.titleSmall,
            overflow = TextOverflow.Ellipsis,
            maxLines = 1,
        )
    }
}

@Preview
@Composable
fun AppGridItemPreview(
    @PreviewParameter(ProfileTypePreviewParameterProvider::class) profileType: Profile.Type,
) {
    val icon = LocalContext.current.resources.getDrawable(R.drawable.ic_launcher_background, null)

    val app = LauncherApp(
        label = "Test App",
        icon = icon,
        user = UserHandle.getUserHandleForUid(0),
        componentName = ComponentName("", ""),
    )

    McLauncherTheme {
        AppGridItem(
            app = app,
            profileType = profileType,
        )
    }
}

private class ProfileTypePreviewParameterProvider : PreviewParameterProvider<Profile.Type> {
    override val values = Profile.Type.entries.asSequence()

    override fun getDisplayName(
        index: Int,
    ): String {
        return Profile.Type.entries[index].name
    }
}

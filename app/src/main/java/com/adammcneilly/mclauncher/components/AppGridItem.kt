package com.adammcneilly.mclauncher.components

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.adammcneilly.mclauncher.models.LauncherApp
import com.google.accompanist.drawablepainter.rememberDrawablePainter

@Composable
fun AppGridItem(
    app: LauncherApp,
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

//            if (app.profileTypeIcon != null) {
//                Box(
//                    modifier = Modifier
//                        .offset(x = 2.dp, y = 2.dp)
//                        .background(
//                            color = MaterialTheme.colorScheme.primaryContainer,
//                            shape = CircleShape,
//                        ).size(28.dp)
//                        .align(Alignment.BottomEnd),
//                ) {
//                    Icon(
//                        imageVector = app.profileTypeIcon,
//                        contentDescription = null,
//                        tint = MaterialTheme.colorScheme.onPrimaryContainer,
//                        modifier = Modifier
//                            .size(16.dp)
//                            .align(Alignment.Center),
//                    )
//                }
//            }
        }

        Text(
            text = app.label,
            style = MaterialTheme.typography.titleSmall,
            overflow = TextOverflow.Ellipsis,
            maxLines = 1,
        )
    }
}

// @Preview
// @Composable
// fun AppGridItemPreview(
//    @PreviewParameter(ProfileIconPreviewParameterProvider::class) profileTypeIcon: ImageVector?,
// ) {
//    val app = AppDisplayModel(
//        name = "Test App",
//        packageName = "test.app",
//        icon = LocalContext.current.resources.getDrawable(R.drawable.ic_launcher_background, null),
//        profileTypeIcon = profileTypeIcon,
//        profile = ProfileDisplayModel(
//            name = Profile.Type.Personal.name,
//            paused = false,
//        ),
//    )
//
//    McLauncherTheme {
//        AppGridItem(
//            app = app,
//        )
//    }
// }
//
// private class ProfileIconPreviewParameterProvider : PreviewParameterProvider<ImageVector?> {
//    override val values = sequenceOf(
//        null,
//        Icons.Default.Work,
//    )
//
//    override fun getDisplayName(
//        index: Int,
//    ): String {
//        return when (index) {
//            0 -> "No Icon"
//            1 -> "With Icon"
//            else -> "Invalid index"
//        }
//    }
// }

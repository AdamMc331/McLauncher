package com.adammcneilly.mclauncher.components

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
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
import com.adammcneilly.mclauncher.models.App
import com.google.accompanist.drawablepainter.rememberDrawablePainter

private const val BITMAP_SIZE_PX = 144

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
        Image(
            painter = rememberDrawablePainter(app.icon),
            contentDescription = app.name,
            modifier = Modifier
                .size(48.dp)
                .clip(CircleShape),
        )

        Text(
            text = app.name,
            style = MaterialTheme.typography.titleSmall,
            overflow = TextOverflow.Ellipsis,
            maxLines = 1,
        )
    }
}

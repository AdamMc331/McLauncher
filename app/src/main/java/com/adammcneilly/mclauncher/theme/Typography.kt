package com.adammcneilly.mclauncher.theme

import androidx.compose.material3.Typography
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import com.adammcneilly.mclauncher.R

private val goldmanFontFamily = FontFamily(
    Font(R.font.goldman_regular, FontWeight.Normal),
    Font(R.font.goldman_bold, FontWeight.Bold),
)

private val defaultTypography = Typography()

// Material3 does not offer a defaultTypography param, so...
val launcherTypography = Typography(
    displayLarge = defaultTypography.displayLarge.copy(fontFamily = goldmanFontFamily),
    displayMedium = defaultTypography.displayMedium.copy(fontFamily = goldmanFontFamily),
    displaySmall = defaultTypography.displaySmall.copy(fontFamily = goldmanFontFamily),
    headlineLarge = defaultTypography.headlineLarge.copy(fontFamily = goldmanFontFamily),
    headlineMedium = defaultTypography.headlineMedium.copy(fontFamily = goldmanFontFamily),
    headlineSmall = defaultTypography.headlineSmall.copy(fontFamily = goldmanFontFamily),
    titleLarge = defaultTypography.titleLarge.copy(fontFamily = goldmanFontFamily),
    titleMedium = defaultTypography.titleMedium.copy(fontFamily = goldmanFontFamily),
    titleSmall = defaultTypography.titleSmall.copy(fontFamily = goldmanFontFamily),
    bodyLarge = defaultTypography.bodyLarge.copy(fontFamily = goldmanFontFamily),
    bodyMedium = defaultTypography.bodyMedium.copy(fontFamily = goldmanFontFamily),
    bodySmall = defaultTypography.bodySmall.copy(fontFamily = goldmanFontFamily),
    labelLarge = defaultTypography.labelLarge.copy(fontFamily = goldmanFontFamily),
    labelMedium = defaultTypography.labelMedium.copy(fontFamily = goldmanFontFamily),
    labelSmall = defaultTypography.labelSmall.copy(fontFamily = goldmanFontFamily),
    displayLargeEmphasized = defaultTypography.displayLargeEmphasized.copy(fontFamily = goldmanFontFamily),
    displayMediumEmphasized = defaultTypography.displayMediumEmphasized.copy(fontFamily = goldmanFontFamily),
    displaySmallEmphasized = defaultTypography.displaySmallEmphasized.copy(fontFamily = goldmanFontFamily),
    headlineLargeEmphasized = defaultTypography.headlineLargeEmphasized.copy(fontFamily = goldmanFontFamily),
    headlineMediumEmphasized = defaultTypography.headlineMediumEmphasized.copy(fontFamily = goldmanFontFamily),
    headlineSmallEmphasized = defaultTypography.headlineSmallEmphasized.copy(fontFamily = goldmanFontFamily),
    titleLargeEmphasized = defaultTypography.titleLargeEmphasized.copy(fontFamily = goldmanFontFamily),
    titleMediumEmphasized = defaultTypography.titleMediumEmphasized.copy(fontFamily = goldmanFontFamily),
    titleSmallEmphasized = defaultTypography.titleSmallEmphasized.copy(fontFamily = goldmanFontFamily),
    bodyLargeEmphasized = defaultTypography.bodyLargeEmphasized.copy(fontFamily = goldmanFontFamily),
    bodyMediumEmphasized = defaultTypography.bodyMediumEmphasized.copy(fontFamily = goldmanFontFamily),
    bodySmallEmphasized = defaultTypography.bodySmallEmphasized.copy(fontFamily = goldmanFontFamily),
    labelLargeEmphasized = defaultTypography.labelLargeEmphasized.copy(fontFamily = goldmanFontFamily),
    labelMediumEmphasized = defaultTypography.labelMediumEmphasized.copy(fontFamily = goldmanFontFamily),
    labelSmallEmphasized = defaultTypography.labelSmallEmphasized.copy(fontFamily = goldmanFontFamily),
)

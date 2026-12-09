package com.example.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.unit.LayoutDirection
import com.example.model.AppLanguage

private val DanoDarkColorScheme = darkColorScheme(
    primary = DanishRed,
    onPrimary = DanoWhite,
    primaryContainer = DanishRedSoft,
    onPrimaryContainer = DanoWhite,
    secondary = DanoGold,
    onSecondary = DanoBg,
    secondaryContainer = DanoGoldSoft,
    onSecondaryContainer = DanoGold,
    tertiary = DanoGreen,
    onTertiary = DanoBg,
    tertiaryContainer = DanoGreenSoft,
    onTertiaryContainer = DanoGreen,
    background = DanoBg,
    onBackground = DanoWhite,
    surface = DanoSurface,
    onSurface = DanoWhite,
    surfaceVariant = DanoSurfaceElevated,
    onSurfaceVariant = DanoTextSecondary,
    outline = DanoBorder,
    outlineVariant = DanoBorderBright,
    error = DanoError,
    onError = DanoWhite,
    errorContainer = DanoErrorSoft,
    onErrorContainer = DanoError
)

@Composable
fun DanoTheme(
    language: AppLanguage = AppLanguage.FA,
    content: @Composable () -> Unit
) {
    val layoutDirection = if (language == AppLanguage.FA) LayoutDirection.Rtl else LayoutDirection.Ltr
    val fontFamily = if (language == AppLanguage.FA) VazirmatnFamily else NunitoFamily

    CompositionLocalProvider(LocalLayoutDirection provides layoutDirection) {
        MaterialTheme(
            colorScheme = DanoDarkColorScheme,
            typography = danoTypography(fontFamily),
            content = content
        )
    }
}

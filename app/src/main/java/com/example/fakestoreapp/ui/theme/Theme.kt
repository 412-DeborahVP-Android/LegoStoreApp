package com.example.fakestoreapp.ui.theme

import android.app.Activity
import android.os.Build
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

private val DarkColorScheme = darkColorScheme(
    primary = LegoRed,
    onPrimary = LegoWhite,
    primaryContainer = LegoRedDark,
    onPrimaryContainer = LegoWhite,
    secondary = LegoYellow,
    onSecondary = LegoDark,
    secondaryContainer = Color(0xFF5C4B00),
    onSecondaryContainer = LegoYellow,
    tertiary = LegoBlue,
    onTertiary = LegoWhite,
    tertiaryContainer = LegoBlueDark,
    onTertiaryContainer = LegoWhite,
    background = Color(0xFF121212),
    onBackground = LegoWhite,
    surface = Color(0xFF1E1E1E),
    onSurface = LegoWhite,
    surfaceVariant = Color(0xFF2C2C2C),
    onSurfaceVariant = Color(0xFFCACACA)
)

private val LightColorScheme = lightColorScheme(
    primary = LegoRed,
    onPrimary = LegoWhite,
    primaryContainer = Color(0xFFFFDAD5),
    onPrimaryContainer = LegoRedDark,
    secondary = LegoYellow,
    onSecondary = LegoDark,
    secondaryContainer = LegoYellowLight,
    onSecondaryContainer = Color(0xFF5C4B00),
    tertiary = LegoBlue,
    onTertiary = LegoWhite,
    tertiaryContainer = Color(0xFFD6E3FF),
    onTertiaryContainer = LegoBlueDark,
    background = LegoLightGray,
    onBackground = LegoDark,
    surface = LegoWhite,
    onSurface = LegoDark,
    surfaceVariant = Color(0xFFE8E8E8),
    onSurfaceVariant = Color(0xFF49454F)
)

@Composable
fun FakeStoreAppTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
) {
    val colorScheme = if (darkTheme) DarkColorScheme else LightColorScheme

    MaterialTheme(
        colorScheme = colorScheme,
        typography = Typography,
        content = content
    )
}

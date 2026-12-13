package com.example.ui.theme

import android.os.Build
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Shapes
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.dynamicDarkColorScheme
import androidx.compose.material3.dynamicLightColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp

private val LightColorScheme =
  lightColorScheme(
    primary = BosphorusTeal,
    onPrimary = Color.White,
    primaryContainer = BosphorusTealContainer,
    onPrimaryContainer = OnBosphorusTealContainer,
    secondary = TerracottaAmber,
    onSecondary = Color.White,
    secondaryContainer = TerracottaAmberContainer,
    onSecondaryContainer = OnTerracottaAmberContainer,
    tertiary = AnatolianSage,
    onTertiary = Color.White,
    tertiaryContainer = AnatolianSageContainer,
    onTertiaryContainer = OnAnatolianSageContainer,
    background = TravertineBackground,
    onBackground = CharcoalInk,
    surface = TravertineSurface,
    onSurface = CharcoalInk,
    surfaceVariant = TravertineSurfaceVariant,
    onSurfaceVariant = SlateMuted,
    outline = TravertineOutline,
  )

private val DarkColorScheme =
  darkColorScheme(
    primary = DarkBosphorusTeal,
    onPrimary = Color(0xFF003544),
    primaryContainer = DarkBosphorusContainer,
    onPrimaryContainer = Color(0xFFBBE9F9),
    secondary = DarkTerracottaAmber,
    onSecondary = Color(0xFF471E03),
    secondaryContainer = DarkTerracottaContainer,
    onSecondaryContainer = Color(0xFFFFDBC7),
    tertiary = DarkAnatolianSage,
    onTertiary = Color(0xFF083825),
    tertiaryContainer = DarkAnatolianContainer,
    onTertiaryContainer = Color(0xFFB7F3D7),
    background = DarkBackground,
    onBackground = DarkInk,
    surface = DarkSurface,
    onSurface = DarkInk,
    surfaceVariant = DarkSurfaceVariant,
    onSurfaceVariant = DarkMuted,
    outline = DarkOutline,
  )

val YolRehberShapes =
  Shapes(
    extraSmall = RoundedCornerShape(8.dp),
    small = RoundedCornerShape(12.dp),
    medium = RoundedCornerShape(16.dp),
    large = RoundedCornerShape(22.dp),
    extraLarge = RoundedCornerShape(28.dp),
  )

@Composable
fun YolRehberTheme(
  darkTheme: Boolean = isSystemInDarkTheme(),
  dynamicColor: Boolean = false,
  content: @Composable () -> Unit,
) {
  val colorScheme =
    when {
      dynamicColor && Build.VERSION.SDK_INT >= Build.VERSION_CODES.S -> {
        val context = LocalContext.current
        if (darkTheme) dynamicDarkColorScheme(context) else dynamicLightColorScheme(context)
      }
      darkTheme -> DarkColorScheme
      else -> LightColorScheme
    }

  MaterialTheme(
    colorScheme = colorScheme,
    typography = AppTypography,
    shapes = YolRehberShapes,
    content = content,
  )
}

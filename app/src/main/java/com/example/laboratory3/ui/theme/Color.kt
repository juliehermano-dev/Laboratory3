package com.example.laboratory3.ui.theme

import androidx.compose.ui.graphics.Color
import androidx.compose.material3.lightColorScheme
import androidx.compose.material3.darkColorScheme

val primaryLight = Color(0xFF3A5BA9)
val onPrimaryLight = Color(0xFFFFFFFF)
val primaryContainerLight = Color(0xFFDAE2FF)
val onPrimaryContainerLight = Color(0xFF001849)

val secondaryLight = Color(0xFF585E71)
val onSecondaryLight = Color(0xFFFFFFFF)
val tertiaryLight = Color(0xFF735572)
val onTertiaryLight = Color(0xFFFFFFFF)

val backgroundLight = Color(0xFFFAF8FF)
val surfaceLight = Color(0xFFFAF8FF)
val onSurfaceLight = Color(0xFF191B22)

val primaryDark = Color(0xFFB1C5FF)
val onPrimaryDark = Color(0xFF002D6C)
val primaryContainerDark = Color(0xFF20448F)
val onPrimaryContainerDark = Color(0xFFDAE2FF)

val secondaryDark = Color(0xFFC0C6DD)
val onSecondaryDark = Color(0xFF2A3042)
val tertiaryDark = Color(0xFFE0B9DC)
val onTertiaryDark = Color(0xFF422743)

val backgroundDark = Color(0xFF111318)
val surfaceDark = Color(0xFF111318)
val onSurfaceDark = Color(0xFFE2E2E9)

val LightColors = lightColorScheme(
    primary = primaryLight,
    onPrimary = onPrimaryLight,
    primaryContainer = primaryContainerLight,
    onPrimaryContainer = onPrimaryContainerLight,
    secondary = secondaryLight,
    onSecondary = onSecondaryLight,
    tertiary = tertiaryLight,
    onTertiary = onTertiaryLight,
    background = backgroundLight,
    surface = surfaceLight,
    onSurface = onSurfaceLight
)

val DarkColors = darkColorScheme(
    primary = primaryDark,
    onPrimary = onPrimaryDark,
    primaryContainer = primaryContainerDark,
    onPrimaryContainer = onPrimaryContainerDark,
    secondary = secondaryDark,
    onSecondary = onSecondaryDark,
    tertiary = tertiaryDark,
    onTertiary = onTertiaryDark,
    background = backgroundDark,
    surface = surfaceDark,
    onSurface = onSurfaceDark
)
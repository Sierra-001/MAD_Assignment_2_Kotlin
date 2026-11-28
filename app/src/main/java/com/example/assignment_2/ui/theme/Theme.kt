package com.example.assignment_2.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.material3.Typography
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp

val DeepVoid = Color(0xFF0A0A0A)
val CharcoalSurface = Color(0xFF1A1A1A)
val NeonMagenta = Color(0xFFFF00FF)
val NeonCyan = Color(0xFF00FFFF)
val ElectricPurple = Color(0xFF9D00FF)
val SoftText = Color(0xFFE0E0E0)

private val NeonColorScheme = darkColorScheme(
    primary = NeonMagenta,
    onPrimary = DeepVoid,
    secondary = NeonCyan,
    onSecondary = DeepVoid,
    tertiary = ElectricPurple,
    background = DeepVoid,
    onBackground = SoftText,
    surface = CharcoalSurface,
    onSurface = SoftText
)

private val AppTypography = Typography(
    headlineMedium = TextStyle(
        fontWeight = FontWeight.Bold,
        fontSize = 26.sp,
        letterSpacing = 1.sp
    ),
    titleLarge = TextStyle(
        fontWeight = FontWeight.SemiBold,
        fontSize = 20.sp
    ),
    bodyLarge = TextStyle(
        fontWeight = FontWeight.Normal,
        fontSize = 16.sp,
        lineHeight = 24.sp
    ),
    labelMedium = TextStyle(
        fontWeight = FontWeight.Medium,
        fontSize = 12.sp,
        letterSpacing = 1.5.sp
    )
)

@Composable
fun Assignment_2Theme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
) {
    MaterialTheme(
        colorScheme = NeonColorScheme,
        typography = AppTypography,
        content = content
    )
}
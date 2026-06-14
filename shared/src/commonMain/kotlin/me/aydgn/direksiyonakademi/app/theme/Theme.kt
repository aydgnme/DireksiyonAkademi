package me.aydgn.direksiyonakademi.app.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.ColorScheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Shapes
import androidx.compose.material3.Typography
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

// Indigo & Cream Palette
object AppColors {
    val Indigo600 = Color(0xFF4F46E5)
    val Indigo500 = Color(0xFF6366F1)
    val Indigo400 = Color(0xFF818CF8)
    val Indigo300 = Color(0xFFA5B4FC)
    val Indigo100 = Color(0xFFE0E7FF)
    val Indigo50 = Color(0xFFEEF2FF)

    val Orange500 = Color(0xFFF97316)
    val Orange400 = Color(0xFFFB923C)
    val Orange100 = Color(0xFFFFEDD5)

    val Green600 = Color(0xFF16A34A)
    val Green400 = Color(0xFF4ADE80)
    val Green100 = Color(0xFFDCFCE7)

    val Red600 = Color(0xFFDC2626)
    val Red400 = Color(0xFFF87171)
    val Red100 = Color(0xFFFEE2E2)

    val Cream = Color(0xFFFFFBF5)
    val WarmSurface = Color(0xFFFEF7ED)
    val WarmBorder = Color(0xFFE8E0D8)
    val WarmBlack = Color(0xFF1E1B18)
    val WarmGray = Color(0xFF6B5E54)

    // Category accent colors
    val TrafficBlue = Color(0xFF2563EB)
    val TrafficBlueContainer = Color(0xFFDBEAFE)
    val FirstAidRed = Color(0xFFE11D48)
    val FirstAidRedContainer = Color(0xFFFFE4E6)
    val VehicleOrange = Color(0xFFEA580C)
    val VehicleOrangeContainer = Color(0xFFFFF7ED)
    val EtiquetteGreen = Color(0xFF059669)
    val EtiquetteGreenContainer = Color(0xFFD1FAE5)

    val DarkBg = Color(0xFF121212)
    val DarkSurface = Color(0xFF1E1E1E)
    val DarkSurfaceElevated = Color(0xFF2C2C2C)
    val DarkBorder = Color(0xFF3D3D3D)
    val DarkText = Color(0xFFFAF9F6)
    val DarkSubtext = Color(0xFFA8A29E)
}

private val LightColors: ColorScheme = lightColorScheme(
    primary = AppColors.Indigo600,
    onPrimary = Color.White,
    primaryContainer = AppColors.Indigo100,
    onPrimaryContainer = AppColors.Indigo600,
    secondary = AppColors.Indigo500,
    onSecondary = Color.White,
    secondaryContainer = AppColors.Indigo50,
    onSecondaryContainer = AppColors.Indigo600,
    tertiary = AppColors.Orange500,
    onTertiary = Color.White,
    tertiaryContainer = AppColors.Orange100,
    onTertiaryContainer = AppColors.Orange500,
    background = AppColors.Cream,
    onBackground = AppColors.WarmBlack,
    surface = AppColors.WarmSurface,
    onSurface = AppColors.WarmBlack,
    surfaceVariant = AppColors.WarmSurface,
    onSurfaceVariant = AppColors.WarmGray,
    outline = AppColors.WarmBorder,
    outlineVariant = AppColors.WarmBorder,
    error = AppColors.Red600,
    onError = Color.White,
    errorContainer = AppColors.Red100,
    onErrorContainer = AppColors.Red600,
)

private val DarkColors: ColorScheme = darkColorScheme(
    primary = AppColors.Indigo400,
    onPrimary = AppColors.DarkBg,
    primaryContainer = Color(0xFF312E81),
    onPrimaryContainer = AppColors.Indigo300,
    secondary = AppColors.Indigo300,
    onSecondary = AppColors.DarkBg,
    secondaryContainer = Color(0xFF3730A3),
    onSecondaryContainer = AppColors.Indigo300,
    tertiary = AppColors.Orange400,
    onTertiary = AppColors.DarkBg,
    tertiaryContainer = Color(0xFF7C2D12),
    onTertiaryContainer = AppColors.Orange400,
    background = AppColors.DarkBg,
    onBackground = AppColors.DarkText,
    surface = AppColors.DarkSurface,
    onSurface = AppColors.DarkText,
    surfaceVariant = AppColors.DarkSurfaceElevated,
    onSurfaceVariant = AppColors.DarkSubtext,
    outline = AppColors.DarkBorder,
    outlineVariant = AppColors.DarkBorder,
    error = AppColors.Red400,
    onError = AppColors.DarkBg,
    errorContainer = Color(0xFF7F1D1D),
    onErrorContainer = AppColors.Red400,
)

data class ExtendedColors(
    val success: Color,
    val onSuccess: Color,
    val successContainer: Color,
    val premium: Color,
    val premiumContainer: Color,
    val cardBorder: Color,
)

val LocalExtendedColors = staticCompositionLocalOf {
    ExtendedColors(
        success = AppColors.Green600,
        onSuccess = Color.White,
        successContainer = AppColors.Green100,
        premium = AppColors.Orange500,
        premiumContainer = AppColors.Orange100,
        cardBorder = AppColors.WarmBorder,
    )
}

private val LightExtendedColors = ExtendedColors(
    success = AppColors.Green600,
    onSuccess = Color.White,
    successContainer = AppColors.Green100,
    premium = AppColors.Orange500,
    premiumContainer = AppColors.Orange100,
    cardBorder = AppColors.WarmBorder,
)

private val DarkExtendedColors = ExtendedColors(
    success = AppColors.Green400,
    onSuccess = AppColors.DarkBg,
    successContainer = Color(0xFF14532D),
    premium = AppColors.Orange400,
    premiumContainer = Color(0xFF7C2D12),
    cardBorder = AppColors.DarkBorder,
)

private val AppTypography = Typography(
    headlineLarge = TextStyle(
        fontFamily = FontFamily.SansSerif,
        fontWeight = FontWeight.Bold,
        fontSize = 28.sp,
        lineHeight = 36.sp,
        letterSpacing = (-0.5).sp
    ),
    headlineMedium = TextStyle(
        fontFamily = FontFamily.SansSerif,
        fontWeight = FontWeight.SemiBold,
        fontSize = 24.sp,
        lineHeight = 32.sp,
        letterSpacing = (-0.25).sp
    ),
    headlineSmall = TextStyle(
        fontFamily = FontFamily.SansSerif,
        fontWeight = FontWeight.SemiBold,
        fontSize = 20.sp,
        lineHeight = 28.sp,
    ),
    titleLarge = TextStyle(
        fontFamily = FontFamily.SansSerif,
        fontWeight = FontWeight.SemiBold,
        fontSize = 18.sp,
        lineHeight = 24.sp,
    ),
    titleMedium = TextStyle(
        fontFamily = FontFamily.SansSerif,
        fontWeight = FontWeight.Medium,
        fontSize = 16.sp,
        lineHeight = 22.sp,
        letterSpacing = 0.15.sp
    ),
    titleSmall = TextStyle(
        fontFamily = FontFamily.SansSerif,
        fontWeight = FontWeight.Medium,
        fontSize = 14.sp,
        lineHeight = 20.sp,
        letterSpacing = 0.1.sp
    ),
    bodyLarge = TextStyle(
        fontFamily = FontFamily.SansSerif,
        fontWeight = FontWeight.Normal,
        fontSize = 16.sp,
        lineHeight = 24.sp,
        letterSpacing = 0.5.sp
    ),
    bodyMedium = TextStyle(
        fontFamily = FontFamily.SansSerif,
        fontWeight = FontWeight.Normal,
        fontSize = 14.sp,
        lineHeight = 20.sp,
        letterSpacing = 0.25.sp
    ),
    bodySmall = TextStyle(
        fontFamily = FontFamily.SansSerif,
        fontWeight = FontWeight.Normal,
        fontSize = 12.sp,
        lineHeight = 16.sp,
        letterSpacing = 0.4.sp
    ),
    labelLarge = TextStyle(
        fontFamily = FontFamily.SansSerif,
        fontWeight = FontWeight.SemiBold,
        fontSize = 14.sp,
        lineHeight = 20.sp,
        letterSpacing = 0.1.sp
    ),
    labelMedium = TextStyle(
        fontFamily = FontFamily.SansSerif,
        fontWeight = FontWeight.Medium,
        fontSize = 12.sp,
        lineHeight = 16.sp,
        letterSpacing = 0.5.sp
    ),
    labelSmall = TextStyle(
        fontFamily = FontFamily.SansSerif,
        fontWeight = FontWeight.Medium,
        fontSize = 11.sp,
        lineHeight = 16.sp,
        letterSpacing = 0.5.sp
    ),
)

private val AppShapes = Shapes(
    extraSmall = RoundedCornerShape(4.dp),
    small = RoundedCornerShape(8.dp),
    medium = RoundedCornerShape(12.dp),
    large = RoundedCornerShape(16.dp),
    extraLarge = RoundedCornerShape(24.dp),
)

@Composable
fun DireksiyonAkademiTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
) {
    val colorScheme = if (darkTheme) DarkColors else LightColors
    val extendedColors = if (darkTheme) DarkExtendedColors else LightExtendedColors

    CompositionLocalProvider(LocalExtendedColors provides extendedColors) {
        MaterialTheme(
            colorScheme = colorScheme,
            typography = AppTypography,
            shapes = AppShapes,
            content = content
        )
    }
}

package com.example.mynotebook

import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.selection.LocalTextSelectionColors
import androidx.compose.foundation.text.selection.TextSelectionColors
import androidx.compose.material.ripple.LocalRippleTheme
import androidx.compose.material.ripple.RippleAlpha
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Shapes
import androidx.compose.material3.Typography
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextMotion
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

val textColor = Color(0xFF5A4947)
val textBoldColor = Color(0xFFC00400)

val negotiationHistoryClientColor = Color(0xFF90CAF9)
val negotiationHistoryMerchantColor = Color(0xFFFFFFFF)
val negotiationHistoryAcceptedColor = Color(0xFFA5D6A7)
val negotiationHistoryRejectedColor = Color(0xFFEF9A9A)

val darkNegotiationHistoryClientColor = Color(0xFF0288D1)
val darkNegotiationHistoryMerchantColor = Color(0xFFFFA000)
val darkNegotiationHistoryAcceptedColor = Color(0xFF388E3C)
val darkNegotiationHistoryRejectedColor = Color(0xFFD32F2F)

val fulfilledGreen = Color(0xFF388E3C)

val bundleGreen = Color(0xFFE8F5E9)
val bundleRed = Color(0xFFFFEBEE)

@Composable
fun AppTheme(
    content: @Composable () -> Unit
) {
    val colorScheme = lightColorScheme(
        background = Color(0xFFFFFFFF),

        primary = Color(0xFF14F214),
        secondary = Color(0xFFF3E5E3),
        onPrimary = Color(0xFF534341),
        primaryContainer = Color(0xFFF8EBE9),
        onPrimaryContainer = Color(0xFF534341),


        onSecondary = Color(0xFF000000),
        secondaryContainer = Color(0xFFF3E5E3),
        onSecondaryContainer = Color(0xFF000000),

        tertiary = Color(0xFFC00400),
        onTertiary = Color(0xFFFFFFFF),

        surface = Color(0xFFFFFFFF),
        surfaceVariant = Color(0xFFF5D6D0)
    )

    val commonTextStyle = TextStyle(
        color = textColor,
        fontFamily = FontFamily.SansSerif,
        textMotion = TextMotion.Static,
    )
    val typography = Typography(
        headlineLarge = commonTextStyle.copy(
            fontSize = 20.sp,
            fontWeight = FontWeight.Medium
        ),
        titleLarge = commonTextStyle.copy(
            fontSize = 18.sp,
            lineHeight = 19.sp,
            fontWeight = FontWeight.Normal,
        ),
        titleMedium = commonTextStyle.copy(
            fontSize = 13.sp,
            lineHeight = 14.sp,
            fontWeight = FontWeight.Medium,
        ),
        titleSmall = commonTextStyle.copy(
            fontSize = 12.sp,
            lineHeight = 13.sp,
            fontWeight = FontWeight.Medium,
        ),
        bodyLarge = commonTextStyle.copy(
            fontSize = 16.sp,
            lineHeight = 17.sp,
            fontWeight = FontWeight.Normal,
        ),
        bodyMedium = commonTextStyle.copy(
            fontSize = 14.sp,
            lineHeight = 15.sp,
            fontWeight = FontWeight.Normal,
        ),
        bodySmall = commonTextStyle.copy(
            fontSize = 13.sp,
            lineHeight = 14.sp,
            fontWeight = FontWeight.Normal,
        ),
        labelLarge = commonTextStyle.copy(
            fontSize = 14.sp,
            lineHeight = 15.sp,
            fontWeight = FontWeight.Medium,
            color = textBoldColor,
        ),
        labelMedium = commonTextStyle.copy(
            fontSize = 12.sp,
            lineHeight = 13.sp,
            fontWeight = FontWeight.SemiBold,
        ),
        labelSmall = commonTextStyle.copy(
            fontSize = 12.sp,
            lineHeight = 13.sp,
            fontWeight = FontWeight.Normal,
        )
    )

    val shapes = Shapes(
        small = RoundedCornerShape(7.dp),
        medium = RoundedCornerShape(14.dp),
        large = RoundedCornerShape(21.dp)
    )

    MaterialTheme(
        colorScheme = colorScheme,
        typography = typography,
        shapes = shapes
    ) {
        val customTextSelectionColors = TextSelectionColors(
            handleColor = MaterialTheme.colorScheme.tertiary,
            backgroundColor = MaterialTheme.colorScheme.tertiary.copy(alpha = 0.3f)
        )
        CompositionLocalProvider(
            LocalTextSelectionColors provides customTextSelectionColors,
            content = content
        )
    }
}
//object DefaultAppRippleTheme : RippleTheme {
//    @Composable
//    override fun defaultColor(): Color {
//        return Color(0xFFF74C31)
//    }
//
//    @Composable
//    override fun rippleAlpha(): RippleAlpha {
//        return RippleTheme.defaultRippleAlpha(Color.Black, true)
//    }
//}
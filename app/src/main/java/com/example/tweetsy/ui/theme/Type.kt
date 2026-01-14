package com.example.tweetsy.ui.theme

import androidx.compose.material3.Typography
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Shadow
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.googlefonts.Font
import androidx.compose.ui.text.googlefonts.GoogleFont
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.tweetsy.R

val provider = GoogleFont.Provider(
    providerAuthority = "com.google.android.gms.fonts",
    providerPackage = "com.google.android.gms",
    certificates = R.array.com_google_android_gms_fonts_certs
)

// Set of Material typography styles to start with
private val poppins = GoogleFont("Poppins")
private val dmSerifDisplayFontFamily = FontFamily(
    Font(
        googleFont = GoogleFont("DM Serif Display"),
        fontProvider = provider
    )
)
private val dancingScriptFontFamily = FontFamily(
    Font(
        googleFont = GoogleFont("Dancing Script"),
        fontProvider = provider
    )
)
private val poppinsFontFamily =FontFamily(
    Font(
        googleFont = poppins,
        fontProvider = provider,
    )
)
private val timesNewRomanFontFamily = FontFamily(
    Font(
        googleFont = GoogleFont("Times New Roman"),
        fontProvider = provider
    )
)
val poppinsTextStyle = TextStyle(
    fontFamily = poppinsFontFamily,
    fontWeight = FontWeight.Bold,
    fontSize = 24.sp
)
val dancingScriptTextStyle = TextStyle(
    fontFamily = dancingScriptFontFamily,
    fontWeight = FontWeight.SemiBold,
    fontSize = 24.sp
)


val categoryTextStyle = TextStyle(
    fontFamily = timesNewRomanFontFamily,
    fontWeight = FontWeight.W500,
    fontSize = 16.sp,
    letterSpacing = 0.5.sp,
    shadow = Shadow(
        color  = Color.Black,
        blurRadius = 2f,
        offset = Offset(2f, 2f)
    )
)
val dmSerifDisplayTextStyle = TextStyle(
    fontFamily = dmSerifDisplayFontFamily,
    fontWeight = FontWeight.Bold,
    fontSize = 24.sp
)
val Typography = Typography(
    bodyLarge = TextStyle(
        fontFamily = FontFamily.Default,
        fontWeight = FontWeight.Normal,
        fontSize = 16.sp,
        lineHeight = 24.sp,
        letterSpacing = 0.5.sp
    )
    /* Other default text styles to override
    titleLarge = TextStyle(
        fontFamily = FontFamily.Default,
        fontWeight = FontWeight.Normal,
        fontSize = 22.sp,
        lineHeight = 28.sp,
        letterSpacing = 0.sp
    ),
    labelSmall = TextStyle(
        fontFamily = FontFamily.Default,
        fontWeight = FontWeight.Medium,
        fontSize = 11.sp,
        lineHeight = 16.sp,
        letterSpacing = 0.5.sp
    )
    */
)
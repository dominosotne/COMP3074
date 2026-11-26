package com.example.webservicecontacts.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

@Composable
fun WebServiceContactsTheme(content: @Composable () -> Unit) {
    val colors = if (isSystemInDarkTheme()) darkColorScheme(
        primary = Color(0xFF83D5BD), secondary = Color(0xFFA8CDBF)
    ) else lightColorScheme(
        primary = Color(0xFF006B54), secondary = Color(0xFF4D635A),
        background = Color(0xFFF7FAF7), surface = Color(0xFFF7FAF7)
    )
    MaterialTheme(colorScheme = colors, content = content)
}

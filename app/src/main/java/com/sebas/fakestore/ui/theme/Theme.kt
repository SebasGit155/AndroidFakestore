package com.sebas.fakestore.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable

private val NocturneColorScheme = darkColorScheme(
    primary = NocturneColors.Champagne,
    onPrimary = NocturneColors.Midnight,
    secondary = NocturneColors.ChampagneDeep,
    onSecondary = NocturneColors.Midnight,
    background = NocturneColors.Midnight,
    onBackground = NocturneColors.Ivory,
    surface = NocturneColors.Midnight,
    onSurface = NocturneColors.Ivory,
    surfaceContainerLow = NocturneColors.Graphite,
    surfaceContainerHigh = NocturneColors.GraphiteHigh,
    surfaceContainerLowest = NocturneColors.GraphiteHigh,
    onSurfaceVariant = NocturneColors.Slate,
    outlineVariant = NocturneColors.HairLine,
    error = NocturneColors.Coral,
    onError = NocturneColors.Midnight
)

@Composable
fun NocturneTheme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = NocturneColorScheme,
        typography = MaterialTheme.typography,
        content = content
    )
}
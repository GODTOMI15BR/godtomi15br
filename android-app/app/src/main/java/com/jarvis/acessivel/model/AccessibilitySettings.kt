package com.jarvis.acessivel.model

data class AccessibilitySettings(
    val highContrast: Boolean = false,
    val simpleMode: Boolean = false,
    val captionsEnabled: Boolean = true,
    val hapticFeedback: Boolean = true,
    val speechRate: Float = 1.0f,
    val fontScalePreset: FontScalePreset = FontScalePreset.NORMAL
)

enum class FontScalePreset {
    NORMAL,
    LARGE,
    EXTRA_LARGE
}

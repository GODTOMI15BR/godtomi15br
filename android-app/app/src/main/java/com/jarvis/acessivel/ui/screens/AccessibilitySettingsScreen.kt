package com.jarvis.acessivel.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.jarvis.acessivel.model.AccessibilitySettings

@Composable
fun AccessibilitySettingsScreen(
    settings: AccessibilitySettings,
    onHighContrastChanged: (Boolean) -> Unit,
    onSimpleModeChanged: (Boolean) -> Unit,
    onCaptionsChanged: (Boolean) -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Text("Acessibilidade", style = MaterialTheme.typography.headlineSmall)

        SettingToggleRow("Alto contraste", settings.highContrast, onHighContrastChanged)
        SettingToggleRow("Modo simples", settings.simpleMode, onSimpleModeChanged)
        SettingToggleRow("Legendas automáticas", settings.captionsEnabled, onCaptionsChanged)
    }
}

@Composable
private fun SettingToggleRow(
    label: String,
    checked: Boolean,
    onCheckedChange: (Boolean) -> Unit
) {
    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
        Text(text = label)
        Switch(checked = checked, onCheckedChange = onCheckedChange)
    }
}

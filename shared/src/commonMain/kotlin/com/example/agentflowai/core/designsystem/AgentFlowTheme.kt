package com.example.agentflowai.core.designsystem

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable

private val AgentDarkColors = darkColorScheme(
    primary = AgentPrimary,
    background = AgentBackground,
    surface = AgentSurface,
    onBackground = AgentTextPrimary,
    onSurface = AgentTextPrimary
)


@Composable
fun AgentFlowTheme(
    content : @Composable () -> Unit
){
    MaterialTheme(
        colorScheme = AgentDarkColors,
        content = content
    )
}

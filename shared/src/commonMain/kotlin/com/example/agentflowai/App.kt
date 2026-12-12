package com.example.agentflowai


import androidx.compose.runtime.*
import androidx.compose.ui.tooling.preview.Preview
import com.example.agentflowai.core.designsystem.AgentFlowTheme
import com.example.agentflowai.feature.home.presentation.HomeRoute
import com.example.agentflowai.feature.home.presentation.HomeScreen
import com.example.agentflowai.feature.home.presentation.HomeUiState

@Composable
@Preview
fun App() {
    AgentFlowTheme {
        HomeRoute()
    }

}





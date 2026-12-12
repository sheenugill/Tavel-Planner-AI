package com.example.agentflowai.feature.home.presentation.model

import com.example.agentflowai.orchestrator.domain.model.AgentStatus
import com.example.agentflowai.orchestrator.domain.model.AgentType

data class AgentUiState(
    val type : AgentType,
    val status : AgentStatus = AgentStatus.IDLE,
    val message : String = "",
    val output : String? = null
    )
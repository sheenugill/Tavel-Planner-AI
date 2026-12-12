package com.example.agentflowai.orchestrator.domain.model

data class AgentResult(
    var agentType: AgentType,
    val output: String
)
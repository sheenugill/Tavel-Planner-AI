package com.example.agentflowai.orchestrator.domain.agent

import com.example.agentflowai.orchestrator.domain.model.AgentResult
import com.example.agentflowai.orchestrator.domain.model.AgentTask
import com.example.agentflowai.orchestrator.domain.model.AgentType

interface Agent {
    val type : AgentType

    suspend fun execute(
        task : AgentTask,
        previousResults : List<AgentResult>
    ) : AgentResult
}
package com.example.agentflowai.orchestrator.domain.repository

import com.example.agentflowai.orchestrator.domain.model.AgentExecutionEvent
import com.example.agentflowai.orchestrator.domain.model.AgentTask
import kotlinx.coroutines.flow.Flow

interface OrchestratorRepository {

    fun executeTask(
        task : AgentTask
    ) : Flow<AgentExecutionEvent>
}
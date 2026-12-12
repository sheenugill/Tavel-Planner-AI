package com.example.agentflowai.orchestrator.domain.model


sealed interface AgentExecutionEvent {

    data class TaskStarted(
        val taskId: String
    ) : AgentExecutionEvent

    data class AgentStarted(
        val agentType: AgentType
    ) : AgentExecutionEvent

    data class AgentProgress(
        val agentType: AgentType,
        val message: String
    ) : AgentExecutionEvent

    data class AgentCompleted(
        val result: AgentResult
    ) : AgentExecutionEvent

    data class AgentFailed(
        val agentType: AgentType,
        val message: String
    ) : AgentExecutionEvent

    data class TaskCompleted(
        val results: List<AgentResult>
    ) : AgentExecutionEvent

    data class TaskFailed(
        val message: String
    ) : AgentExecutionEvent
}

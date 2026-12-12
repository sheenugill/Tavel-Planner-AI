package com.example.agentflowai.orchestrator.domain.model

enum class AgentStatus {
    IDLE,
    RUNNING,
    COMPLETED,
    FAILED,
    CANCELLED
}
package com.example.agentflowai.feature.home.presentation

import com.example.agentflowai.feature.home.presentation.model.AgentUiState
import com.example.agentflowai.feature.home.presentation.model.TaskExecutionStatus
import com.example.agentflowai.orchestrator.domain.model.AgentStatus
import com.example.agentflowai.orchestrator.domain.model.AgentType

data class HomeUiState(
    val task : String  = "",
    val submittedTask : String? = null,
    val executionStatus: TaskExecutionStatus = TaskExecutionStatus.IDLE,
    val agents : List<AgentUiState> = AgentType.entries.map{ type ->
        AgentUiState(type = type)
    },
    val errorMessage: String? = null
){

    val isRunning : Boolean
        get() = executionStatus == TaskExecutionStatus.RUNNING

    val canStartTask : Boolean
        get() = task.isNotBlank() && !isRunning

    val completedAgents : Int
        get() = agents.count { it ->
            it.status == AgentStatus.COMPLETED
        }

    val progress: Float
        get() = if (agents.isEmpty()) {
            0f
        } else {
            completedAgents.toFloat() / agents.size
        }

}

package com.example.agentflowai.orchestrator.domain.usecases

import com.example.agentflowai.orchestrator.domain.model.AgentExecutionEvent
import com.example.agentflowai.orchestrator.domain.model.AgentTask
import com.example.agentflowai.orchestrator.domain.repository.OrchestratorRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.emitAll
import kotlinx.coroutines.flow.flow

class ExecuteTaskUseCase (
   private val  repository: OrchestratorRepository
){

   operator fun invoke(
        task : AgentTask
    ) : Flow<AgentExecutionEvent> = flow{

        val description  =  task.description.trim()

        if(description.isBlank()){
            emit(
                AgentExecutionEvent.TaskFailed(
                    message = "Task description cannot be empty"
                )
            )
            return@flow
        }

        emitAll(
            repository.executeTask(task.copy(description = description))
        )

    }

}
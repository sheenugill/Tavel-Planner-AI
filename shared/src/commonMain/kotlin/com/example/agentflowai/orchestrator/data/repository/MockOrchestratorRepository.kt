package com.example.agentflowai.orchestrator.data.repository

import com.example.agentflowai.orchestrator.domain.agent.Agent
import com.example.agentflowai.orchestrator.domain.model.AgentExecutionEvent
import com.example.agentflowai.orchestrator.domain.model.AgentResult
import com.example.agentflowai.orchestrator.domain.model.AgentTask
import com.example.agentflowai.orchestrator.domain.repository.OrchestratorRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow


class MockOrchestratorRepository(
    private val agents: List<Agent>
) : OrchestratorRepository{

    override fun executeTask(task: AgentTask): Flow<AgentExecutionEvent>  = flow{

        emit(
            AgentExecutionEvent.TaskStarted(task.id)
        )

        val results = mutableListOf<AgentResult>()

        for (agent in agents){

            emit(
                AgentExecutionEvent.AgentStarted(agent.type)
            )

            emit(
                AgentExecutionEvent.AgentProgress(
                    agentType = agent.type,
                    message = "Processing task..."
                )
            )

            val result  = try{

                agent.execute(
                    task = task,
                    previousResults = results.toList()
                )

            } catch (exception : Exception){

                val message = exception.message
                    ?: "Agent execution failed"

                emit(AgentExecutionEvent.AgentFailed(
                    agentType = agent.type,
                    message = message
                ))

                emit(
                    AgentExecutionEvent.TaskFailed(
                        message = message
                    )
                )
                return@flow

            }

            results.add(result)

            emit(
                AgentExecutionEvent.AgentCompleted(
                    result = result
                )
            )
        }

        emit(
            AgentExecutionEvent.TaskCompleted(
                results = results.toList()
            )
        )



    }

}
package com.example.agentflowai.orchestrator.data.agent

import com.example.agentflowai.orchestrator.domain.agent.Agent
import com.example.agentflowai.orchestrator.domain.model.AgentResult
import com.example.agentflowai.orchestrator.domain.model.AgentTask
import com.example.agentflowai.orchestrator.domain.model.AgentType
import kotlinx.coroutines.delay

class MockActionAgent : Agent{

    override val type: AgentType = AgentType.ACTION

    override suspend fun execute(
        task: AgentTask,
        previousResults: List<AgentResult>
    ): AgentResult {
        delay(1500)

        val research = previousResults
            .firstOrNull {
                it.agentType == AgentType.RESEARCH
            }
            ?.output
            ?: "No research available"

        val output = """
            Requested task:
            ${task.description}

            Based on research:
            $research

            Simulated deliverable:
            The requested output has been prepared.
        """.trimIndent()

        return AgentResult(
            agentType = type,
            output = output
        )
    }

}
package com.example.agentflowai.orchestrator.data.agent

import com.example.agentflowai.orchestrator.domain.agent.Agent
import com.example.agentflowai.orchestrator.domain.model.AgentResult
import com.example.agentflowai.orchestrator.domain.model.AgentTask
import com.example.agentflowai.orchestrator.domain.model.AgentType
import kotlinx.coroutines.delay

class MockReviewAgent : Agent{

    override val type: AgentType = AgentType.REVIEW

    override suspend fun execute(
        task: AgentTask,
        previousResults: List<AgentResult>
    ): AgentResult {

        delay(1000)

        val actionResult = previousResults
            .firstOrNull {
                it.agentType == AgentType.ACTION
            }
            ?.output
            ?: "No output available"

        val review = """
            Final output:
            $actionResult

            Simulated review:
            - Task requirements checked.
            - Output structure reviewed.
            - Mock execution completed.
        """.trimIndent()

        return AgentResult(
            agentType = type,
            output = review
        )

    }

}
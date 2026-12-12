package com.example.agentflowai.orchestrator.data.agent

import com.example.agentflowai.orchestrator.domain.agent.Agent
import com.example.agentflowai.orchestrator.domain.model.AgentResult
import com.example.agentflowai.orchestrator.domain.model.AgentTask
import com.example.agentflowai.orchestrator.domain.model.AgentType
import kotlinx.coroutines.delay

class MockPlannerAgent : Agent {

    override val type: AgentType = AgentType.PLANNER

    override suspend fun execute(
        task: AgentTask,
        previousResults: List<AgentResult>
    ): AgentResult {
        delay(1500)

        val plan  = """
            
            Goal : ${task.description}
            
            Execution Plan:
            1. Understand the requirements.
            2. Research relevant information. 
            3. Prepare the requested output. 
            4. Review the final result.
            
        """.trimIndent()

        return AgentResult(
            agentType = type,
            output = plan
        )

    }

}
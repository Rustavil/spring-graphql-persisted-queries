package org.rustavil.graphql

import graphql.ExecutionResult
import graphql.execution.instrumentation.InstrumentationContext
import graphql.execution.instrumentation.InstrumentationState
import graphql.execution.instrumentation.SimplePerformantInstrumentation
import graphql.execution.instrumentation.parameters.InstrumentationExecutionParameters

class GraphQLRequestLoggingInstrumentation : SimplePerformantInstrumentation() {

    override fun beginExecution(
        parameters: InstrumentationExecutionParameters,
        state: InstrumentationState?,
    ): InstrumentationContext<ExecutionResult>? {
        println(
            """
                |query: ${parameters.query}
                |operation: ${parameters.operation}
                |variables: ${parameters.variables}
                |extensions: ${parameters.executionInput.extensions}
                """.trimMargin()
        )
        println()

        return super.beginExecution(parameters, state)
    }

}
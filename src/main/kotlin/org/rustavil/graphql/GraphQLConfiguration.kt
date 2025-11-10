package org.rustavil.graphql

import graphql.execution.instrumentation.Instrumentation
import graphql.execution.preparsed.persisted.ApolloPersistedQuerySupport
import graphql.execution.preparsed.persisted.InMemoryPersistedQueryCache
import org.springframework.boot.autoconfigure.graphql.GraphQlSourceBuilderCustomizer
import org.springframework.context.annotation.Bean
import org.springframework.context.annotation.Configuration

@Configuration
class GraphQLConfiguration {

    @Bean
    fun graphQlSourceBuilderCustomizer(
    ) = GraphQlSourceBuilderCustomizer { builder ->
        builder
            .configureGraphQl {
                val knownQueries = emptyMap<Any, String>()
                val persistedQueryCache = InMemoryPersistedQueryCache(knownQueries)
                it.preparsedDocumentProvider(
                    ApolloPersistedQuerySupport(persistedQueryCache)
                )
            }
    }

    @Bean
    fun graphQLRequestLogging(): Instrumentation = GraphQLRequestLoggingInstrumentation()
}
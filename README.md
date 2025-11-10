# Spring GraphQL Persisted Queries Example

This project demonstrates how to use [Spring GraphQL](https://spring.io/projects/spring-graphql) to build a GraphQL server in Java, with a focus on supporting **persisted queries**.

Persisted queries allow clients to send only a hash of the query instead of the full query text. The server stores the query mapped to its hash, reducing network payload and improving security. This technique is compatible with the Apollo Persisted Queries specification.

The included playbook shows:
- How to send standard GraphQL queries to a Spring GraphQL endpoint.
- How to calculate a SHA-256 hash for a query.
- How to register and use persisted queries by sending only the hash.

See [`src/playbooks/graphql-playbook.ipynb`](src/playbooks/graphql-playbook.ipynb) for a step-by-step demonstration.


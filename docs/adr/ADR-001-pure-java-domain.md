# ADR-001: Use Pure Java for the Domain Model

## Status
Accepted

## Context
The approval workflow requires a domain model that is independent of frameworks, databases, and external technologies.

## Decision
We decided to implement the domain model using pure Java 17.

The domain module does not depend on Spring, JPA, HTTP, or database technologies.

## Consequences
- The domain logic remains independent.
- Business rules can be tested easily.
- The application can be integrated with different infrastructure technologies.
- The domain module is easier to maintain and extend.
-
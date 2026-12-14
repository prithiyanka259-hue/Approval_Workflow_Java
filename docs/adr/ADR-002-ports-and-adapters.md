# ADR-002: Use Ports and Adapters Architecture

## Status
Accepted

## Context
The application needs to communicate with persistence, notification, and time services without depending directly on infrastructure implementations.

## Decision
We decided to define interfaces (ports) in the application layer and provide implementations (adapters) in the infrastructure layer.

The project includes:
- OrderRepository
- OrderNotificationPort
- TimeProvider
- InMemoryOrderRepository
- InMemoryOrderNotificationAdapter
- SystemTimeProvider

## Consequences
- Application logic remains independent of infrastructure.
- Adapters can be replaced without changing business logic.
- Testing becomes easier using in-memory implementations.
-
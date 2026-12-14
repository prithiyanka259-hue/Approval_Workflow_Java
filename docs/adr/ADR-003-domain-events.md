# ADR-003: Use Domain Events for Important Business Actions

## Status
Accepted

## Context
The approval workflow contains important business actions such as order confirmation, payment recording, and order cancellation.

These actions need to be represented as domain events.

## Decision
We decided to define the following domain events:

- OrderConfirmed
- PaymentRecorded
- OrderCancelled

The Order aggregate collects these events when the corresponding business actions occur.

## Consequences
- Important business actions are represented explicitly.
- Events can be inspected and tested.
- The domain model remains independent of external notification systems.
-
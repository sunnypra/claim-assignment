# Architecture Notes

This is a pretty standard modular monolith. I wanted to keep things simple and focus on getting the core features working well instead of over-engineering it.

## High-level view

```text
[ Angular Frontend ] 
        | (REST / JSON)
        v
[ Spring Boot Backend ]
        | (JPA)
        v
[ H2 Database ]
```

## Why this stack?
- **Spring Boot & Java**: It's what I'm most familiar with, and it fits perfectly with enterprise stuff. It's robust and there's a library for everything.
- **REST**: Simple, synchronous, easy to test with Postman or Swagger. I initially thought about using Kafka for async events (like sending emails or audit logs), but I realized it would add too much complexity and setup time for a take-home assignment. Decided to drop it to focus on the core domain logic.
- **Angular**: Good structure out of the box. Used standalone components because that's the new standard and it avoids NgModule mess.
- **H2**: Zero setup required for the reviewer. If this were real, I'd definitely use PostgreSQL.

## Domain Model
The core entities are User, Claim, and ClaimNote. 
- Claims have a status (SUBMITTED, UNDER_REVIEW, APPROVED, REJECTED, SETTLED). 
- I built a simple state machine in the service layer to make sure you can't go from SUBMITTED directly to SETTLED without being reviewed.

## Future improvements
If I had more time or was taking this to production:
- Swap H2 for PostgreSQL
- Add actual file uploads (S3) instead of just text notes
- Proper API gateway and Redis for caching
- Extract some services if the codebase gets too massive

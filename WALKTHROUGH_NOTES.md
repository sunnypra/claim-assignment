# Prep Notes for Walkthrough

## Intro (keep it < 5 mins)
- Quick overview: Motor & property claims across APAC.
- Mention my approach: keep it simple, focus on domain logic and clean code rather than crazy tech.
- *Don't read from slides, just talk naturally.*

## Architecture & Tech 
- Spring Boot + Angular.
- Mention dropping Kafka -> *important: explain WHY (time constraints, overkill for simple CRUD, wanted to ensure the app runs flawlessly on their machine).*
- Emphasize the modular monolith choice.

## Demo Flow (Practice this!)
1. Spin up both apps.
2. Show Swagger UI quickly.
3. Login as `claimant@test.com`.
   - Submit a new motor claim.
   - Show how the UI updates.
4. Open incognito window, login as `officer@test.com`.
   - Show the queue.
   - Open the claim I just submitted.
   - Add a note, move status to UNDER_REVIEW.
   - Approve it.
5. Show dashboard metrics.

## Code to show off
- The JWT Auth filter (show that I understand how it works).
- The `ClaimService` state transition logic (explain the validation).
- Frontend auth guard.

## Q&A Prep (things they might ask)
- *Why H2?* -> Just for the demo. Real world = Postgres + Flyway.
- *Scaling?* -> Stateless backend so we can spin up multiple instances.
- *Where are the tests?* -> Focused on core service logic for unit tests. Mention I'd add integration tests (Testcontainers) if I had more time.
- *File uploads?* -> Currently notes-based. Would integrate AWS S3 using presigned URLs to keep load off the backend.

## Questions for them
- What does the deployment pipeline look like for the current claims system?
- How big are the engineering teams in the APAC region?

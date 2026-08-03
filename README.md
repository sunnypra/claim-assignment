# Chubb APAC Claims Management Platform


## Tech Stack
- Backend: Java 17, Spring Boot 3
- Frontend: Angular 17
- Database: H2 (in-memory, super easy to run)

## How to run it

**Backend:**
```bash
cd backend
./mvnw spring-boot:run
```
Runs on http://localhost:8080. H2 console at http://localhost:8080/h2-console (jdbc:h2:mem:claimsdb).

**Frontend:**
```bash
cd frontend
npm install
ng serve
```
Runs on http://localhost:4200.

## Default Logins
- Claimant: claimant@test.com / password123
- Claims Officer: officer@test.com / password123 
- Manager: manager@test.com / password123

### Dummy Data Overview
When you log in using the accounts above, you will see a pre-populated set of **6 dummy claims** designed to demonstrate the platform's capabilities:
- **Claimant View**: `claimant@test.com` has 3 submitted claims across various statuses (SUBMITTED, IN_REVIEW, SETTLED).
- **Claims Officer View**: `officer@test.com` has 4 claims assigned to them to review and manage.
- **Manager View**: `manager@test.com` sees the global dashboard aggregating all 6 claims, exposing a total exposure of $44,700 across Singapore and Hong Kong markets.
## Project Structure
- `/backend`: Spring Boot stuff (controllers, services, entities, security)
- `/frontend`: Angular stuff (components, services, guards)
- Docs are in the root folder.

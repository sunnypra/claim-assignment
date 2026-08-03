# AI Journal - Claims Platform

**6:00 PM**
Started the assignment. Asked Claude to generate a Spring Boot pom.xml for a Java 17 web project with JPA, H2, and Security.
Result: Decent starting point. But it added Lombok which I usually prefer to avoid for these assignments so I don't have to deal with IDE plugin issues. Manually stripped out Lombok and generated getters/setters myself.

**6:15 PM**
Asked for a basic entity structure for a Claim system. Prompted: "Generate JPA entities for User, Claim, and ClaimNote".
Result: It gave me some okay entities, but missed a lot of the auditing fields. Also made everything bidirectional which is a pain for JSON serialization. I ended up rewriting the relationships to be mostly unidirectional and added `createdAt`/`updatedAt` fields manually.

**6:45 PM**
Trying to figure out Spring Security JWT setup. Asked ChatGPT: "Spring Boot 3 JWT stateless auth config".
Result: Huge wall of code. Most of it was deprecated (Spring Security 6 changed how HttpSecurity works). I had to spend like 20 minutes cross-referencing Baeldung to fix the filter chain and auth manager configuration. Annoying.

**7:30 PM**
Needed a state machine for claim statuses. Asked AI to write the validation logic.
Result: It just gave me a massive `switch` statement. I took the idea but refactored it into a proper enum-based transition map so it's cleaner.

**8:10 PM**
Moving to frontend. Generated standard Angular 17 app. Asked AI for a service to wrap the REST calls.
Result: Spot on. HttpClient is pretty standard, it nailed the interceptor for adding the JWT token to requests. Saved me some boilerplate typing.

**8:45 PM**
Working on the claim submission form. Asked for an Angular reactive form with validation for motor/property claims.
Result: The HTML was super messy and it tried to add all these crazy CSS animations and a dark mode toggle. I deleted all the styling and just wrote plain, clean CSS. I don't want it looking like a template. The reactive form TS code was helpful though.

**9:15 PM**
Staff dashboard time. I needed to calculate exposure metrics (total claim value by status). Asked AI for a quick JPA query.
Result: It gave me a native query that wouldn't work across different databases. I rewrote it using Spring Data JPA `@Query` with JPQL to keep it DB-agnostic.

**9:50 PM**
Testing. Didn't use AI here, just wrote a few JUnit tests for the core state transitions to make sure the validations work.

**10:30 PM**
Wrapping up docs. Asked AI to draft a README.
Result: Way too long and enterprise-y. Dropped most of it and just wrote practical run instructions.

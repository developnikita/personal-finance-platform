# Personal Finance Platform

A self-hosted personal finance management platform developed as a long-term software engineering learning project.

The project is intended to help individuals record financial transactions, plan budgets, review balances across multiple accounts, and compare actual spending with planned spending.

At the same time, the repository serves as a practical environment for studying modern Java development, software architecture, testing, frontend development, Android development, DevOps, observability, and distributed systems.

## Project Status

> **Early development and learning stage**

The product is currently in the project setup, domain exploration, and Java fundamentals phase.

No production-ready application is available yet.

Current focus:

* repository and GitHub workflow setup;
* Java language and JVM fundamentals;
* domain modelling;
* automated testing;
* architecture documentation;
* implementation of an in-memory finance reporting exercise.

## Product Vision

The complete Product Vision is available here:

[Product Vision](docs/vision/product-vision.md)

The initial product is designed for a single user who manually records financial transactions and wants to plan and review a personal budget.

The first release will be deployed as a private, self-hosted application and accessed through a web client.

## Primary Product Goals

The application should eventually allow the user to:

* record income and expenses;
* manage multiple financial accounts;
* review balances across accounts;
* review total income and expenses;
* create monthly budgets by category;
* compare planned and actual spending;
* analyse spending by category and time period;
* verify account balances through reconciliation;
* preserve financial data between application restarts.

## Initial Release Scope

The initial release is intentionally limited.

It will support:

* a single application user;
* manually entered transactions;
* income and expense operations;
* financial accounts;
* expense categories;
* monthly category budgets;
* balance calculation;
* budget comparison;
* basic financial reports;
* private self-hosted deployment;
* a web-based user interface;
* documented deployment and backup procedures.

## Non-Goals for the Initial Release

The first release will not include:

* communication between users;
* shared household budgets;
* synchronisation with banking applications;
* receipt scanning;
* automatic extraction of receipt items;
* personalised financial advice;
* investment advice;
* multiple application users;
* public cloud hosting;
* native mobile applications;
* microservice-based architecture.

These capabilities may be considered in later development stages.

## Architecture Direction

The backend will begin as a **modular monolith**.

This approach is intended to provide:

* simple local development and deployment;
* clear module boundaries;
* lower operational complexity;
* easier automated testing;
* opportunities to identify real service boundaries before introducing distributed systems.

Microservices will only be introduced when a demonstrated technical or product need justifies them.

Possible reasons for extracting a service may include:

* independent scaling requirements;
* a separate deployment lifecycle;
* fault isolation;
* a clearly defined bounded context;
* different performance or availability requirements;
* independent ownership.

Important architecture decisions will be documented using Architecture Decision Records.

The project will primarily use:

* C4 diagrams for system and container-level architecture;
* UML sequence diagrams for important interactions;
* UML state diagrams where lifecycle modelling is useful;
* Architecture Decision Records for significant technical decisions.

## Technology Direction

The exact technology stack will evolve through implementation and documented architecture decisions.

### Backend

Planned direction:

* Java;
* Spring Boot;
* Maven;
* PostgreSQL;
* Flyway;
* JUnit;
* Testcontainers;
* Spring Security;
* OpenAPI.

The first Java exercises will be implemented without Spring to develop a clear understanding of the language, domain model, collections, validation, and testing.

### Frontend

The frontend framework has not been selected yet.

The decision will be made after comparing several options, including:

* React;
* Angular;
* Vue;
* Svelte.

The final choice will be documented in an Architecture Decision Record after a small technical comparison.

### Android

A native Android application is planned for a later development stage.

The expected direction is:

* Kotlin;
* Jetpack Compose;
* Coroutines;
* Flow;
* Room;
* a REST API client.

### Infrastructure

The infrastructure track may eventually include:

* Docker;
* Docker Compose;
* Linux;
* virtual machines;
* Proxmox;
* reverse proxy configuration;
* CI/CD;
* Kubernetes;
* Helm;
* secret management;
* database backups and restoration;
* load balancing;
* monitoring;
* logging;
* distributed tracing;
* alerting;
* load testing.

Infrastructure components will be introduced gradually and only when the current project stage requires them.

## Repository Structure

```text
.
├── .github/
│   ├── ISSUE_TEMPLATE/
│   └── pull_request_template.md
│
├── android/
│   └── README.md
│
├── backend/
│   └── README.md
│
├── frontend/
│   └── README.md
│
├── infra/
│   └── README.md
│
├── learning/
│   └── java/
│       └── README.md
│
├── docs/
│   ├── architecture/
│   │   ├── adr/
│   │   ├── c4/
│   │   └── uml/
│   │
│   ├── java/
│   ├── postmortems/
│   ├── progress/
│   ├── requirements/
│   └── vision/
│       └── product-vision.md
│
├── .editorconfig
├── .gitignore
├── CONTRIBUTING.md
└── README.md
```

### Directory Responsibilities

* `backend/` — the production backend application;
* `frontend/` — the web client;
* `android/` — the future native Android application;
* `infra/` — deployment and infrastructure configuration;
* `learning/` — isolated exercises that are not part of the production application;
* `docs/vision/` — product vision and long-term direction;
* `docs/requirements/` — domain and functional requirements;
* `docs/architecture/adr/` — Architecture Decision Records;
* `docs/architecture/c4/` — C4 architecture diagrams;
* `docs/architecture/uml/` — UML diagrams;
* `docs/java/` — Java learning and design notes;
* `docs/progress/` — sprint reviews, retrospectives, and skill tracking;
* `docs/postmortems/` — analysis of significant failures and incidents.

## Development Process

The project uses two-week iterations with an expected learning and development capacity of approximately 14 hours per week.

The actual scope may be adjusted when personal workload or other responsibilities reduce the available time.

A normal task follows this workflow:

```text
Backlog
→ Ready
→ In Progress
→ In Review
→ Done
```

The expected implementation cycle is:

1. Create or refine a GitHub Issue.
2. Define scope, constraints, and acceptance criteria.
3. Assign the task to the current iteration.
4. Create a dedicated branch.
5. Open a Draft Pull Request.
6. Implement the change.
7. Add or update automated tests.
8. Perform a self-review.
9. Request technical review.
10. Discuss and resolve review comments.
11. Merge the Pull Request.
12. Close the related Issue.
13. Record the completed work and lessons learned.

## Branching Strategy

The repository uses a simple trunk-based workflow.

The permanent branch is:

```text
main
```

Each task is implemented in a short-lived branch.

Examples:

```text
feature/java-001-finance-reporting
feature/add-transaction-domain-model
docs/add-java-design-note
fix/correct-balance-calculation
chore/configure-github-project
```

Direct changes to `main` should be avoided after the initial repository bootstrap.

Changes should normally be merged through Pull Requests.

## Commit Messages

Commit messages should describe a logical change.

Examples:

```text
chore: initialise repository structure
docs: add product vision
docs: add JAVA-001 design note
feat: add transaction domain model
feat: calculate finance report
test: cover transaction validation
fix: preserve decimal precision in report totals
```

Temporary messages such as `update`, `changes`, or `final fix` should be avoided.

## Pull Request Review

Review comments may use the following severity levels:

* `BLOCKER` — the change must not be merged;
* `MAJOR` — a significant correctness, architecture, or maintainability issue;
* `MINOR` — a useful improvement that does not invalidate the implementation;
* `QUESTION` — a decision that requires explanation or justification;
* `NIT` — a small stylistic suggestion;
* `EN-GRAMMAR` — an English grammar issue;
* `EN-NATURAL` — understandable wording that could sound more natural;
* `EN-STYLE` — a technical writing style issue.

Review comments are not commands by default.

Technical disagreements should be discussed and resolved through arguments, constraints, evidence, and trade-offs.

## Definition of Done

A task is considered complete when:

* its acceptance criteria are satisfied;
* the project builds successfully;
* required automated tests pass;
* important edge cases are handled;
* documentation is updated;
* no credentials or private financial data are committed;
* relevant architecture decisions are documented;
* a self-review has been completed;
* review comments have been resolved;
* the implementation can be explained and defended by the developer.

## Learning Approach

The project follows an active learning approach.

Complete solutions should not be provided immediately when a problem occurs.

The preferred support sequence is:

1. describe the expected and actual behaviour;
2. explain the current hypothesis;
3. answer guiding questions;
4. narrow down the relevant concept;
5. examine a small isolated example;
6. review a partial implementation;
7. study a complete solution only when previous steps are insufficient.

The goal is not only to produce working code, but also to understand:

* how the code behaves;
* why a particular design was selected;
* which alternatives were considered;
* which trade-offs were accepted;
* when the decision should be reconsidered.

## Engineering Learning Goals

The project is intended to develop practical knowledge in the following areas.

### Java and JVM

* Java language fundamentals;
* collections and generics;
* exceptions;
* immutability;
* records;
* Stream API;
* concurrency;
* virtual threads;
* Java Memory Model;
* class loading;
* bytecode;
* garbage collection;
* profiling and diagnostics.

### Backend Development

* Spring dependency injection;
* Spring Boot configuration;
* REST API design;
* validation;
* transaction management;
* persistence;
* authentication and authorisation;
* error handling;
* API documentation.

### Data Management

* relational data modelling;
* PostgreSQL;
* indexes;
* query plans;
* transactions and isolation levels;
* optimistic and pessimistic locking;
* schema migrations;
* backups;
* restore testing;
* data integrity.

### Architecture

* layered architecture;
* hexagonal architecture;
* clean architecture;
* Domain-Driven Design;
* bounded contexts;
* modular monoliths;
* microservices;
* event-driven architecture;
* idempotency;
* eventual consistency;
* outbox pattern;
* sagas;
* retries and circuit breakers.

### Testing

* unit testing;
* integration testing;
* API testing;
* end-to-end testing;
* test design;
* Testcontainers;
* architecture testing;
* load testing;
* security testing.

### DevOps and Operations

* GitHub Actions;
* Docker;
* container orchestration;
* Linux administration;
* virtual machines;
* Proxmox;
* Kubernetes;
* deployment strategies;
* monitoring;
* logging;
* tracing;
* alerting;
* incident analysis.

## Roadmap

The current high-level roadmap is:

1. Repository and engineering workflow setup.
2. Java fundamentals and diagnostic exercises.
3. Domain discovery.
4. Finance domain core.
5. Modular backend MVP.
6. PostgreSQL persistence and migrations.
7. Web frontend.
8. First self-hosted deployment.
9. CI/CD.
10. Backups and restoration.
11. Monitoring, logging, and tracing.
12. Performance and load testing.
13. Distributed system patterns.
14. Evidence-based service extraction.
15. Kubernetes deployment.
16. Native Android application.
17. Interview preparation and system design practice.

The roadmap may change as the project develops and new technical constraints are discovered.

## Current Task

The current engineering task is:

```text
JAVA-001 — Build an In-Memory Finance Reporting Application
```

Its first deliverable is:

```text
docs/java/java-001-design-note.md
```

The exercise will be implemented without Spring, a database, file persistence, or dependency injection frameworks.

## Language

Project documentation, source code, GitHub Issues, Pull Requests, and Architecture Decision Records are written in English.

Technical discussions may initially take place in Russian when necessary to avoid limiting architectural reasoning.

English documentation will be reviewed for:

* correctness;
* clarity;
* natural wording;
* technical writing style.

The project uses British English where spelling conventions differ.

## Security and Privacy

The repository must not contain:

* passwords;
* access tokens;
* private keys;
* production connection strings;
* real personal financial records;
* private infrastructure addresses;
* unprotected `.env` files;
* confidential user information.

Sample financial data must be fictional or anonymised.

## Contributing

The project is currently developed as a personal learning project.

Contribution guidelines will be added as the project matures.

See [CONTRIBUTING.md](CONTRIBUTING.md) for the current development workflow.

## Licence

An open-source licence has not been selected yet.

The licence decision will be documented separately before the repository is presented as an open-source project.

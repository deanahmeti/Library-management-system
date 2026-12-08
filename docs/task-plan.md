# Library Management System - Task Plan

## 1. Document Purpose

This document establishes the development plan for the Library
Management System. It identifies project tasks, priorities,
estimated effort, development status, and completion evidence.

This document will be updated throughout development to reflect
completed work, changes in scope, and project progress.

## 2. Project Information

- Course: COMP 373
- Semester: Fall 2026
- Developer: Dean Ahmeti
- Project Type: Individual
- Development Approach: Incremental Development
- Architecture: Layered Model-View-Controller (MVC)
- Version Control: Git and GitHub

## 3. Task Status Definitions

| Status | Definition |
| --- | --- |
| Not Started | Development has not begun. |
| In Progress | Development or verification is underway. |
| Completed | Implementation and required verification are complete and integrated into main. |
| Verified Locally | Implementation and local verification are complete on the feature branch. Integration is pending. |
| Deferred | Task has been postponed or removed from the current scope. |

## 4. Development Task Plan

### Phase 1 - Project Initialization

| ID | Task | Priority | Estimated Time | Status | Completion Evidence |
| --- | --- | --- | --- | --- | --- |
| T-01 | Define project scope and core requirements | High | 30 min | Completed | Project proposal |
| T-02 | Configure Java and IntelliJ development environment | High | 30 min | Completed | Java 21 and successful compilation |
| T-03 | Initialize Spring Boot project and dependencies | High | 30 min | Completed | pom.xml and successful startup |
| T-04 | Establish Git and GitHub repository | High | 30 min | Completed | GitHub repository and initial commit |
| T-05 | Establish project structure and documentation | High | 30 min | Verified Locally | README, task plan, and project documentation |

### Phase 2 - Domain Models and Persistence

| ID | Task | Priority | Estimated Time | Status | Completion Evidence |
| --- | --- | --- | --- | --- | --- |
| T-06 | Establish layered application architecture | High | 30 min | Completed | Controller, model, service, and repository packages |
| T-07 | Configure persistent H2 database | High | 30 min | Completed | application.properties and database connection |
| T-08 | Implement Book entity and repository | High | 1 hr | Completed | Book.java, BookRepository.java, and books table |
| T-09 | Implement BookCopy entity and repository | High | 1 hr | Verified Locally | BookCopy mapping and HTTP inventory workflow |
| T-10 | Implement Member entity and repository | High | 1 hr | Verified Locally | Member mapping and HTTP member workflow |
| T-11 | Implement Loan entity and repository | High | 1.5 hrs | Verified Locally | Loan mapping and restart verification |

### Phase 3 - Backend and Business Logic

| ID | Task | Priority | Estimated Time | Status       | Completion Evidence |
| --- | --- | --- | --- |--------------| --- |
| T-12 | Implement BookService and book management operations | High | 1.5 hrs | Completed | BookService.java and verified CRUD operations |
| T-13 | Implement inventory and book availability logic | High | 1.5 hrs | Verified Locally | Inventory availability through checkout and return |
| T-14 | Implement member management operations | High | 1.5 hrs | Verified Locally | HTTP registration, editing, validation, and deletion |
| T-15 | Implement borrowing and return operations | High | 2 hrs | Verified Locally | HTTP checkout and return, including competing requests |
| T-16 | Implement due dates, validation, and business rules | High | 1.5 hrs | Verified Locally | Field errors, 14-day due date, overdue boundary, and deletion rules |

### Phase 4 - Controllers and User Interface

| ID | Task | Priority | Estimated Time | Status    | Completion Evidence |
| --- | --- | --- | --- |-----------| --- |
| T-17 | Implement application homepage and navigation | High | 30 min | Completed | HomeController.java and index.html |
| T-18 | Implement book management interface | High | 1.5 hrs | Completed | BookController.java and books.html |
| T-19 | Implement inventory and member management interfaces | High | 2 hrs | Verified Locally | Inventory and members pages rendered during HTTP tests |
| T-20 | Implement borrowing, return, and loan history interfaces | High | 2 hrs | Verified Locally | Loans page, return action, and history rendered during HTTP tests |
| T-21 | Implement CSS styling and dashboard improvements | Medium | 2 hrs | Verified Locally | Shared navigation and stylesheet. Analytics dashboard deferred. |

### Phase 5 - Testing and Quality Assurance

| ID | Task | Priority | Estimated Time | Status | Completion Evidence |
| --- | --- | --- | --- | --- | --- |
| T-22 | Verify application startup and database connectivity | High | 30 min | Completed | Successful startup and H2 console |
| T-23 | Test book and inventory management functionality | High | 1 hr | Verified Locally | HTTP book and inventory checks and file-backed restart |
| T-24 | Test member and loan management functionality | High | 1 hr | Verified Locally | HTTP member and circulation checks |
| T-25 | Implement automated unit and integration tests | High | 2 hrs | Verified Locally | Three passing JUnit tests, including two HTTP integration scenarios |
| T-26 | Perform end-to-end testing and resolve defects | High | 1.5 hrs | Verified Locally | Packaged app smoke test and isolated H2 restart |

### Phase 6 - Documentation and Final Delivery

| ID | Task | Priority | Estimated Time | Status | Completion Evidence |
| --- | --- | --- | --- | --- | --- |
| T-27 | Document functional requirements and project scope | Medium | 30 min | Verified Locally | requirements.md |
| T-28 | Document software architecture and design decisions | High | 1 hr | Verified Locally | architecture.md and embedded design decisions |
| T-29 | Document testing results and known limitations | High | 1 hr | Verified Locally | test-evidence.md and known-limitations.md |
| T-30 | Prepare final project demonstration | High | 1 hr | Verified Locally | README demo walkthrough with verified workflows |
| T-31 | Complete final repository review and project submission | High | 30 min | In Progress | Local review complete. Commit, push, merge, and submission pending. |

## 5. Current Development Progress

| Status | Task Count |
| --- | ---: |
| Completed | 11 |
| Verified Locally | 19 |
| In Progress | 1 |
| Not Started | 0 |
| Deferred | 0 |
| Total | 31 |

The core implementation is locally verified on `feature/book-validation`. The estimated times in the task tables are planning estimates. GitHub integration and course submission remain open.

## 6. Verified Local Milestone

- [x] Catalog CRUD, title and author search, duplicate ISBN checks, and server-side validation
- [x] Physical copies and availability
- [x] Member registration, editing, and protected deletion
- [x] Checkout, 14-day due dates, returns, and history
- [x] Shared navigation and styling
- [x] Automated HTTP checks and file-backed restart verification

## 7. Development Workflow

Each development task should follow the established GitHub
feature branch workflow.

1. Identify the task being implemented.
2. Create a feature branch.
3. Implement the required functionality.
4. Compile and test the application.
5. Update relevant documentation and task status.
6. Commit and push changes to GitHub.
7. Create and review a pull request.
8. Merge verified changes into the main branch.

## 8. Definition of Done

A development task is considered completed when:

- The required functionality has been implemented.
- The application compiles successfully.
- Relevant functionality has been tested.
- Identified defects affecting the task have been resolved.
- Relevant documentation has been updated.
- Changes have been committed and merged into the main branch.
- Completion evidence has been recorded.

## 9. Task Plan Maintenance

Task statuses and completion evidence will be updated as
development progresses.

Estimated effort may be revised when new technical challenges,
dependencies, or changes in project scope are identified.

Additional features will be considered only after the core
functional requirements have been implemented and verified.

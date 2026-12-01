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
| Completed | Implementation and required verification are complete. |
| Deferred | Task has been postponed or removed from the current scope. |

## 4. Development Task Plan

### Phase 1 - Project Initialization

| ID | Task | Priority | Estimated Time | Status | Completion Evidence |
| --- | --- | --- | --- | --- | --- |
| T-01 | Define project scope and core requirements | High | 30 min | Completed | Project proposal |
| T-02 | Configure Java and IntelliJ development environment | High | 30 min | Completed | Java 21 and successful compilation |
| T-03 | Initialize Spring Boot project and dependencies | High | 30 min | Completed | pom.xml and successful startup |
| T-04 | Establish Git and GitHub repository | High | 30 min | Completed | GitHub repository and initial commit |
| T-05 | Establish project structure and documentation | High | 30 min | In Progress | README.md and task-plan.md |

### Phase 2 - Domain Models and Persistence

| ID | Task | Priority | Estimated Time | Status | Completion Evidence |
| --- | --- | --- | --- | --- | --- |
| T-06 | Establish layered application architecture | High | 30 min | Completed | Controller, model, service, and repository packages |
| T-07 | Configure persistent H2 database | High | 30 min | Completed | application.properties and database connection |
| T-08 | Implement Book entity and repository | High | 1 hr | Completed | Book.java, BookRepository.java, and books table |
| T-09 | Implement BookCopy entity and repository | High | 1 hr | Not Started | BookCopy model and inventory table |
| T-10 | Implement Member entity and repository | High | 1 hr | Not Started | Member model and database table |
| T-11 | Implement Loan entity and repository | High | 1.5 hrs | Not Started | Loan model and entity relationships |

### Phase 3 - Backend and Business Logic

| ID | Task | Priority | Estimated Time | Status       | Completion Evidence |
| --- | --- | --- | --- |--------------| --- |
| T-12 | Implement BookService and book management operations | High | 1.5 hrs | Completed    | BookService.java and verified CRUD operations |
| T-13 | Implement inventory and book availability logic | High | 1.5 hrs | Not Started  | Inventory service and availability updates |
| T-14 | Implement member management operations | High | 1.5 hrs | Not Started  | Member service and verified CRUD operations |
| T-15 | Implement borrowing and return operations | High | 2 hrs | Not Started  | Loan service and verified transactions |
| T-16 | Implement due dates, validation, and business rules | High | 1.5 hrs | In progress  | Verified validation and borrowing restrictions |

### Phase 4 - Controllers and User Interface

| ID | Task | Priority | Estimated Time | Status    | Completion Evidence |
| --- | --- | --- | --- |-----------| --- |
| T-17 | Implement application homepage and navigation | High | 30 min | Completed | HomeController.java and index.html |
| T-18 | Implement book management interface | High | 1.5 hrs | Completed | BookController.java and books.html |
| T-19 | Implement inventory and member management interfaces | High | 2 hrs | Not Started | Inventory and member management pages |
| T-20 | Implement borrowing, return, and loan history interfaces | High | 2 hrs | Not Started | Loan management pages and transaction history |
| T-21 | Implement CSS styling and dashboard improvements | Medium | 2 hrs | Not Started | Stylesheet and updated user interface |

### Phase 5 - Testing and Quality Assurance

| ID | Task | Priority | Estimated Time | Status | Completion Evidence |
| --- | --- | --- | --- | --- | --- |
| T-22 | Verify application startup and database connectivity | High | 30 min | Completed | Successful startup and H2 console |
| T-23 | Test book and inventory management functionality | High | 1 hr | In Progress | Manual and automated test results |
| T-24 | Test member and loan management functionality | High | 1 hr | Not Started | Verified member and loan transactions |
| T-25 | Implement automated unit and integration tests | High | 2 hrs | Not Started | JUnit test files and execution results |
| T-26 | Perform end-to-end testing and resolve defects | High | 1.5 hrs | Not Started | Test evidence and resolved defects |

### Phase 6 - Documentation and Final Delivery

| ID | Task | Priority | Estimated Time | Status | Completion Evidence |
| --- | --- | --- | --- | --- | --- |
| T-27 | Document functional requirements and project scope | Medium | 30 min | Not Started | requirements.md |
| T-28 | Document software architecture and design decisions | High | 1 hr | Not Started | architecture.md and design-decisions.md |
| T-29 | Document testing results and known limitations | High | 1 hr | Not Started | test-evidence.md and known-limitations.md |
| T-30 | Prepare final project demonstration | High | 1 hr | Not Started | Demonstration outline and verified workflows |
| T-31 | Complete final repository review and project submission | High | 30 min | Not Started | Final repository, documentation, and submission |

## 5. Current Development Progress

| Status | Task Count |
| --- |------------|
| Completed | 12         |
| In Progress | 2          |
| Not Started | 17         |
| Deferred | 0          |
| Total | 31         |

- Total estimated development effort: 32 hours
- Current development phase: Book Management
- Next milestone: Complete Book Management functionality

## 6. Current Milestone - Book Management

- [x] Implement Book entity
- [x] Implement BookRepository
- [x] Establish BookService
- [x] Establish BookController
- [x] Implement book submission
- [x] Display library catalog
- [x] Prevent duplicate ISBN records
- [x] Verify database storage
- [ ] Verify persistence after application restart
- [ ] Implement book searching
- [ ] Implement book editing
- [ ] Implement book deletion
- [ ] Implement server-side input validation
- [ ] Complete functional testing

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

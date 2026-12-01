# Library Management System

## Project Overview

The Library Management System is a backend-focused, full-stack web
application developed using Java and Spring Boot. The application
is designed to help libraries manage book collections, library
members, inventory, and borrowing transactions.

The project emphasizes software architecture, advanced
object-oriented design, maintainability, and separation of concerns.

## Project Information

- Course: COMP 373 - Software Architecture
- Semester: Fall 2026
- Developer: Dean Ahmeti
- Project Type: Individual
- Status: In Development

## Technology Stack

| Technology | Purpose |
| --- | --- |
| Java 21 | Primary programming language |
| Spring Boot | Application framework |
| Spring MVC | Web application architecture |
| Spring Data JPA | Database access and persistence |
| Hibernate | Object-relational mapping |
| H2 Database | Persistent local database |
| Thymeleaf | Dynamic HTML templates |
| HTML | Frontend structure |
| CSS | Frontend styling (planned) |
| Maven | Build and dependency management |
| JUnit 5 | Automated testing (planned) |
| Git and GitHub | Version control |

## Software Architecture

The application follows the Model-View-Controller (MVC)
architectural style, supported by service and repository layers.

| Layer | Responsibility |
| --- | --- |
| Model | Represents application entities and data |
| View | Displays information and receives user input |
| Controller | Handles HTTP requests and responses |
| Service | Implements business logic and rules |
| Repository | Manages database access |
| Database | Stores persistent application records |

### Application Flow

Browser → Controller → Service → Repository → Database

The layered architecture promotes maintainability, modularity,
testability, and separation of concerns.

## Design Principles and Patterns

The project incorporates the following software design concepts:

- Model-View-Controller (MVC)
- Repository Pattern
- Dependency Injection
- Encapsulation
- Separation of Concerns
- Single Responsibility Principle
- Object-Relational Mapping (ORM)

Additional SOLID principles and design patterns will be explored
throughout development.

## Functional Requirements

### Book Management

- [x] Add new books
- [x] Display library catalog
- [x] Prevent duplicate ISBN records
- [x] Store book records in a persistent database
- [ ] Search books by title and author
- [ ] Edit existing book records
- [ ] Delete book records
- [ ] Server-side input validation

### Inventory Management

- [ ] Manage individual book copies
- [ ] Track book availability
- [ ] Maintain inventory records

### Member Management

- [ ] Register library members
- [ ] View library members
- [ ] Edit member information
- [ ] Manage member records

### Loan Management

- [ ] Process book borrowing
- [ ] Process book returns
- [ ] Track borrowing dates
- [ ] Track due dates
- [ ] Update book availability
- [ ] Maintain borrowing history

### User Interface

- [x] Application homepage
- [x] Book management page
- [x] Basic page navigation
- [ ] Member management page
- [ ] Loan management page
- [ ] Library dashboard
- [ ] CSS styling

## Stretch Goals

- Book reservations
- Overdue notifications
- Automated inventory reports
- Strategy Pattern for different borrowing policies

## Project Structure

```text
library-management/
├── src/
│   ├── main/
│   │   ├── java/
│   │   │   └── Library/Management/System/
│   │   │       ├── controller/
│   │   │       ├── model/
│   │   │       ├── repository/
│   │   │       ├── service/
│   │   │       └── LibraryManagementApplication.java
│   │   └── resources/
│   │       ├── static/
│   │       ├── templates/
│   │       └── application.properties
│   └── test/
├── .gitignore
├── mvnw
├── mvnw.cmd
├── pom.xml
└── README.md
```

## Running the Application

### Prerequisites

- Java Development Kit (JDK) 21
- Git
- IntelliJ IDEA or another Java-compatible IDE

The Maven Wrapper is included in the project, so a separate
Maven installation is not required.

### Clone the Repository

```bash
git clone https://github.com/deanahmeti/Library-management-system.git
cd Library-management-system
```

### Compile the Application

```bash
./mvnw clean compile
```

### Start the Application

```bash
./mvnw spring-boot:run
```

### Access the Application

| Page | URL |
| --- | --- |
| Homepage | http://localhost:8080 |
| Book Management | http://localhost:8080/books |
| H2 Database Console | http://localhost:8080/h2-console |

## Database Configuration

The application uses a file-based H2 database to preserve records
between application restarts.

| Setting | Value |
| --- | --- |
| JDBC URL | jdbc:h2:file:./data/librarydb |
| Username | sa |
| Password | Blank (local development only) |

Local database files are excluded from version control through
the .gitignore file.

The current database configuration is intended for local
development and is not suitable for public deployment.

## Testing and Verification

The following functionality has been manually verified:

| Test | Status |
| --- | --- |
| Application compilation | Passed |
| Application startup | Passed |
| Database connection | Passed |
| Book table creation | Passed |
| Homepage navigation | Passed |
| Book submission | Passed |
| Book retrieval | Passed |
| Duplicate ISBN prevention | Passed |

Automated unit and integration tests will be implemented using
JUnit as development progresses.

## Development Workflow

The project uses Git and GitHub for version control.

Development will follow a feature branch workflow:

1. Create a feature branch.
2. Implement and document changes.
3. Compile and test the application.
4. Commit changes with descriptive messages.
5. Push the feature branch to GitHub.
6. Create a pull request.
7. Review and merge changes into the main branch.

## Current Limitations

- User authentication and role-based authorization are not implemented.
- Book editing, deletion, and searching are not yet available.
- Inventory, member, and loan management are under development.
- Automated application tests have not yet been implemented.
- The application currently runs in a local development environment.

## Author

Dean Ahmeti

Loyola University Chicago

COMP 373 - Fall 2026

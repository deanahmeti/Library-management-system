# Library Management System

COMP 373 Software Architecture · Fall 2026 · Dean Ahmeti

A local web application for managing a library catalog, physical copies, members, and circulation. It uses Java 21, Spring Boot 4.2.0, Spring MVC, Thymeleaf, Spring Data JPA, and file-backed H2.

## Run locally

From the project root, select JDK 21 in IntelliJ or use a Java 21 terminal.

```sh
./mvnw test
./mvnw spring-boot:run
```

On Windows, use `mvnw.cmd`. Open [the library homepage](http://localhost:8080/) after startup. In IntelliJ, you can also run `LibraryManagementApplication` with the project root as the working directory.

| Page | What you can do |
| --- | --- |
| `/books` | Add, search, edit, and delete catalog entries. Search matches titles and authors. |
| `/inventory` | Add a physical copy of a catalog book and see whether each copy is available. |
| `/members` | Register members, edit contact details, and delete members without loan history. |
| `/loans` | Check out an available copy, see its due date, record a return, and review loan history. |

The local database is `jdbc:h2:file:./data/librarydb`. The development H2 console is at `/h2-console`, with username `sa` and a blank password. Start the app from the project root to reopen the same file. Keep the `data/` folder local. Tests use their own in-memory database.

## Demo walkthrough

1. Add a book, then search for it using part of the title. Try the same ISBN again to show duplicate validation.
2. Add two physical copies in Inventory and register a member in Members.
3. Check out one copy. Show the 14-day due date in Loans and the different statuses of the two copies in Inventory.
4. Return the copy. Show that it is available again and that the original loan remains in history.
5. Attempt to delete the returned copy or its member to demonstrate history protection.

## Project documentation

- [Functional requirements](docs/requirements.md)
- [Architecture and design decisions](docs/architecture.md)
- [Test evidence](docs/test-evidence.md)
- [Known limitations](docs/known-limitations.md)
- [Task plan](docs/task-plan.md)

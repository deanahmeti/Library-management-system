# Architecture and design decisions

## Request flow

The browser submits HTML forms to Spring MVC controllers. Controllers bind and validate those forms, call services, and supply model attributes to Thymeleaf. Successful writes redirect to a list page so a refresh reloads the page without repeating the write. Spring Data JPA repositories express queries and persist the service's changes through Hibernate.

The services own circulation, availability, uniqueness checks, and deletion rules. The same rules apply to any caller of the service, including a caller that bypasses the web form. Form-level constraints supply field messages, and database constraints back up unique keys and foreign-key relationships.

## Domain relationships

```mermaid
erDiagram
    BOOK ||--o{ BOOK_COPY : has
    BOOK_COPY ||--o{ LOAN : appears_in
    MEMBER ||--o{ LOAN : borrows_through
```

`Book` holds bibliographic details. `BookCopy` represents one physical item with its own ID. `Loan` connects one copy and one member and records checkout, due, and return dates. The original `books` table remains compatible with the earlier catalog implementation.

## Transactions and availability

Availability comes from the absence of a loan with an empty return date. This gives the application one source of truth. Checkout locks the copy row while checking for an active loan and creating the new one. Checkout also locks the member so that checkout and member deletion agree on whether the member can be removed. Copy deletion uses the same copy lock, and adding a copy and deleting its book share a book lock. Return updates the loan in one transaction and uses an entity version to detect competing returns.

Deletion checks protect loan history. A copy or member referenced by any loan is retained, including after the return. Foreign keys protect those references at the database level. The date policy is 14 calendar days using the server's local date. An open loan becomes overdue the day after its due date.

## Local persistence

H2 gives the project file-backed persistence with a single Java process. Hibernate updates the existing schema for local development. Automated HTTP tests start the application with a separate in-memory database and exercise the same routes and templates as the browser.

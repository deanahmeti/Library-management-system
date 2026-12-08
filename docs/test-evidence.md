# Test evidence

Verified on December 7, 2026 with Java 21 and Spring Boot 4.2.0. The Maven Wrapper's `package` goal built the executable JAR. Three JUnit tests passed with zero failures, errors, or skips.

## Automated tests

Run `./mvnw test` from the project root with Java 21. The HTTP tests use an embedded server on a random port and an isolated in-memory H2 database.

| Test | Verified behavior |
| --- | --- |
| Book workflow | Home navigation and stylesheet load. Book forms report required fields, invalid numeric input, future publication years, and duplicate ISBNs. Search matches titles and authors case-insensitively. Valid edits persist, invalid edits leave stored data intact, and unknown IDs produce handled responses. |
| Inventory, member, and loan workflow | The app adds multiple copies to a book and deletes unused copies. It validates, edits, and deletes members where permitted. Two competing HTTP requests create only one active loan for the same copy. Checkout and return update availability, duplicate returns report an error, and loan history blocks destructive deletion. |
| Overdue rule | An open loan due yesterday is overdue. A loan due today or already returned is outside the overdue state. |

## File-backed restart check

1. Copied the stopped local H2 database to a temporary folder and started the packaged application against it. All three existing catalog entries loaded.
2. Added a book, a physical copy, and a member through HTTP forms. Checked out the copy and verified its due date.
3. Stopped and restarted the application against the same temporary database. The previous catalog and the new book, copy, member, and open loan were present. Returning the copy restored its availability.
4. Compared the original database file's SHA-256 checksum before and after the check. It matched.

The HTTP checks cover application behavior and template rendering. A visual browser and accessibility review remains outside this verification.

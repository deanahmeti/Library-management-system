# Functional requirements

| Area | Requirement |
| --- | --- |
| Catalog | Store a title, author, and unique ISBN for each book. Genre and publication year are optional. The year must be positive and no later than the current year. |
| Catalog | List books, search by partial title or author regardless of case, and edit existing records. |
| Inventory | Assign a generated identifier to each physical copy. A catalog entry may have multiple copies. Show each copy's current availability. |
| Members | Register, list, and edit members. Require a name and a valid email address, unique after lowercasing. |
| Circulation | Check out an available copy to an existing member. Record checkout and due dates, with a fixed 14-calendar-day term. |
| Circulation | Record a return once. Make the returned copy available for another checkout while preserving its loan history. Mark open loans past their due date as overdue. |
| Deletion | Allow removal of members and copies without any loan history. Require a book's copies to be removed before deleting its catalog entry. |
| Persistence | Preserve catalog, copies, members, and loans across local application restarts. |

# Known limitations

- The app targets local development and classroom demonstration. Authentication, user roles, and production deployment configuration are outside the current scope.
- The loan period is fixed at 14 calendar days. Reservations, renewals, fines, reminders, and configurable policies are outside the current scope.
- Loan history displays current book and member details alongside recorded dates. It does not snapshot names or titles at checkout.
- Copies and members with history are retained. There is no archive or retirement action.
- Lists are unpaginated. The homepage provides navigation, and an analytics dashboard is deferred.
- ISBNs are checked for presence, length, and exact uniqueness. ISBN checksum verification and normalization are outside the current scope.
- Hibernate updates the local schema automatically. The project has no versioned schema migration history.

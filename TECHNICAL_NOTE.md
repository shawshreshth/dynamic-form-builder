# Technical Note - Dynamic Form Builder

## Form Structure Updates

The application allows forms, sections, questions
and options to be configured at runtime.

Administrators can modify the form structure using
REST APIs without changing the application source code.
Role-based access control is not implemented.

The application supports soft deletion through active
and inactive flags instead of permanently removing records.

## Historical Submission Integrity

Whenever a user submits a form, the application stores
the answers along with a JSON snapshot of the form
structure at the time of submission.

The snapshot preserves the questions, sections,
options and configuration associated with that submission.

When the form structure changes, new submissions
receive an updated snapshot and form version.

Older submissions retain their original answers
and snapshots.

## Verification

Historical submission testing produced:

- Version 1: 3 questions
- Version 2: 4 questions
- Version 3: 7 questions

Older snapshots remained unchanged after new
questions were added.

## Limitations

Automatic calculation currently supports the
percentage formula using obtained and total marks.

The single-active-form rule is enforced at service level.
Concurrent creation has not been verified.

## Conclusion

This approach provides flexible form configuration
while preserving historical submission data.

Author: Shreshth Shaw

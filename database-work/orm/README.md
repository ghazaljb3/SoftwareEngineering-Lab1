# University course entity mappings

Selected Java/JPA entity classes from a collaborative Hibernate ORM lab. Their original relationships are preserved.

- Lecturer to Course: one-to-many.
- Course to Class: one-to-many.
- Student to Course: many-to-many through a join table.
- Entities use generated primary keys and explicit relationship mappings.

```mermaid
erDiagram
    LECTURER ||--o{ COURSE : teaches
    COURSE ||--o{ CLASS : schedules
    STUDENT }o--o{ COURSE : enrolls
```

The source excerpts demonstrate ORM mapping rather than the full original assignment. The Maven descriptor was simplified for this showcase, retaining the original library versions. With JDK 11 or newer and Maven, run `mvn compile` to build the excerpts. This is a source showcase, not a standalone application. The original database configuration, passwords, submission documents, JARs, and generated files are intentionally excluded.

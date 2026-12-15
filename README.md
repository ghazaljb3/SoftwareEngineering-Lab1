# Software Engineering Labs — Java & JavaFX

Selected coursework from the Software Engineering course at the University of Haifa. The repository follows the progression from Java fundamentals to a graphical, multithreaded application.

## Branches

| Lab | Branch | Topics |
| --- | --- | --- |
| 1 | `master` | Java classes, input validation, file I/O, sorting |
| 2 | [`Lab2`](../../tree/Lab2) | JavaFX, FXML, Maven, login interface |
| 3 | [`lab3`](../../tree/lab3) | Background threads, synchronized state, concurrent collections, account lockout and countdown, concurrency testing |

## Lab 3 — Multithreaded login exercise

The lab uses background tasks for login checks and a shared attempt tracker. It includes a concurrency test with 20 threads that checks the behavior at an educational lockout threshold of 10,000 failed attempts.

## Technology

Java, JavaFX, Maven, FXML, and Java concurrency utilities.

## Context

These are course exercises, not production authentication software. Use only fictional test accounts and never enter real credentials. Lab 3 was completed collaboratively as part of the course.

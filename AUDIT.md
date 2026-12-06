# Technical Audit — untitled (Social Media Platform, Java OOP + JDBC)

_Audit date: 2026-12-06 · Scope: Phase 3.5_

## Problems found
| # | Problem | Severity |
|---|---|---|
| 1 | **Database password hard-coded** in `db_connection_class.java` (public repo) | Critical |
| 2 | `connect()` returned `null` on failure, so the next line threw a `NullPointerException` (printed as a stack trace) | Medium |
| 3 | `scanner.nextInt()` crashed the whole program with `InputMismatchException` on any non-number | Medium |
| 4 | Empty usernames, emails and post contents accepted | Low |
| 5 | Update/delete always silent: no feedback when the ID or username does not exist | Low |
| 6 | Bubble sort compared already-sorted elements on every pass | Low |
| 7 | No database schema, no README; repository name "untitled" | Low |

## Fixes
* Credentials are read from `DB_URL` / `DB_USER` / `DB_PASSWORD`. `connect()` throws `SQLException`.
* Database errors are shown as one clear line ("Database error: …") instead of a stack trace.
* `readInt` / `readText` helpers re-ask on invalid or empty input. The menu can no longer crash.
* Update/delete report "Done." or "Nothing changed: no matching record."
* Bubble sort inner loop shortened by `i`.
* `db/schema.sql` (keys, `NOT NULL`, `UNIQUE` username, FK posts → users with cascade) and README added.

## Tests performed
* `javac src/*.java` compiles with no warnings (JDK 21).
* Scripted run: letters at both number prompts, an empty username, and a DB call without a
  driver. All are handled with a message and the menu continues. Before, this input crashed the program.

## Remaining limitations / action items
* ⚠️ The old password remains in **git history**: change it in PostgreSQL.
* Consider renaming the repository (e.g. `social-media-jdbc`). `SocialMediaOOP-a1` is the
  earlier assignment version of this project.
* Class names (`db_connection_class`, `UserDB_create`) do not follow Java naming conventions
  (`DbConnection`, `UserDao`). Left unchanged to keep the course submission recognisable.

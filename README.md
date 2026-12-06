# Social Media Platform (Java OOP + JDBC)

A console program for an OOP course. It shows:
* **Inheritance and polymorphism:** `User` and `Post` extend `SocialItem_PC` and override `display()`.
* **`equals` / `hashCode` / `toString`** overrides.
* **Arrays:** search, filter and bubble sort of posts by likes.
* **CRUD on PostgreSQL** through JDBC prepared statements: users and posts.

## Setup
1. Create the database and tables:
   ```bash
   createdb socialmedia_db
   psql -d socialmedia_db -f db/schema.sql
   ```
2. Set the connection (the password is never stored in the code):
   ```bash
   export DB_URL=jdbc:postgresql://localhost:5432/socialmedia_db
   export DB_USER=postgres
   export DB_PASSWORD=your_password
   ```
   In IntelliJ: Run → Edit Configurations → Environment variables.
3. Add the PostgreSQL JDBC driver to the classpath (IntelliJ: Project Structure → Libraries),
   then run `SocialMedia.main`.

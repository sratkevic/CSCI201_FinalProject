# CSCI201_FinalProject_2025

How to initialize the database:
1) Navigate to `src/sql`.
2) Run `schema.sql`
3) Run `initial_data.sql`
4) Run `data.sql`
5) Run `sample_reviews.sql`
6) Done!
7) Perform sanity checks if desired by running queries.

How to set up a database connection:
1) Perform the previous steps.
2) Navigate to `src/main/java`.
3) Make a copy of `db.properties.template` and rename to `db.properties`
4) Replace the ### marks with your URL, username, and password.
5) Done!
6) Perform a sanity check by running `DBTest.java`.
7) If it prompts to run on a server or run on a java application, select java application.
8) Console should output "Connection successful!" if working.

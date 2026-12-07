\# Day 19 — Relational Database Concepts and CRUD Operations



\## Objective



Understand relational database concepts, table relationships, normalization, and CRUD operations using MySQL.



\## Topics Covered



\### Relational Database Concepts

\- Tables, rows and columns

\- Primary keys and foreign keys

\- One-to-one relationships

\- One-to-many relationships

\- Many-to-many relationships

\- Database normalization: 1NF, 2NF and 3NF

\- When to use an RDBMS



\### CRUD Operations

\- CREATE DATABASE

\- CREATE TABLE

\- INSERT

\- SELECT

\- UPDATE

\- DELETE

\- WHERE

\- IN

\- BETWEEN

\- LIKE



\## Practical Implementation



Created an `employee\_crud\_day19` database with an `employees` table.



Implemented:

\- Employee record insertion

\- Retrieving all and selected columns

\- Filtering by department and salary

\- Searching with LIKE

\- Updating employee salary

\- Deleting an employee record

\- Sorting and limiting query results



\## Project Structure



```text

Daily Task/

└── Day-19/

&#x20;   ├── database/

&#x20;   │   └── employee\_crud.sql

&#x20;   ├── README.md

&#x20;   └── AI-USAGE.md

```



\## Execution



```sql

SOURCE employee\_crud.sql;



USE employee\_crud\_day19;



SELECT \* FROM employees;

```



\## Expected Result



\- 10 employee records inserted initially

\- 1 employee record updated

\- 1 employee record deleted

\- 9 employee records remaining



\## Learning Outcome



Understood relational database design, keys, relationships, normalization and practical SQL CRUD operations.


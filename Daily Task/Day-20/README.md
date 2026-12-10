\# Day 20 – SQL Joins, Aggregations, Views, Indexing \& Constraints



\## Objective

Practise SQL joins, aggregate functions, views, indexes, and database constraints using MySQL.



\## Topics Covered



\### 1. Joins

\- INNER JOIN

\- LEFT JOIN

\- RIGHT JOIN

\- FULL OUTER JOIN logic using LEFT JOIN + RIGHT JOIN + UNION (MySQL workaround)



\### 2. Aggregations

\- COUNT()

\- SUM()

\- AVG()

\- GROUP BY

\- HAVING

\- WHERE vs HAVING



\### 3. Views

\- CREATE VIEW

\- CREATE OR REPLACE VIEW

\- Querying views

\- DROP VIEW



\### 4. Indexing

\- Primary and unique indexes

\- Single-column indexes

\- Composite indexes

\- Full-text and spatial index awareness

\- SHOW INDEX

\- EXPLAIN



\### 5. Constraints

\- PRIMARY KEY

\- FOREIGN KEY

\- UNIQUE

\- NOT NULL

\- CHECK

\- DEFAULT

\- ON UPDATE CASCADE

\- ON DELETE CASCADE

\- ON DELETE SET NULL



\## Practical Database

Database: `company\_day20`



Tables:

\- departments

\- employees

\- department\_assets



View:

\- employee\_details



\## Execution



1\. Open MySQL.

2\. Navigate to the database folder in the MySQL client.

3\. Execute:



```sql

SOURCE company\_day20.sql;

```



4\. Verify:



```sql

USE company\_day20;

SELECT \* FROM employees;

SELECT \* FROM departments;

SELECT \* FROM employee\_details;

SHOW INDEX FROM employees;

```



\## Expected Results



\- 4 departments initially

\- 6 employees

\- 3 department assets

\- INNER JOIN: 5 rows

\- LEFT JOIN: 6 rows

\- RIGHT JOIN: 4 rows

\- FULL OUTER JOIN emulation: 7 rows

\- HAVING with employee count >= 2: IT and HR



\## Learning Outcome

Understood how relational tables are joined, grouped, filtered, indexed, and protected using database constraints.



\## Technology

MySQL 8.x


\# Assignment 5: SQL and Database



\## Student Course Management System



A MySQL database project demonstrating relational database design, primary and foreign keys, SQL queries, joins, aggregate functions, normalization, and transaction management.



\---



\## 1. Project Structure



\- `Assignment-5.sql` — Complete SQL script containing database creation, table definitions, sample data, queries, joins, reports, and transaction demonstrations.

\- `README.md` — Project documentation, schema, and explanations.

\- `screenshots/` — SQL execution results and transaction evidence.



\## 2. Database Design



Database name: `student\_course\_assignment5`



\### Student Table



Stores student details.



\- `student\_id` — Primary key

\- `student\_name` — Student name

\- `email` — Unique email address

\- `department` — Department

\- `age` — Student age



\### Course Table



Stores course details.



\- `course\_id` — Primary key

\- `course\_name` — Unique course name

\- `duration\_months` — Course duration

\- `fee` — Course fee



\### Enrollment Table



Connects students and courses.



\- `enrollment\_id` — Primary key

\- `student\_id` — Foreign key referencing Student

\- `course\_id` — Foreign key referencing Course

\- `enrollment\_date` — Enrollment date

\- `marks` — Student's marks for the course



\### Entity Relationship Diagram



```mermaid

erDiagram

&#x20;   STUDENT ||--o{ ENROLLMENT : has

&#x20;   COURSE ||--o{ ENROLLMENT : contains



&#x20;   STUDENT {

&#x20;       int student\_id PK

&#x20;       varchar student\_name

&#x20;       varchar email UK

&#x20;       varchar department

&#x20;       int age

&#x20;   }



&#x20;   COURSE {

&#x20;       int course\_id PK

&#x20;       varchar course\_name UK

&#x20;       int duration\_months

&#x20;       decimal fee

&#x20;   }



&#x20;   ENROLLMENT {

&#x20;       int enrollment\_id PK

&#x20;       int student\_id FK

&#x20;       int course\_id FK

&#x20;       date enrollment\_date

&#x20;       decimal marks

&#x20;   }

```



\## 3. Sample Data



Inserted:



\- 10 student records

\- 5 course records

\- 15 enrollment records



\## 4. SQL Concepts Implemented



\### SELECT Queries



\- `WHERE` — Filters students by department.

\- `IN` — Selects students from multiple departments.

\- `BETWEEN` — Filters students by age range.

\- `LIKE` — Searches student names using patterns.



\### Joins



\- `INNER JOIN` — Displays students who have enrolled in courses.

\- `LEFT JOIN` — Displays all students, including those without course enrollments.



\### Aggregate Functions



Used:



\- `COUNT()` — Counts enrollments.

\- `AVG()` — Calculates average marks.

\- `GROUP BY` — Groups results by course.

\- `HAVING` — Filters grouped results to show courses with at least two enrollments.



\## 5. Normalization



The database separates student, course, and enrollment information into three related tables.



\- First Normal Form (1NF): Each column contains atomic values, and each table has a primary key.

\- Second Normal Form (2NF): Non-key attributes depend on the complete primary key. The enrollment table uses its own primary key, and student/course details are stored in their respective tables.

\- Third Normal Form (3NF): Student and course details are stored separately to avoid unnecessary duplication and transitive dependencies.



This structure reduces data redundancy and improves consistency.



\## 6. Transaction Management



A separate test database named `transaction\_test\_db` demonstrates transaction behavior.



\### ROLLBACK



A temporary record is inserted inside a transaction and then rolled back. The record is not retained.



\### COMMIT



Another record is inserted inside a transaction and committed. The record remains permanently stored.



This demonstrates how transactions control whether database changes are saved or discarded.



\## 7. Expected Verification



| Table | Records |

|---|---:|

| Student | 10 |

| Course | 5 |

| Enrollment | 15 |



The course-wise report calculates the number of enrollments and average marks for each course. Courses with fewer than two enrollments are excluded by the HAVING condition.



\## 8. Technologies Used



\- MySQL 8.x

\- SQL

\- MySQL Workbench

\- Windows PowerShell



\## 9. Learning Outcomes



1\. Designed relational tables using primary and foreign keys.

2\. Inserted and retrieved data using SQL statements.

3\. Practiced filtering with WHERE, IN, BETWEEN, and LIKE.

4\. Understood INNER JOIN and LEFT JOIN.

5\. Used GROUP BY, HAVING, COUNT, and AVG for reporting.

6\. Practiced transaction management using COMMIT and ROLLBACK.

7\. Understood database normalization and referential integrity.



\## Conclusion



Successfully designed and implemented a Student Course Management Database using MySQL. Practiced relational database design, SQL querying, joins, aggregate reporting, normalization, and transaction management.


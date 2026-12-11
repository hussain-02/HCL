\# Assessment 2 – Question 2: Online Course Enrollment and Analytics Management System



\## Project Overview



This project implements an \*\*Online Course Enrollment and Analytics Management System\*\* using MySQL.



It manages student details, course information, enrollments, and payment transactions. SQL queries are used to retrieve, analyze, and report enrollment and payment information.



The complete implementation, including all 13 tasks, is provided in a single SQL script.



\## Technologies Used



\- Database: MySQL

\- Language: SQL

\- Recommended version: MySQL 8.0.16 or later

\- Tools: MySQL Workbench / MySQL Command Line Client



\## Project Structure



```text

Question 2 - SQL/

│

├── Assessment-2-Question-2.sql

└── README.md

```



\## Database Design



Database name: `OnlineCourseDB`



The project contains four tables:



| Table | Description |

|---|---|

| Students | Stores student details |

| Courses | Stores available course information |

| Enrollment | Stores student course enrollment records |

| Payments | Stores payment transaction details |



\### Relationships



\- One student can have multiple enrollments.

\- One course can have multiple enrollments.

\- Each enrollment is associated with a payment record.

\- Primary keys and foreign keys maintain referential integrity.



\## Tasks Implemented



| Task | Description |

|---|---|

| 01 | Create database and tables with constraints |

| 02 | Insert sample student, course, enrollment, and payment records |

| 03 | Retrieve students from the ECE department using WHERE |

| 04 | Filter courses using BETWEEN |

| 05 | Use INNER JOIN, GROUP BY, and HAVING to identify students enrolled in multiple courses |

| 06 | Use LEFT JOIN to display all students, including students without enrollments |

| 07 | Generate a course-wise enrollment report |

| 08 | Filter courses having more than three enrollments using HAVING |

| 09 | Calculate successful payment revenue using SUM |

| 10 | Create a student enrollment view |

| 11 | Create and verify an index; analyze query execution using EXPLAIN |

| 12 | Demonstrate COMMIT and ROLLBACK using transactions |

| 13 | Identify enrollments with missing or unsuccessful payments |



\## How to Execute



\### Method 1: MySQL Workbench



1\. Open MySQL Workbench.

2\. Connect to your MySQL server.

3\. Open `Assessment-2-Question-2.sql`.

4\. Execute the complete script.

5\. Review the result grids and output messages.



\### Method 2: MySQL Command Line



Open PowerShell and connect to MySQL:



```powershell

mysql -u root -p

```



After entering your password, execute:



```sql

SOURCE D:/clg/JFS-07-Bus-Ticket-Reservation-System/Coding Assessment/Assessment 2/Question 2 - SQL/Assessment-2-Question-2.sql;

```



\## Expected Verification Results



The sample dataset contains:



| Entity | Expected Records |

|---|---:|

| Students | 10 |

| Courses | 5 |

| Enrollments | 15 |

| Payments | 15 |



Additional expected results:



\- One student has no enrollment record.

\- Two courses have more than three enrollments.

\- Initial successful payment revenue: ₹137,000.

\- Successful payment revenue after the committed transaction: ₹137,500.

\- The rolled-back payment update does not persist.



\## Important Notes



\- Execute the script once on a fresh database to avoid duplicate primary-key and existing-table errors.

\- The `CHECK` constraints require MySQL 8.0.16 or later for enforcement.

\- The transaction section demonstrates both `COMMIT` and `ROLLBACK`.

\- The SQL script is organized using clearly numbered task headings for easy evaluation.



\## Conclusion



This project demonstrates practical SQL and relational database concepts, including DDL, DML, constraints, filtering, joins, aggregate functions, views, indexes, query optimization, and transaction management.



The complete solution is available in `Assessment-2-Question-2.sql`.




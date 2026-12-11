
/*
=====================================================================
HCL JFS - ASSESSMENT 2
QUESTION 2: SQL DATABASE APPLICATION DEVELOPMENT
=====================================================================

PROJECT TITLE:
Online Course Enrollment and Analytics Management System

DATABASE: MySQL 8.0
TOTAL MARKS: 50

STUDENT: Mohammed Hussain F

TASK LIST:
01. Create Database and Four Tables
02. Insert Sample Records
03. Retrieve Students Using WHERE
04. Retrieve Courses Using BETWEEN
05. INNER JOIN - Students Enrolled in Multiple Courses
06. LEFT JOIN - Display All Students
07. GROUP BY - Course-wise Enrollment Report
08. HAVING - Courses With More Than Three Enrollments
09. SUM - Total Successful Payment Revenue
10. Create VIEW
11. Create INDEX
12. Demonstrate COMMIT and ROLLBACK
13. Identify Enrollments With Incomplete Payments

=====================================================================
*/


/*
=====================================================================
TASK 01 - DATABASE AND TABLE CREATION
MARKS: 8
=====================================================================
*/

CREATE DATABASE IF NOT EXISTS course_enrollment_db;

USE course_enrollment_db;

-- 1. STUDENT TABLE

CREATE TABLE Student (

    student_id INT PRIMARY KEY,

    student_name VARCHAR(100) NOT NULL,

    department VARCHAR(50) NOT NULL,

    email VARCHAR(100) UNIQUE NOT NULL,

    admission_date DATE NOT NULL

);


-- 2. COURSE TABLE

CREATE TABLE Course (

    course_id INT PRIMARY KEY,

    course_name VARCHAR(100) NOT NULL,

    category VARCHAR(50) NOT NULL,

    course_fee DECIMAL(10,2) NOT NULL,

    CONSTRAINT chk_course_fee
    CHECK (course_fee >= 0)

);


-- 3. ENROLLMENT TABLE

CREATE TABLE Enrollment (

    enrollment_id INT PRIMARY KEY,

    student_id INT NOT NULL,

    course_id INT NOT NULL,

    enrollment_date DATE NOT NULL,

    status VARCHAR(20) NOT NULL,

    CONSTRAINT fk_enrollment_student
    FOREIGN KEY (student_id)
    REFERENCES Student(student_id),

    CONSTRAINT fk_enrollment_course
    FOREIGN KEY (course_id)
    REFERENCES Course(course_id),

    CONSTRAINT chk_enrollment_status
    CHECK (status IN ('ACTIVE', 'COMPLETED', 'CANCELLED')),

    CONSTRAINT uq_student_course
    UNIQUE (student_id, course_id)

);


-- 4. PAYMENT TABLE

CREATE TABLE Payment (

    payment_id INT PRIMARY KEY,

    enrollment_id INT NOT NULL,

    amount DECIMAL(10,2) NOT NULL,

    payment_date DATE NOT NULL,

    payment_status VARCHAR(20) NOT NULL,

    CONSTRAINT fk_payment_enrollment
    FOREIGN KEY (enrollment_id)
    REFERENCES Enrollment(enrollment_id),

    CONSTRAINT chk_payment_amount
    CHECK (amount >= 0),

    CONSTRAINT chk_payment_status
    CHECK (payment_status IN ('SUCCESS', 'PENDING', 'FAILED'))

);


-- VERIFY TABLE CREATION

SHOW TABLES;


/*
=====================================================================
TASK 02 - INSERT SAMPLE RECORDS
MARKS: 7

REQUIREMENTS:
10 STUDENTS
5 COURSES
15 ENROLLMENTS
15 PAYMENT RECORDS
=====================================================================
*/

-- INSERT 10 STUDENTS

INSERT INTO Student VALUES

(101, 'Arun Kumar', 'ECE', 'arun@gmail.com', '2024-06-10'),

(102, 'Rahul Sharma', 'CSE', 'rahul@gmail.com', '2024-06-11'),

(103, 'Priya S', 'ECE', 'priya@gmail.com', '2024-06-12'),

(104, 'Karthik R', 'EEE', 'karthik@gmail.com', '2024-06-13'),

(105, 'Divya M', 'CSE', 'divya@gmail.com', '2024-06-14'),

(106, 'Vijay K', 'MECH', 'vijay@gmail.com', '2024-06-15'),

(107, 'Sneha R', 'ECE', 'sneha@gmail.com', '2024-06-16'),

(108, 'Ajay P', 'EEE', 'ajay@gmail.com', '2024-06-17'),

(109, 'Meena S', 'CSE', 'meena@gmail.com', '2024-06-18'),

(110, 'Sanjay K', 'MECH', 'sanjay@gmail.com', '2024-06-19');


-- INSERT 5 COURSES

INSERT INTO Course VALUES

(201, 'Java Programming', 'Programming', 15000.00),

(202, 'Python Development', 'Programming', 12000.00),

(203, 'Database Management', 'Database', 8000.00),

(204, 'Web Development', 'Development', 18000.00),

(205, 'Cloud Computing', 'Cloud', 22000.00);


-- INSERT 15 ENROLLMENTS

-- Student 110 intentionally has no enrollment.
-- This helps demonstrate LEFT JOIN.

INSERT INTO Enrollment VALUES

(301, 101, 201, '2026-01-10', 'ACTIVE'),

(302, 102, 201, '2026-01-11', 'COMPLETED'),

(303, 103, 201, '2026-01-12', 'ACTIVE'),

(304, 104, 201, '2026-01-13', 'ACTIVE'),


(305, 101, 202, '2026-01-14', 'ACTIVE'),

(306, 105, 202, '2026-01-15', 'COMPLETED'),

(307, 106, 202, '2026-01-16', 'ACTIVE'),

(308, 107, 202, '2026-01-17', 'ACTIVE'),


(309, 102, 203, '2026-01-18', 'ACTIVE'),

(310, 108, 203, '2026-01-19', 'COMPLETED'),

(311, 109, 203, '2026-01-20', 'ACTIVE'),


(312, 103, 204, '2026-01-21', 'ACTIVE'),

(313, 105, 204, '2026-01-22', 'ACTIVE'),


(314, 107, 205, '2026-01-23', 'ACTIVE'),

(315, 109, 205, '2026-01-24', 'COMPLETED');


-- INSERT 15 PAYMENT RECORDS

INSERT INTO Payment VALUES

(401, 301, 15000.00, '2026-01-10', 'SUCCESS'),

(402, 302, 15000.00, '2026-01-11', 'SUCCESS'),

(403, 303, 15000.00, '2026-01-12', 'PENDING'),

(404, 304, 15000.00, '2026-01-13', 'SUCCESS'),


(405, 305, 12000.00, '2026-01-14', 'SUCCESS'),

(406, 306, 12000.00, '2026-01-15', 'SUCCESS'),

(407, 307, 12000.00, '2026-01-16', 'FAILED'),

(408, 308, 12000.00, '2026-01-17', 'SUCCESS'),


(409, 309, 8000.00, '2026-01-18', 'SUCCESS'),

(410, 310, 8000.00, '2026-01-19', 'SUCCESS'),

(411, 311, 8000.00, '2026-01-20', 'PENDING'),


(412, 312, 18000.00, '2026-01-21', 'SUCCESS'),

(413, 313, 18000.00, '2026-01-22', 'PENDING'),


(414, 314, 22000.00, '2026-01-23', 'FAILED'),

(415, 315, 22000.00, '2026-01-24', 'SUCCESS');


-- VERIFY INSERTED RECORDS

SELECT COUNT(*) AS total_students FROM Student;

SELECT COUNT(*) AS total_courses FROM Course;

SELECT COUNT(*) AS total_enrollments FROM Enrollment;

SELECT COUNT(*) AS total_payments FROM Payment;


/*
=====================================================================
TASK 03 - RETRIEVE STUDENTS USING WHERE
=====================================================================
*/

-- Retrieve ECE department students

SELECT *

FROM Student

WHERE department = 'ECE';


/*
=====================================================================
TASK 04 - RETRIEVE COURSES USING BETWEEN
=====================================================================
*/

-- Display courses with fees between 5000 and 20000

SELECT *

FROM Course

WHERE course_fee BETWEEN 5000 AND 20000;


/*
=====================================================================
TASK 05 - INNER JOIN
STUDENTS ENROLLED IN MULTIPLE COURSES
MARKS: 10 (JOINS AND SUBQUERIES SECTION)
=====================================================================
*/

SELECT

    s.student_id,

    s.student_name,

    COUNT(e.course_id) AS total_courses

FROM Student s

INNER JOIN Enrollment e

    ON s.student_id = e.student_id

GROUP BY

    s.student_id,

    s.student_name

HAVING COUNT(e.course_id) > 1;


/*
=====================================================================
TASK 06 - LEFT JOIN
DISPLAY ALL STUDENTS INCLUDING NON-ENROLLED STUDENTS
=====================================================================
*/

SELECT

    s.student_id,

    s.student_name,

    s.department,

    e.enrollment_id,

    e.enrollment_date,

    e.status

FROM Student s

LEFT JOIN Enrollment e

    ON s.student_id = e.student_id

ORDER BY s.student_id;


/*
=====================================================================
TASK 07 - GROUP BY
COURSE-WISE ENROLLMENT REPORT
MARKS: 8 (AGGREGATION AND GROUPING SECTION)
=====================================================================
*/

SELECT

    c.course_id,

    c.course_name,

    COUNT(e.enrollment_id) AS total_enrollments

FROM Course c

LEFT JOIN Enrollment e

    ON c.course_id = e.course_id

GROUP BY

    c.course_id,

    c.course_name

ORDER BY total_enrollments DESC;


/*
=====================================================================
TASK 08 - HAVING
COURSES HAVING MORE THAN THREE ENROLLMENTS
=====================================================================
*/

SELECT

    c.course_name,

    COUNT(e.enrollment_id) AS total_enrollments

FROM Course c

INNER JOIN Enrollment e

    ON c.course_id = e.course_id

GROUP BY

    c.course_id,

    c.course_name

HAVING COUNT(e.enrollment_id) > 3;


/*
=====================================================================
TASK 09 - SUM
TOTAL REVENUE FROM SUCCESSFUL PAYMENTS
=====================================================================
*/

SELECT

    SUM(amount) AS total_revenue

FROM Payment

WHERE payment_status = 'SUCCESS';


/*
=====================================================================
TASK 10 - CREATE VIEW
STUDENT NAME, COURSE NAME, ENROLLMENT DATE,
AND PAYMENT STATUS
MARKS: 7 (VIEWS, INDEXES AND CONSTRAINTS SECTION)
=====================================================================
*/

CREATE OR REPLACE VIEW Student_Enrollment_View AS

SELECT

    s.student_name,

    c.course_name,

    e.enrollment_date,

    COALESCE(p.payment_status, 'NOT PAID') AS payment_status

FROM Student s

INNER JOIN Enrollment e

    ON s.student_id = e.student_id

INNER JOIN Course c

    ON e.course_id = c.course_id

LEFT JOIN Payment p

    ON e.enrollment_id = p.enrollment_id;


-- DISPLAY VIEW

SELECT *

FROM Student_Enrollment_View;


/*
=====================================================================
TASK 11 - CREATE INDEX
IMPROVE STUDENT ENROLLMENT SEARCH PERFORMANCE
=====================================================================
*/

CREATE INDEX idx_enrollment_student_date

ON Enrollment(student_id, enrollment_date);


-- VERIFY INDEX

SHOW INDEX FROM Enrollment;


-- TEST INDEX USING EXPLAIN

EXPLAIN

SELECT *

FROM Enrollment

WHERE student_id = 101

ORDER BY enrollment_date;


/*
=====================================================================
TASK 12 - TRANSACTION MANAGEMENT
DEMONSTRATE COMMIT AND ROLLBACK
=====================================================================
*/

-- PART A: COMMIT

START TRANSACTION;

UPDATE Payment

SET amount = amount + 500

WHERE payment_id = 401;


-- VERIFY TEMPORARY CHANGE

SELECT *

FROM Payment

WHERE payment_id = 401;


-- PERMANENTLY SAVE CHANGE

COMMIT;


-- VERIFY COMMITTED CHANGE

SELECT *

FROM Payment

WHERE payment_id = 401;


-- PART B: ROLLBACK

START TRANSACTION;

UPDATE Payment

SET amount = amount + 1000

WHERE payment_id = 402;


-- VERIFY TEMPORARY CHANGE

SELECT *

FROM Payment

WHERE payment_id = 402;


-- CANCEL TRANSACTION

ROLLBACK;


-- VERIFY ORIGINAL VALUE RESTORED

SELECT *

FROM Payment

WHERE payment_id = 402;


/*
=====================================================================
TASK 13 - IDENTIFY STUDENTS WHO ENROLLED
BUT HAVE NOT COMPLETED PAYMENT
=====================================================================
*/

SELECT

    s.student_id,

    s.student_name,

    c.course_name,

    e.enrollment_id,

    e.status AS enrollment_status,

    p.payment_status,

    p.amount

FROM Student s

INNER JOIN Enrollment e

    ON s.student_id = e.student_id

INNER JOIN Course c

    ON e.course_id = c.course_id

LEFT JOIN Payment p

    ON e.enrollment_id = p.enrollment_id

WHERE

    p.payment_id IS NULL

    OR p.payment_status <> 'SUCCESS';


/*
=====================================================================
FINAL VERIFICATION
=====================================================================
*/

-- ALL TABLES

SHOW TABLES;


-- TOTAL STUDENTS

SELECT COUNT(*) AS total_students FROM Student;


-- TOTAL COURSES

SELECT COUNT(*) AS total_courses FROM Course;


-- TOTAL ENROLLMENTS

SELECT COUNT(*) AS total_enrollments FROM Enrollment;


-- TOTAL PAYMENTS

SELECT COUNT(*) AS total_payments FROM Payment;


-- PAYMENT STATUS SUMMARY

SELECT

    payment_status,

    COUNT(*) AS total_payments

FROM Payment

GROUP BY payment_status;


-- FINAL COURSE ENROLLMENT REPORT

SELECT

    c.course_name,

    COUNT(e.enrollment_id) AS total_enrollments

FROM Course c

LEFT JOIN Enrollment e

    ON c.course_id = e.course_id

GROUP BY c.course_id, c.course_name;


-- FINAL DATABASE VIEW

SELECT * FROM Student_Enrollment_View;


/*
=====================================================================
END OF HCL JFS ASSESSMENT 2 - QUESTION 2
TOTAL MARKS: 50
=====================================================================
*/

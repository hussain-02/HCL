
-- =========================================================
-- HCL JFS - DAY 19
-- Relational Database Concepts and CRUD Operations
-- Database: employee_crud_day19
-- MySQL
-- =========================================================

-- 1. CREATE DATABASE
CREATE DATABASE IF NOT EXISTS employee_crud_day19;

USE employee_crud_day19;

-- 2. CREATE TABLE
CREATE TABLE IF NOT EXISTS employees (
    employee_id INT PRIMARY KEY AUTO_INCREMENT,
    employee_name VARCHAR(100) NOT NULL,
    email VARCHAR(150) UNIQUE,
    department VARCHAR(50) NOT NULL,
    salary DECIMAL(10, 2),
    age INT,
    joining_date DATE
);

-- 3. INSERT RECORDS
INSERT INTO employees
(employee_name, email, department, salary, age, joining_date)
VALUES
('Arun Kumar', 'arun@example.com', 'IT', 45000, 23, '2025-01-10'),
('Bala Kumar', 'bala@example.com', 'HR', 35000, 25, '2024-06-15'),
('Charan Raj', 'charan@example.com', 'IT', 55000, 26, '2023-03-20'),
('Divya S', 'divya@example.com', 'Finance', 40000, 24, '2025-04-12'),
('Ezhil M', 'ezhil@example.com', 'IT', 60000, 28, '2022-08-01'),
('Farhan A', 'farhan@example.com', 'HR', 38000, 27, '2024-02-18'),
('Gokul R', 'gokul@example.com', 'Finance', 42000, 25, '2023-11-05'),
('Hari P', 'hari@example.com', 'IT', 50000, 24, '2024-09-09'),
('Irfan K', 'irfan@example.com', 'Sales', 32000, 22, '2025-02-01'),
('Jeeva T', 'jeeva@example.com', 'Sales', 36000, 26, '2023-07-14');

-- 4. READ: SELECT ALL RECORDS
SELECT * FROM employees;

-- 5. READ: SELECT SPECIFIC COLUMNS
SELECT employee_id, employee_name, department, salary
FROM employees;

-- 6. WHERE: FILTER BY ONE CONDITION
SELECT *
FROM employees
WHERE department = 'IT';

-- 7. WHERE: COMPARISON OPERATORS
SELECT *
FROM employees
WHERE salary > 40000;

-- 8. IN: MATCH ANY VALUE FROM A LIST
SELECT *
FROM employees
WHERE department IN ('IT', 'Finance');

-- 9. BETWEEN: FILTER A RANGE (INCLUSIVE)
SELECT *
FROM employees
WHERE salary BETWEEN 35000 AND 50000;

-- 10. LIKE: PATTERN MATCHING
-- Names starting with A
SELECT *
FROM employees
WHERE employee_name LIKE 'A%';

-- Names ending with a
SELECT *
FROM employees
WHERE employee_name LIKE '%a';

-- Names containing "ar"
SELECT *
FROM employees
WHERE employee_name LIKE '%ar%';

-- 11. UPDATE: MODIFY A RECORD
UPDATE employees
SET salary = 48000
WHERE employee_id = 1;

-- Verify update
SELECT * FROM employees
WHERE employee_id = 1;

-- 12. DELETE: REMOVE A RECORD
DELETE FROM employees
WHERE employee_id = 10;

-- Verify deletion
SELECT * FROM employees
WHERE employee_id = 10;

-- 13. COMBINING CONDITIONS
SELECT *
FROM employees
WHERE department = 'IT'
AND salary >= 50000;

-- 14. ORDERING RESULTS
SELECT *
FROM employees
ORDER BY salary DESC;

-- 15. LIMITING RESULTS
SELECT *
FROM employees
ORDER BY salary DESC
LIMIT 3;

-- 16. VERIFY FINAL RECORDS
SELECT COUNT(*) AS total_employees
FROM employees;

SELECT * FROM employees;

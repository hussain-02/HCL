
-- ==========================================================
-- HCL JFS - DAY 20
-- Joins, Aggregations, Views, Indexing and Constraints
-- Database: company_day20
-- ==========================================================

CREATE DATABASE IF NOT EXISTS company_day20;
USE company_day20;

-- ----------------------------------------------------------
-- 1. DEPARTMENTS TABLE
-- ----------------------------------------------------------

CREATE TABLE IF NOT EXISTS departments (
    department_id INT PRIMARY KEY,
    department_name VARCHAR(50) NOT NULL UNIQUE,
    location VARCHAR(50) NOT NULL
);

-- ----------------------------------------------------------
-- 2. EMPLOYEES TABLE
-- ----------------------------------------------------------

CREATE TABLE IF NOT EXISTS employees (
    employee_id INT PRIMARY KEY,
    employee_name VARCHAR(100) NOT NULL,
    email VARCHAR(100) NOT NULL UNIQUE,
    department_id INT,
    salary DECIMAL(10,2) NOT NULL CHECK (salary > 0),

    CONSTRAINT fk_employee_department
        FOREIGN KEY (department_id)
        REFERENCES departments(department_id)
        ON UPDATE CASCADE
        ON DELETE SET NULL,

    INDEX idx_employee_department (department_id),
    INDEX idx_department_salary (department_id, salary)
);

-- ----------------------------------------------------------
-- 3. DEPARTMENT ASSETS TABLE
-- Demonstrates ON DELETE CASCADE safely
-- ----------------------------------------------------------

CREATE TABLE IF NOT EXISTS department_assets (
    asset_id INT PRIMARY KEY,
    asset_name VARCHAR(100) NOT NULL,
    department_id INT NOT NULL,

    CONSTRAINT fk_asset_department
        FOREIGN KEY (department_id)
        REFERENCES departments(department_id)
        ON UPDATE CASCADE
        ON DELETE CASCADE
);

-- ----------------------------------------------------------
-- 4. INSERT DEPARTMENTS
-- ----------------------------------------------------------

INSERT INTO departments
    (department_id, department_name, location)
VALUES
    (1, 'IT', 'Chennai'),
    (2, 'HR', 'Coimbatore'),
    (3, 'Finance', 'Bangalore'),
    (4, 'Marketing', 'Chennai')
ON DUPLICATE KEY UPDATE
    department_name = VALUES(department_name),
    location = VALUES(location);

-- ----------------------------------------------------------
-- 5. INSERT EMPLOYEES
-- ----------------------------------------------------------

INSERT INTO employees
    (employee_id, employee_name, email, department_id, salary)
VALUES
    (101, 'Arun', 'arun@company.com', 1, 45000),
    (102, 'Bala', 'bala@company.com', 1, 55000),
    (103, 'Charan', 'charan@company.com', 2, 30000),
    (104, 'David', 'david@company.com', 3, 60000),
    (105, 'Ezhil', 'ezhil@company.com', NULL, 25000),
    (106, 'Farhan', 'farhan@company.com', 2, 40000)
ON DUPLICATE KEY UPDATE
    employee_name = VALUES(employee_name),
    email = VALUES(email),
    department_id = VALUES(department_id),
    salary = VALUES(salary);

-- ----------------------------------------------------------
-- 6. INSERT DEPARTMENT ASSETS
-- ----------------------------------------------------------

INSERT INTO department_assets
    (asset_id, asset_name, department_id)
VALUES
    (1, 'Development Laptop', 1),
    (2, 'HR Desktop', 2),
    (3, 'Finance Server', 3)
ON DUPLICATE KEY UPDATE
    asset_name = VALUES(asset_name),
    department_id = VALUES(department_id);

-- ----------------------------------------------------------
-- 7. INNER JOIN
-- Only matching employees and departments
-- ----------------------------------------------------------

SELECT
    e.employee_id,
    e.employee_name,
    d.department_name
FROM employees e
INNER JOIN departments d
    ON e.department_id = d.department_id;

-- ----------------------------------------------------------
-- 8. LEFT JOIN
-- All employees, even without a department
-- ----------------------------------------------------------

SELECT
    e.employee_name,
    d.department_name
FROM employees e
LEFT JOIN departments d
    ON e.department_id = d.department_id;

-- ----------------------------------------------------------
-- 9. RIGHT JOIN
-- All departments, even without employees
-- ----------------------------------------------------------

SELECT
    e.employee_name,
    d.department_name
FROM employees e
RIGHT JOIN departments d
    ON e.department_id = d.department_id;

-- ----------------------------------------------------------
-- 10. FULL OUTER JOIN EMULATION FOR MYSQL
-- ----------------------------------------------------------

SELECT
    e.employee_name,
    d.department_name
FROM employees e
LEFT JOIN departments d
    ON e.department_id = d.department_id

UNION

SELECT
    e.employee_name,
    d.department_name
FROM employees e
RIGHT JOIN departments d
    ON e.department_id = d.department_id;

-- ----------------------------------------------------------
-- 11. COUNT, SUM AND AVG
-- ----------------------------------------------------------

SELECT COUNT(*) AS total_employees
FROM employees;

SELECT SUM(salary) AS total_salary
FROM employees;

SELECT AVG(salary) AS average_salary
FROM employees;

-- ----------------------------------------------------------
-- 12. GROUP BY
-- Department-wise employee statistics
-- ----------------------------------------------------------

SELECT
    d.department_name,
    COUNT(e.employee_id) AS employee_count,
    SUM(e.salary) AS total_salary,
    AVG(e.salary) AS average_salary
FROM departments d
LEFT JOIN employees e
    ON d.department_id = e.department_id
GROUP BY d.department_id, d.department_name;

-- ----------------------------------------------------------
-- 13. HAVING
-- Departments with at least two employees
-- ----------------------------------------------------------

SELECT
    d.department_name,
    COUNT(e.employee_id) AS employee_count
FROM departments d
INNER JOIN employees e
    ON d.department_id = e.department_id
GROUP BY d.department_id, d.department_name
HAVING COUNT(e.employee_id) >= 2;

-- ----------------------------------------------------------
-- 14. WHERE + GROUP BY + HAVING
-- ----------------------------------------------------------

SELECT
    d.department_name,
    AVG(e.salary) AS average_salary
FROM departments d
INNER JOIN employees e
    ON d.department_id = e.department_id
WHERE e.salary >= 30000
GROUP BY d.department_id, d.department_name
HAVING AVG(e.salary) > 40000;

-- ----------------------------------------------------------
-- 15. CREATE A VIEW
-- ----------------------------------------------------------

CREATE OR REPLACE VIEW employee_details AS
SELECT
    e.employee_id,
    e.employee_name,
    e.email,
    d.department_name,
    e.salary
FROM employees e
LEFT JOIN departments d
    ON e.department_id = d.department_id;

-- Query the view
SELECT * FROM employee_details;

-- Query selected columns from the view
SELECT employee_name, department_name
FROM employee_details
WHERE salary > 40000;

-- ----------------------------------------------------------
-- 16. INDEX INSPECTION
-- ----------------------------------------------------------

SHOW INDEX FROM employees;

-- ----------------------------------------------------------
-- 17. EXPLAIN QUERY PLAN
-- ----------------------------------------------------------

EXPLAIN
SELECT *
FROM employees
WHERE department_id = 1;

-- ----------------------------------------------------------
-- 18. CHECK CONSTRAINT TEST
-- Run separately to observe the expected error.
-- ----------------------------------------------------------

-- INSERT INTO employees
-- VALUES (107, 'Test User', 'test@company.com', 1, -5000);

-- ----------------------------------------------------------
-- 19. UNIQUE CONSTRAINT TEST
-- Run separately to observe the expected error.
-- ----------------------------------------------------------

-- INSERT INTO employees
-- VALUES (108, 'Duplicate Email', 'arun@company.com', 1, 30000);

-- ----------------------------------------------------------
-- 20. CASCADE TEST
-- Run only after understanding the effect.
-- This deletes department 4 and any assets belonging to it.
-- Employees in that department would have department_id
-- set to NULL because their FK uses ON DELETE SET NULL.
-- ----------------------------------------------------------

-- DELETE FROM departments WHERE department_id = 4;
-- SELECT * FROM department_assets;
-- SELECT * FROM employees;

-- ----------------------------------------------------------
-- 21. FINAL VERIFICATION
-- ----------------------------------------------------------

SELECT * FROM departments;
SELECT * FROM employees;
SELECT * FROM department_assets;
SELECT * FROM employee_details;

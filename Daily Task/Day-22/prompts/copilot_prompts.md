\# Day 22 – GitHub Copilot SQL Prompts



\## Database Context



Database: `company\_day20`



Tables:

\- `departments(department\_id, department\_name)`

\- `employees(employee\_id, employee\_name, salary, department\_id)`

\- `department\_assets(asset\_id, asset\_name, department\_id)`



Relationships:

\- `employees.department\_id` references `departments.department\_id`.

\- `department\_assets.department\_id` references `departments.department\_id`.



\## Prompt 1 – INNER JOIN



Generate a MySQL INNER JOIN to display employee ID, employee name, salary and department name. Use table aliases, avoid SELECT \*, and explain the join condition.



\## Prompt 2 – LEFT JOIN



Generate a MySQL LEFT JOIN to display all departments, including departments without employees. Explain why LEFT JOIN is appropriate.



\## Prompt 3 – Aggregation



Generate a MySQL query using LEFT JOIN, GROUP BY, COUNT, SUM and AVG to display department name, employee count, total salary and average salary. Include departments without employees. Explain COUNT(\*) versus COUNT(employee\_id).



\## Prompt 4 – HAVING



Generate a MySQL query to find departments with more than one employee. Use GROUP BY and HAVING. Explain WHERE versus HAVING.



\## Prompt 5 – Query Review



Review an AI-generated SQL query for:

\- Incorrect join conditions.

\- Missing departments.

\- Duplicate rows.

\- Incorrect aggregation.

\- NULL handling.

\- Missing GROUP BY columns.



Do not assume the query is correct simply because it executes successfully.



\## Prompt 6 – Optimization and correctness



Review the query for unnecessary joins and possible row multiplication. Suggest a correct approach using pre-aggregation if multiple one-to-many relationships are involved.


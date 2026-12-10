\# Day 21 – SQL Transactions, ACID \& Isolation Levels



\## Objective

Understand database transactions and practise COMMIT, ROLLBACK, ACID properties, SAVEPOINT, and transaction isolation levels.



\## Official HCL JFS Topics



\- Transactions

\- COMMIT

\- ROLLBACK

\- ACID properties

\- Isolation levels awareness



\## Concepts Covered



\### 1. Transactions

A transaction is a group of database operations treated as one logical unit.



\### 2. Transaction Commands

\- START TRANSACTION

\- COMMIT

\- ROLLBACK

\- SAVEPOINT

\- ROLLBACK TO SAVEPOINT



\### 3. ACID Properties

\- Atomicity

\- Consistency

\- Isolation

\- Durability



\### 4. Isolation Levels

\- READ UNCOMMITTED

\- READ COMMITTED

\- REPEATABLE READ

\- SERIALIZABLE



\### 5. Concurrency Problems

\- Dirty read

\- Non-repeatable read

\- Phantom read



\## Practical Database



Database: `bank\_transactions\_day21`



Table:

\- bank\_accounts



Sample accounts:

\- Arun – Account 101

\- Bala – Account 102



\## Practical Exercises



1\. Transfer money between two accounts.

2\. Commit a successful transaction.

3\. Roll back an uncommitted transaction.

4\. Demonstrate SAVEPOINT.

5\. Inspect the transaction isolation level.

6\. Compare READ COMMITTED and REPEATABLE READ using two sessions.



\## Execution



Connect to MySQL:



```sql

SOURCE bank\_transactions.sql;

```



Verify:



```sql

USE bank\_transactions\_day21;



SELECT \* FROM bank\_accounts;

SELECT @@transaction\_isolation;

```



\## Expected Final Balances



| Account | Balance |

|---|---:|

| Arun | 800 |

| Bala | 700 |



\## Learning Outcomes



\- Understood transaction processing.

\- Practised COMMIT and ROLLBACK.

\- Understood ACID properties.

\- Understood standard isolation levels.

\- Observed concurrent transaction behavior using two MySQL sessions.



\## Technology

MySQL 8.x with InnoDB.


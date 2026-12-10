
-- ==========================================================
-- HCL JFS DAY 21
-- TRANSACTIONS, COMMIT, ROLLBACK AND ACID
-- Database: bank_transactions_day21
-- Engine: InnoDB
-- ==========================================================

CREATE DATABASE IF NOT EXISTS bank_transactions_day21;
USE bank_transactions_day21;

-- ----------------------------------------------------------
-- 1. CREATE BANK ACCOUNTS TABLE
-- ----------------------------------------------------------

CREATE TABLE IF NOT EXISTS bank_accounts (
    account_id INT PRIMARY KEY,
    account_holder VARCHAR(100) NOT NULL,
    balance DECIMAL(12,2) NOT NULL CHECK (balance >= 0)
) ENGINE = InnoDB;

-- ----------------------------------------------------------
-- 2. INSERT SAMPLE ACCOUNTS
-- These upserts reset the demo balances to initial values.
-- Re-running this script resets the exercise data.
-- ----------------------------------------------------------

INSERT INTO bank_accounts
    (account_id, account_holder, balance)
VALUES
    (101, 'Arun', 1000.00),
    (102, 'Bala', 500.00)
ON DUPLICATE KEY UPDATE
    account_holder = VALUES(account_holder),
    balance = VALUES(balance);

-- Check initial balances
SELECT * FROM bank_accounts;

-- ----------------------------------------------------------
-- 3. SUCCESSFUL TRANSACTION
-- Transfer 200 from Arun to Bala
-- ----------------------------------------------------------

START TRANSACTION;

UPDATE bank_accounts
SET balance = balance - 200
WHERE account_id = 101
  AND balance >= 200;

UPDATE bank_accounts
SET balance = balance + 200
WHERE account_id = 102;

-- Check changes before committing
SELECT * FROM bank_accounts;

COMMIT;

-- Verify committed balances
SELECT * FROM bank_accounts;

-- Expected:
-- Arun = 800
-- Bala = 700

-- ----------------------------------------------------------
-- 4. ROLLBACK DEMONSTRATION
-- Simulate another transfer, then cancel it.
-- ----------------------------------------------------------

START TRANSACTION;

UPDATE bank_accounts
SET balance = balance - 500
WHERE account_id = 101
  AND balance >= 500;

UPDATE bank_accounts
SET balance = balance + 500
WHERE account_id = 102;

-- Temporary values before rollback
SELECT * FROM bank_accounts;

ROLLBACK;

-- Balances return to committed values
SELECT * FROM bank_accounts;

-- Expected:
-- Arun = 800
-- Bala = 700

-- ----------------------------------------------------------
-- 5. SAVEPOINT DEMONSTRATION
-- Partial rollback example only.
-- Not a valid bank transfer.
-- ----------------------------------------------------------

START TRANSACTION;

UPDATE bank_accounts
SET balance = balance - 50
WHERE account_id = 101;

SAVEPOINT after_first_update;

UPDATE bank_accounts
SET balance = balance + 50
WHERE account_id = 102;

-- Undo only the second update
ROLLBACK TO SAVEPOINT after_first_update;

-- The first update still exists
SELECT * FROM bank_accounts;

-- Undo the remaining transaction as well
ROLLBACK;

SELECT * FROM bank_accounts;

-- Expected final balances:
-- Arun = 800
-- Bala = 700

-- ----------------------------------------------------------
-- 6. INSPECT TRANSACTION ISOLATION LEVEL
-- ----------------------------------------------------------

SELECT @@transaction_isolation;

-- Set session-level isolation for this connection
SET SESSION TRANSACTION ISOLATION LEVEL READ COMMITTED;

SELECT @@transaction_isolation;

-- You can also test:
-- SET SESSION TRANSACTION ISOLATION LEVEL READ UNCOMMITTED;
-- SET SESSION TRANSACTION ISOLATION LEVEL REPEATABLE READ;
-- SET SESSION TRANSACTION ISOLATION LEVEL SERIALIZABLE;

-- ----------------------------------------------------------
-- 7. FINAL VERIFICATION
-- ----------------------------------------------------------

SELECT
    account_id,
    account_holder,
    balance
FROM bank_accounts
ORDER BY account_id;

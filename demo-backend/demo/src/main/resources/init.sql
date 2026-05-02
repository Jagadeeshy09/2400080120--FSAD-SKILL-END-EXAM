-- ===============================
-- Run this SQL in MySQL Workbench
-- or MySQL command line FIRST
-- ===============================

-- Step 1: Create the database
CREATE DATABASE IF NOT EXISTS demo_db;

-- Step 2: Use the database
USE demo_db;

-- Step 3: (Optional) Table is auto-created by Hibernate
-- But you can manually create it too:
CREATE TABLE IF NOT EXISTS records (
    id     BIGINT AUTO_INCREMENT PRIMARY KEY,
    name   VARCHAR(255) NOT NULL,
    status VARCHAR(100) NOT NULL,
    date   DATE         NOT NULL
);

-- Step 4: Insert sample data (optional)
INSERT INTO records (name, status, date) VALUES ('Alice',   'Active',   '2024-01-10');
INSERT INTO records (name, status, date) VALUES ('Bob',     'Inactive', '2024-02-15');
INSERT INTO records (name, status, date) VALUES ('Charlie', 'Pending',  '2024-03-20');

-- Verify
SELECT * FROM records;

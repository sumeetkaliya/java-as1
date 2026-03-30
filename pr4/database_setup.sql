-- Database Setup Script for MySQL
-- Run this script before running the application

CREATE DATABASE IF NOT EXISTS customerdb;
USE customerdb;

-- The table and stored procedure will be created automatically by the application
-- But you can run this manually if needed:

CREATE TABLE IF NOT EXISTS customers (
    id INT PRIMARY KEY AUTO_INCREMENT,
    name VARCHAR(100),
    home_address VARCHAR(200),
    home_phone VARCHAR(20),
    business_address VARCHAR(200),
    business_phone VARCHAR(20),
    fax VARCHAR(20),
    cellular VARCHAR(20),
    pager VARCHAR(20),
    marital_status VARCHAR(20),
    no_of_children INT,
    annual_income DOUBLE,
    photograph LONGBLOB
);

DELIMITER //
CREATE PROCEDURE GetAvgMarriedIncome()
BEGIN
    SELECT AVG(annual_income) as avg_income 
    FROM customers 
    WHERE marital_status = 'Married';
END //
DELIMITER ;

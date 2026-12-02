CREATE DATABASE IF NOT EXISTS product_management_db;
USE product_management_db;
CREATE TABLE IF NOT EXISTS Products (
 ProductID INT PRIMARY KEY AUTO_INCREMENT,
 ProductName VARCHAR(100) NOT NULL,
 Category VARCHAR(50) NOT NULL,
 Price DECIMAL(10,2) NOT NULL,
 Quantity INT NOT NULL
);
-- Optional sample data (run only once if the table is empty)
INSERT INTO Products (ProductName, Category, Price, Quantity)
SELECT 'Wireless Mouse','Electronics',599.00,25
WHERE NOT EXISTS (SELECT 1 FROM Products);
INSERT INTO Products (ProductName, Category, Price, Quantity)
SELECT 'Notebook','Stationery',65.00,3
WHERE NOT EXISTS (SELECT 1 FROM Products WHERE ProductName='Notebook');
INSERT INTO Products (ProductName, Category, Price, Quantity)
SELECT 'Water Bottle','Accessories',249.00,12
WHERE NOT EXISTS (SELECT 1 FROM Products WHERE ProductName='Water Bottle');

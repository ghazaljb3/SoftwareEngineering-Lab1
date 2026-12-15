-- Customers with orders: DISTINCT and INNER JOIN
SELECT DISTINCT CustomerName
FROM Customers
INNER JOIN Orders
ON Customers.CustomerID=Orders.CustomerID;

-- Order quantity per customer: aggregation and sorting
SELECT c.CustomerName,SUM(o.Quantity) AS TotalQuantity
FROM Customers c
INNER JOIN Orders o
ON c.CustomerID=o.CustomerID
GROUP BY c.CustomerID,c.CustomerName
ORDER BY TotalQuantity DESC;

-- Cities across both tables: UNION and correlated subqueries
SELECT city_list.City,
(SELECT COUNT(*)
FROM Customers c
WHERE c.City = city_list.City) AS CustomerCount,
(SELECT COUNT(*)
FROM Suppliers s
WHERE s.City = city_list.City) AS SupplierCount
FROM (
SELECT City FROM Customers
UNION
SELECT City FROM Suppliers
) AS city_list
ORDER BY city_list.City ASC;

-- Repeat purchases: GROUP BY and HAVING
SELECT DISTINCT c.CustomerName
FROM Customers c
INNER JOIN Orders o
ON c.CustomerID=o.CustomerID
GROUP BY c.CustomerID,c.CustomerName,o.ProductID
HAVING COUNT(o.OrderID)>=2;

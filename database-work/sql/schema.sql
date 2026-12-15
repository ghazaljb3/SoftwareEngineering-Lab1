-- Small synthetic demo schema. No original course data.
CREATE TABLE Suppliers (
    SupplierID INT PRIMARY KEY,
    SupplierName VARCHAR(50) NOT NULL,
    City VARCHAR(50) NOT NULL
);
CREATE TABLE Customers (
    CustomerID INT PRIMARY KEY,
    CustomerName VARCHAR(50) NOT NULL,
    City VARCHAR(50) NOT NULL
);
CREATE TABLE Products (
    ProductID INT PRIMARY KEY,
    ProductName VARCHAR(50) NOT NULL,
    Price INT NOT NULL,
    StockQuantity INT NOT NULL,
    SupplierID INT NOT NULL,
    FOREIGN KEY (SupplierID) REFERENCES Suppliers(SupplierID)
);
CREATE TABLE Orders (
    OrderID INT PRIMARY KEY,
    CustomerID INT NOT NULL,
    ProductID INT NOT NULL,
    OrderDate DATE NOT NULL,
    Quantity INT NOT NULL,
    FOREIGN KEY (CustomerID) REFERENCES Customers(CustomerID),
    FOREIGN KEY (ProductID) REFERENCES Products(ProductID)
);

INSERT INTO Suppliers VALUES
    (1, 'Supplier A', 'City North'), (2, 'Supplier B', 'City South');
INSERT INTO Customers VALUES
    (1, 'Customer A', 'City North'), (2, 'Customer B', 'City West'),
    (3, 'Customer C', 'City South');
INSERT INTO Products VALUES
    (1, 'Notebook', 12, 30, 1), (2, 'Cable', 20, 15, 2);
INSERT INTO Orders VALUES
    (1, 1, 1, '2026-01-01', 3), (2, 1, 1, '2026-01-02', 2),
    (3, 2, 2, '2026-01-03', 4);

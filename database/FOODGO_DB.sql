/*
  FOODGO_DB - SQL Server
  Chay file nay trong SSMS bang tai khoan co quyen tao database.
  Tai khoan Admin mau: admin / Admin@123 (doi mat khau sau khi dang nhap).
*/
IF DB_ID(N'FOODGO_DB') IS NULL
    CREATE DATABASE FOODGO_DB;
GO
USE FOODGO_DB;
GO

IF OBJECT_ID('dbo.OrderDetails','U') IS NOT NULL DROP TABLE dbo.OrderDetails;
IF OBJECT_ID('dbo.Orders','U') IS NOT NULL DROP TABLE dbo.Orders;
IF OBJECT_ID('dbo.CartItems','U') IS NOT NULL DROP TABLE dbo.CartItems;
IF OBJECT_ID('dbo.Products','U') IS NOT NULL DROP TABLE dbo.Products;
IF OBJECT_ID('dbo.Categories','U') IS NOT NULL DROP TABLE dbo.Categories;
IF OBJECT_ID('dbo.Users','U') IS NOT NULL DROP TABLE dbo.Users;
GO

CREATE TABLE Users(
 UserID INT IDENTITY(1,1) PRIMARY KEY,
 Username NVARCHAR(50) NOT NULL UNIQUE,
 PasswordHash NVARCHAR(300) NOT NULL,
 FullName NVARCHAR(100) NULL,
 Email NVARCHAR(150) NULL,
 Role VARCHAR(20) NOT NULL CONSTRAINT DF_Users_Role DEFAULT 'CUSTOMER',
 IsActive BIT NOT NULL CONSTRAINT DF_Users_Active DEFAULT 1,
 CreatedAt DATETIME2 NOT NULL CONSTRAINT DF_Users_Created DEFAULT SYSDATETIME(),
 CONSTRAINT CK_Users_Role CHECK(Role IN ('ADMIN','CUSTOMER'))
);
CREATE TABLE Categories(
 CategoryID INT IDENTITY(1,1) PRIMARY KEY,
 CategoryName NVARCHAR(100) NOT NULL,
 IsActive BIT NOT NULL DEFAULT 1
);
CREATE TABLE Products(
 ProductID INT IDENTITY(1,1) PRIMARY KEY,
 CategoryID INT NOT NULL,
 ProductName NVARCHAR(150) NOT NULL,
 Description NVARCHAR(500) NULL,
 Price DECIMAL(12,2) NOT NULL,
 Stock INT NOT NULL DEFAULT 0,
 ImageURL NVARCHAR(500) NULL,
 IsActive BIT NOT NULL DEFAULT 1,
 CreatedAt DATETIME2 NOT NULL DEFAULT SYSDATETIME(),
 CONSTRAINT FK_Products_Categories FOREIGN KEY(CategoryID) REFERENCES Categories(CategoryID),
 CONSTRAINT CK_Products_Price CHECK(Price>=0),
 CONSTRAINT CK_Products_Stock CHECK(Stock>=0)
);
CREATE TABLE Orders(
 OrderID INT IDENTITY(1,1) PRIMARY KEY,
 CustomerName NVARCHAR(100) NOT NULL,
 Phone NVARCHAR(20) NOT NULL,
 DeliveryAddress NVARCHAR(300) NOT NULL,
 Note NVARCHAR(500) NULL,
 TotalAmount DECIMAL(12,2) NOT NULL,
 Status VARCHAR(20) NOT NULL DEFAULT 'PENDING',
 CreatedAt DATETIME2 NOT NULL DEFAULT SYSDATETIME(),
 CONSTRAINT CK_Orders_Status CHECK(Status IN ('PENDING','CONFIRMED','DELIVERING','COMPLETED','CANCELLED'))
);
CREATE TABLE OrderDetails(
 OrderDetailID INT IDENTITY(1,1) PRIMARY KEY,
 OrderID INT NOT NULL,
 ProductID INT NOT NULL,
 Quantity INT NOT NULL,
 UnitPrice DECIMAL(12,2) NOT NULL,
 CONSTRAINT FK_OrderDetails_Orders FOREIGN KEY(OrderID) REFERENCES Orders(OrderID),
 CONSTRAINT FK_OrderDetails_Products FOREIGN KEY(ProductID) REFERENCES Products(ProductID),
 CONSTRAINT CK_OrderDetails_Qty CHECK(Quantity>0),
 CONSTRAINT CK_OrderDetails_Price CHECK(UnitPrice>=0)
);
CREATE TABLE CartItems(
 CartItemID INT IDENTITY(1,1) PRIMARY KEY,
 UserID INT NOT NULL,
 ProductID INT NOT NULL,
 Quantity INT NOT NULL,
 CONSTRAINT FK_CartItems_Users FOREIGN KEY(UserID) REFERENCES Users(UserID),
 CONSTRAINT FK_CartItems_Products FOREIGN KEY(ProductID) REFERENCES Products(ProductID),
 CONSTRAINT CK_CartItems_Qty CHECK(Quantity>0),
 CONSTRAINT UQ_CartItems_User_Product UNIQUE(UserID,ProductID)
);
GO

INSERT INTO Users(Username,PasswordHash,FullName,Role)
VALUES(N'admin',N'ABEiM0RVZneImaq7zN3u/w==:pjHcpvaFOmL5VCnTT7YK/4R6TLJ21vl5l3A/vsPn2xk=',N'Quản trị FOODGO','ADMIN');

INSERT INTO Categories(CategoryName) VALUES
(N'Burger'),(N'Pizza'),(N'Món ăn Việt'),(N'Đồ uống'),(N'Mì và cơm');

INSERT INTO Products(CategoryID,ProductName,Description,Price,Stock,ImageURL) VALUES
(1,N'Hamburger bò phô mai',N'Bò nướng, phô mai cheddar và rau tươi.',45000,50,N'https://images.unsplash.com/photo-1568901346375-23c9450c58cd?w=700'),
(1,N'Burger gà giòn',N'Gà chiên giòn cùng sốt đặc biệt.',39000,40,N'https://images.unsplash.com/photo-1606755962773-d324e0a13086?w=700'),
(2,N'Pizza phô mai',N'Pizza phô mai kéo sợi thơm ngon.',89000,30,N'https://images.unsplash.com/photo-1513104890138-7c749659a591?w=700'),
(2,N'Pizza xúc xích',N'Pizza xúc xích và sốt cà chua.',99000,25,N'https://images.unsplash.com/photo-1571407970349-bc81e7e96d47?w=700'),
(3,N'Gà rán giòn',N'Gà rán vàng giòn, dùng kèm tương ớt.',55000,35,N'https://images.unsplash.com/photo-1626082927389-6cd097cdc6ec?w=700'),
(4,N'Trà đào cam sả',N'Trà đào thơm mát.',29000,60,N'https://images.unsplash.com/photo-1556679343-c7306c1976bc?w=700'),
(5,N'Mì ramen',N'Mì ramen nước dùng đậm đà.',65000,20,N'https://images.unsplash.com/photo-1569718212165-3a8278d5f624?w=700'),
(5,N'Cơm gà',N'Cơm gà mềm thơm, ăn kèm nước sốt.',49000,40,N'https://images.unsplash.com/photo-1512058564366-18510be2db19?w=700');
GO
SELECT 'FOODGO_DB created successfully' AS Result;
SELECT * FROM Categories;
SELECT * FROM Products;

CREATE DATABASE QuanLyBanHang;
USE QuanLyBanHang;

CREATE TABLE Customer (
    cID INT PRIMARY KEY,
    cName VARCHAR(100) NOT NULL,
    cAge INT CHECK (cAge > 0)
);

CREATE TABLE Product (
    pID INT PRIMARY KEY,
    pName VARCHAR(100) NOT NULL,
    pPrice DECIMAL(10,2) NOT NULL CHECK (pPrice > 0)
);

CREATE TABLE Orders (
    oID INT PRIMARY KEY,
    cID INT NOT NULL,
    oDate DATE NOT NULL,
    oTotalPrice DECIMAL(12,2) DEFAULT 0,

    FOREIGN KEY (cID)
        REFERENCES Customer(cID)
);

CREATE TABLE OrderDetail (
    oID INT,
    pID INT,
    odQTY INT NOT NULL CHECK (odQTY > 0),

    PRIMARY KEY (oID, pID),

    FOREIGN KEY (oID)
        REFERENCES Orders(oID),

    FOREIGN KEY (pID)
        REFERENCES Product(pID)
);

show tables
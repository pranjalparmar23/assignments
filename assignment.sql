create database assignment;

use assignment;

create table customers (customerID int auto_increment primary key, customerName varchar(20), city varchar(20));

create table products (productID int auto_increment primary key, productName varchar(20), price float);

create table orders (orderID int auto_increment primary key, customerID int, productID int, orderDate date, quantity int, foreign key (customerID) references customers(customerID), foreign key (productID) references products(productID));

insert into customers (customerName, city) values ("Customer_1", "New York"),
("Customer_2", "New York"),
("Customer_3", "New York"),
("Customer_4", "Chicago"),
("Customer_5", "Chicago"),
("Customer_6", "New York"),
("Customer_7", "New York"),
("Customer_8", "New York"),
("Customer_9", "New York"),
("Customer_10", "Chicago"),
("Customer_11", "Houstan"),
("Customer_12", "Phoenix"),
("Customer_13", "Houstan"),
("Customer_14", "Chicago"),
("Customer_15", "Chicago"),
("Customer_16", "Phoenix"),
("Customer_17", "Houstan"),
("Customer_18", "Chicago"),
("Customer_19", "Los Angeles"),
("Customer_20", "Phoenix"),
("Customer_21", "Chicago"),
("Customer_22", "Los Angeles"),
("Customer_23", "Phoenix"),
("Customer_24", "New York"),
("Customer_25", "Houstan");

insert into products (productName, price) values ("Product_1", 29.75),
("Product_2", 12.86),
("Product_3", 19.00),
("Product_4", 68.60),
("Product_5", 77.10),
("Product_6", 29.08),
("Product_7", 25.74),
("Product_8", 37.62),
("Product_9", 59.06),
("Product_10", 98.14),
("Product_11", 38.13),
("Product_12", 90.97),
("Product_13", 17.88),
("Product_14", 70.26),
("Product_15", 24.75),
("Product_16", 85.02),
("Product_17", 28.75),
("Product_18", 74.40),
("Product_19", 71.02),
("Product_20", 23.62),
("Product_21", 29.79),
("Product_22", 31.25),
("Product_23", 96.69),
("Product_24", 77.87),
("Product_25", 34.99);

insert into orders (customerID, productID, orderDate, quantity) values (12, 1, "2025-09-30", 5),
(7, 2, "2025-03-29", 4),
(6, 13, "2025-01-24", 5),
(3, 5, "2025-05-10", 3),
(17, 9, "2025-08-15", 1),
(19, 17, "2024-11-13", 4),
(16, 14, "2025-09-19", 4),
(21, 16, "2024-11-10", 4),
(18, 5, "2025-02-23", 2),
(25, 20, "2025-02-20", 5),
(18, 20, "2025-01-02", 4),
(25, 1, "2025-06-17", 5),
(18, 8, "2025-05-12", 2),
(12, 16, "2025-10-31", 3),
(20, 4, "2024-11-16", 3),
(9, 16, "2025-02-04", 1),
(6, 18, "2024-11-11", 1),
(18, 18, "2025-03-24", 3),
(14, 13, "2025-08-28", 1),
(21, 14, "2024-12-28", 4),
(1, 9, "2025-08-12", 4),
(2, 12, "2024-12-24", 5),
(17, 14, "2025-05-22", 2),
(25, 25, "2024-12-28", 2),
(5, 17, "2025-10-03", 1);

-- join
-- 1 - List all orders with customer names and product names.
select c.customerName, p.productName, o.orderDate, o.quantity
from orders o
join customers c on o.customerID = c.customerID 
join products p on o.productID = p.productID;

-- 2 - Find all customers who placed an order for "Product_14".
select p.productName, o.customerID, c.customerName, c.city 
from orders o
join customers c on c.customerID = o.customerID
join products p on p.productID = o.productID
where p.productName = "Product_14";

-- 3 - Show total quantity ordered per customer.
select c.customerID, c.customerName, sum(o.quantity) as quantity
from customers c 
join orders o on o.customerID = c.customerID
group by c.customerID, c.customerName;

-- 4 - List customers who have never placed an order.
select c.customerID, c.customerName, c.city
from customers c
where c.customerID
not in (select distinct o.customerID from orders o);

-- 5 - Find products that have never been ordered.
select p.productID, p.productName
from products p
where p.productID
not in (select distinct o.productID from orders o);

-- 6 - Show total revenue per product (Price × Quantity).
select p.productName, p.price, sum(o.quantity), round((p.price * sum(o.quantity)), 2) as revenue
from products p
join orders o on o.productID = p.productID
group by p.productID, p.productName;

-- 7 - List orders placed in the last 90 days with customer and product details.
select o.orderID, p.productName, c.customerName, c.city
from orders o
join customers c on o.customerID = c.customerID
join products p on o.productID = p.productID
where o.orderDate >= curdate() - interval 90 day;

-- 8 - Find the most frequently ordered product.
select p.productName, count(o.productID) as frquentOrder
from products p
join orders o on o.productID = p.productID
group by p.productID
order by frquentOrder desc
limit 3;

-- 9 - Show customers who ordered more than 3 different products.
select c.customerName, c.city, count(distinct p.productID) as totalOrders
from customers c
join orders o on o.customerID = c.customerID
join products p on o.productID = p.productID
group by c.customerID
having count(distinct p.productID)  > 3;

-- 10 - List cities with total number of orders placed.
select c.city, count(o.customerID) as totalOrders
from customers c
join orders o on o.customerID = c.customerID
group by c.city
order by totalOrders desc;

-- 11 - Find customers who ordered products priced above 50.
select  p.productName, c.customerName, c.city, p.price
from customers c
join orders o on o.customerID = c.customerID
join products p on p.productID = o.productID
where p.price > 50;

-- 12 - Show products ordered by customers from "Chicago".
select p.productName, p.price
from products p
join orders o on o.productID = p.productID
join customers c on o.customerID = c.customerID
where c.city = "Chicago";

-- 13 - List customers who ordered the same product more than once.
select  p.productName, c.customerName, count(p.productName) as totalOrder
from orders o
join customers c on c.customerID = o.customerID
join products p on p.productID = o.productID
group by c.customerName, p.productName
having totalOrder > 1;

-- 14 - Show the latest order date for each customer.
select c.customerName, max(o.orderDate) as latestOrder
from orders o
join customers c on o.customerID = c.customerID
group by c.customerName;

-- 15 - Find the top 3 customers by total spending.
select c.customerName, round(sum(p.price * o.quantity), 2) as totalSpend
from orders o
join customers c on o.customerID = c.customerID
join products p on p.productID = o.productID
group by c.customerName
order by totalSpend desc
limit 3;

-- 16 - List products ordered by more than 5 different customers.
select p.productName, count(distinct o.customerId) as totalCustomers
from orders o
join products p on p.productID = o.productID
group by p.productName
having count(o.customerID) > 5;

-- 17 - Show average quantity ordered per product.
select p.productName, round(avg(o.quantity), 2) as avgQuantityOrdered
from orders o
join products p on o.productID = p.productID
group by p.productID
order by avgQuantityOrdered desc;

-- 18 - Find customers who ordered both "Product_1" and "Product_25".
select c.customerName
from orders o
join customers c on o.customerID = c.customerID
join products p on p.productID = o.productID
where p.productName in ("Product_1", "Product_25")
group by c.customerName
having count(distinct p.productName) = 2;

-- 19 - List all orders with product price and total cost.
select o.orderID, p.productName, p.price, o.quantity, round((p.price * o.quantity), 2) as totalCost
from orders o
join products p on o.productID = p.productID;

-- 20 - Show customers who ordered products from multiple cities (if product location is added later).

-- subquery
-- 1 - Find customers who placed the highest quantity order.
select c.customerID, c.customerName, c.city, o.quantity
from customers c
join orders o on c.customerID = o.customerID
where o.quantity = (select max(o.quantity) from orders o);

-- 2 - List products with price above the average product price.
select *
from products 
where price > (select avg(price) from products);

-- 3 - Show customers whose total spending is above the average spending.
select c.customerName, round(sum(p.price * o.quantity) ,2) as totalSpending
from orders o
join customers c on o.customerID = c.customerID
join products p on o.productID = p.productID
group by c.customerID
having totalSpending > (select avg(p.price * o.quantity) from orders o join products p on o.orderID = p.productID);

-- 4 - Find the most expensive product ordered.
select p.productName, p.price, round((p.price * o.quantity),2) as totalValue
from products p
join orders o on o.productID = p.productID
order by totalValue desc
limit 1;

-- 5 - List customers who ordered the cheapest product.
select o.orderID, c.customerName, p.productName, p.price 
from orders o
join customers c on o.customerID  = c.customerID
join products p on o.productID  = p.productID
where p.price = (select min(p.price) from products p);



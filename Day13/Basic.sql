create database BankDB;


create table Accounts(
id serial,
custName varchar (10),
balance int check (balance>0)
);
-- Deletes all the Rows of the table and sturture as well
Drop table accounts;
-- Just delete all the Rows
Truncate table accounts;

insert into Accounts (id,custName,balance)values(1,'Sam',2000);
insert into Accounts(id,custName,balance)values(2,'Sonam',2123);
insert into Accounts(id,custName,balance)values(3,'Rahul',432);
insert into Accounts(id,custName,balance)values(4,'Zoro',4134);
insert into Accounts(id,custName,balance)values(5,'da',10);
select * from Accounts;


create table Customer(
id int primary key,
name varchar(20),
age int
);

insert into Customer values (101,'Rama',50,'ram@gmail.com');
insert into Customer values (102,'Sita',45,'sita@gmail.com');
insert into Customer values (103,'Lakshman',48,'lakshman@gmail.com');
select * from customer;
Drop table customer;

ALTER TABLE Customer
ADD COLUMN email VARCHAR(50) UNIQUE;

ALTER TABLE Customer
DROP COLUMN email;

-- COMMIT
BEGIN;

UPDATE Accounts
SET balance = balance - 100
WHERE custName = 'Sam';

UPDATE Accounts
SET balance = balance + 100
WHERE custName = 'Zoro';

COMMIT;

-- RollBAck
BEGIN;

UPDATE Accounts
SET balance = balance - 100
WHERE custName = 'Sam';

UPDATE Accounts
SET balance = balance + 100
WHERE custName = 'Zoro';

ROLLBACK;


SELECT current_database();


-- Where clause

select name from customer where id=101;
-- order by
select * from accounts order by balance desc;
-- LIMIT
select * from accounts order by balance desc LIMIT 2;









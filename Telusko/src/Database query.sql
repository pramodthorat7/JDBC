-- This is the Database Query used to create a skeleton of the database.
-- It's job is to create a and general form of the database.
-- Future modification will be done through the JDBC connectivity.

CREATE database demo;
USE  demo;
CREATE TABLE student (sid int PRIMARY KEY , sname varchar(50), smarks varchar(50));
INSERT INTO student  VALUES (1, "Navin", 93),
(2,"Kiran", 78),
(3,"Sama", 67),
(4,"Ram", 69);

SELECT * FROM student;
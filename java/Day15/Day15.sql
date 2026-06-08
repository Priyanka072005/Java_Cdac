-- to connect with the mysql
mysql -u root -p 

-- to check all the existing databases
SHOW DATABASES;

-- to use a existing database
USE classwork_db;

-- to display all the tables inside the database
SHOW TABLES;

-- display all the contents from the table
SELECT *  FROM books;
SELECT *  FROM emp;
SELECT *  FROM dept;

SELECT *  FROM rollno;
SELECT *  FROM name;
SELECT *  FROM marks;

-- to clear the mysql shell
\! cls

-- create a database
CREATE DATABASE dkte_db;

USE dkte_db;

SHOW TABLES;
-- empty set

-- create a student table (rollno , name, marks) 
CREATE TABLE student(
    rollno INT,
    name CHAR(10),
    marks DECIMAL(5,2)
);

-- add the dummy data inside the student
INSERT INTO student VALUES(1,"Anil",50);
INSERT INTO student VALUES(2,"Mukesh",55);
INSERT INTO student VALUES(3,"Ramesh",60);
INSERT INTO student VALUES(4,"Suresh",65);
INSERT INTO student VALUES(5,"Ram",70);
INSERT INTO student VALUES(6,"Sham",75);


INSERT INTO student VALUES(1,"rama",50);
INSERT INTO student VALUES(2,"Sai",55);
INSERT INTO student VALUES(3,"Sita",60);
INSERT INTO student VALUES(4,"Isha",65);
INSERT INTO student VALUES(5,"Ram",70);
INSERT INTO student VALUES(6,"Sham",75);

-- delete the student with rollno 4
DELETE FROM student WHERE rollno = 4;

-- delete the student having marks = 60
DELETE FROM student WHERE marks = 60;

-- update the marks of ram to 75
UPDATE student SET marks = 75 WHERE name = "Ram";

-- delete the student having marks = 75
DELETE FROM student WHERE marks = 75 ;

-- delete the entire table
DROP TABLE student;


-- create a student table (rollno , name, marks) 
-- where rollno needs to be auto generated
CREATE TABLE student(
    rollno INT PRIMARY KEY AUTO_INCREMENT,
    name VARCHAR(100),
    marks DECIMAL(5,2)
);

INSERT INTO student VALUES("Anil",50);
-- error Column count doesn't match value count at row 1

INSERT INTO student(name,marks) VALUES("Anil",50);
INSERT INTO student(name,marks) VALUES("Mukesh",55);
INSERT INTO student(name,marks) VALUES("Ramesh",60);
INSERT INTO student(name,marks) VALUES("Suresh",65);
INSERT INTO student(name,marks) VALUES("Suresh",70);
INSERT INTO student(name,marks) VALUES("Ram",60);

-- update the roll no of ramesh to 4
UPDATE student SET rollno = 4 WHERE name = "Ramesh";

-- add the student sham with no marks
INSERT INTO student(name) VALUES ("sham");

-- create a database classwork_db;
CREATE DATABASE classwork_db;
USE classwork_db;

SOURCE <path to the db file>

SHOW TABLES;


--SELECT
-- 1. select all the data from the emp table
SELECT * FROM emp;

-- 2. display only the empno,ename and salary of all emps
SELECT empno,ename,sal FROM emp;

-- 3. display empname and commission.
SELECT ename,comm FROM emp;

-- 4. display all the jobs from emp table.
SELECT job FROM emp;

-- 5. find unique jobs in the organization
SELECT DISTINCT job FROM emp;

-- 5. find deptno in the organization
SELECT deptno FROM emp;

-- 5. find unique deptno in the organization
SELECT DISTINCT deptno FROM emp;

-- display deptno and job from the emp table;
SELECT deptno, job FROM emp;

-- display unique jobs in every dept
SELECT DISTINCT deptno, job FROM emp; 
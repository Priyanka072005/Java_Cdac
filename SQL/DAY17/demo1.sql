DROP TABLE IF EXISTS user;
DROP TABLE IF EXISTS mobile;
DROP TABLE IF EXISTS orders;

CREATE TABLE user(
    userid INT PRIMARY KEY AUTO_INCREMENT,
    name VARCHAR(50),
    email VARCHAR(50),
    password VARCHAR(20),
    city VARCHAR(20)
);

CREATE TABLE mobile(
    mobileid INT PRIMARY KEY AUTO_INCREMENT,
    company VARCHAR(20),
    model VARCHAR(30),
    price DECIMAL(9,2)
);

CREATE TABLE orders(
    orderid INT PRIMARY KEY AUTO_INCREMENT,
    mobileid INT,
    userid INT
);

INSERT INTO user(name,email,password,city)VALUES ("anil","anil@gmail.com","anil","mumbai");
INSERT INTO user(name,email,password,city)VALUES("mukesh","mukesh@gmail.com","mukesh","pune");


INSERT INTO mobile(company,model,price)VALUES("Samsung","A15",20000);
INSERT INTO mobile(company,model,price)VALUES("ONE PLUS","NORD1",30000);
INSERT INTO mobile(company,model,price)VALUES("samsung","Z FOLD",100000);




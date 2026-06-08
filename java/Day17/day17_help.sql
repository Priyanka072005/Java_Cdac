CREATE TABLE user(
    uid INT PRIMARY KEY AUTO_INCREMENT,
    name VARCHAR(20),
    email VARCHAR(50),
    password VARCHAR(20),
    city VARCHAR(20) 
);

INSERT INTO user(name,email,password,city) VALUES("Anil","anil@gmail.com","anil","Mumbai");
INSERT INTO user(name,email,password,city) VALUES("Mukesh","mukesh@gmail.com","mukesh","Mumbai");
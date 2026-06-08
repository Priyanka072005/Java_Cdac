DROP TABLE IF EXISTS patient;
DROP TABLE IF EXISTS doctor;
DROP TABLE IF EXISTS appoinment;

CREATE TABLE patient(
    patientid INT PRIMARY KEY AUTO_INCREMENT,
    name VARCHAR(20),
    age INT,
    gender VARCHAR(20),
    contact INT,
    username VARCHAR(50), 
    password VARCHAR(20)
);

CREATE TABLE doctors(
    doctorid INT PRIMARY KEY AUTO_INCREMENT,
    name VARCHAR(20),
    specification VARCHAR(20),
    available VARCHAR(50)

);

CREATE TABLE appointment(
    appoinmentid INT PRIMARY KEY AUTO_INCREMENT,
    patientid INT,
    doctorid INT
    -- appointment_date DATE
);

INSERT INTO patient(name,age,gender,contact,username,password)VALUES("Anil",35,"Male",6235462,"anil123","anil");
INSERT INTO patient(name,age,gender,contact,username,password)VALUES("Sita",30,"Female",3745267,"sita123","sita");

INSERT INTO doctors(name,specification,available)VALUES("Rakesh","Dentist","MON-WED : 10AM-2PM");
INSERT INTO doctors(name,specification,available)VALUES("Anant","cardiologist","WED-FRI : 1PM-6PM");

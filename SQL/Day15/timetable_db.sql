DROP TABLE IF EXISTS faculty;
DROP TABLE IF EXISTS student;
DROP TABLE IF EXISTS faculty_availability;
DROP TABLE IF EXISTS classroom;
DROP TABLE IF EXISTS autoTime;


CREATE TABLE faculty(
    faculty_id INT PRIMARY KEY AUTO_INCREMENT,
    name VARCHAR(50),
    subject VARCHAR(20),
    email VARCHAR(50),
    password VARCHAR(20)
);

CREATE TABLE student(
    student_id INT PRIMARY KEY AUTO_INCREMENT,
    name VARCHAR(50),
    course VARCHAR(20),
    year VARCHAR(20),
    email VARCHAR(50),
    password VARCHAR(20)
);

CREATE TABLE classroom(
    roomNo VARCHAR(10),
    capacity INT,
    type VARCHAR(20)
);

CREATE TABLE autoTime(
    id INT PRIMARY KEY AUTO_INCREMENT,
    day VARCHAR(20),
    time_slot VARCHAR(20),
    subject VARCHAR(20),
    faculty_id INT,
    roomNo VARCHAR(10),
    year VARCHAR(20),
    course VARCHAR(30)
);

CREATE TABLE faculty_availability (
    id INT PRIMARY KEY AUTO_INCREMENT,
    faculty_id INT,
    day_of_week VARCHAR(10), 
    time_slot VARCHAR(20),
    FOREIGN KEY (faculty_id) REFERENCES faculty(faculty_id)
);
INSERT INTO faculty(name,subject,email,password)VALUES("DDM","ML","ddm@gmail.com","ddm");
INSERT INTO faculty_availability(faculty_id,day_of_week,time_slot)VALUES(1, "Mon","10.40AM");
INSERT INTO faculty_availability(faculty_id,day_of_week,time_slot)VALUES(1, "Tues","11.50AM");
INSERT INTO faculty_availability(faculty_id,day_of_week,time_slot)VALUES(1, "Wed","2.30PM");

INSERT INTO faculty(name,subject,email,password)VALUES("DMK","NLP","dmk@gmail.com","dmk");
INSERT INTO faculty_availability(faculty_id,day_of_week,time_slot)VALUES(2, "Fri","11.40AM");
INSERT INTO faculty_availability(faculty_id,day_of_week,time_slot)VALUES(2, "Tues","12.50PM");
INSERT INTO faculty_availability(faculty_id,day_of_week,time_slot)VALUES(2, "Wed","3.30PM");

INSERT INTO student(name,course,year,email,password)VALUES("Priyanka","AIML","Third","priyanka@gmail.com","priyanka");
INSERT INTO student(name,course,year,email,password)VALUES("Pravin","AIML","Third","pravin@gmail.com","pravin");

INSERT INTO classroom(roomNo,capacity,type)VALUES("CS01","80","Class");
INSERT INTO classroom(roomNo,capacity,type)VALUES("CS02","80","Class");
INSERT INTO classroom(roomNo,capacity,type)VALUES("CS03","80","Class");
INSERT INTO classroom(roomNo,capacity,type)VALUES("CS04","80","Class");
INSERT INTO classroom(roomNo,capacity,type)VALUES("CS05","80","Class");
INSERT INTO classroom(roomNo,capacity,type)VALUES("CS06","80","Class");
INSERT INTO classroom(roomNo,capacity,type)VALUES("CPSL","30","LAB");
INSERT INTO classroom(roomNo,capacity,type)VALUES("HPC","30","LAB");
INSERT INTO classroom(roomNo,capacity,type)VALUES("CSL","30","LAB");
INSERT INTO classroom(roomNo,capacity,type)VALUES("ARVR","30","LAB");
INSERT INTO classroom(roomNo,capacity,type)VALUES("ISL","30","LAB");

INSERT INTO faculty(name,subject,email,password)VALUES("RCP","OE","rcp@gmail.com","rcp");
INSERT INTO faculty_availability(faculty_id,day_of_week,time_slot)VALUES(2, "Fri","11.40AM");
INSERT INTO faculty_availability(faculty_id,day_of_week,time_slot)VALUES(2, "thur","2.50PM");
INSERT INTO faculty_availability(faculty_id,day_of_week,time_slot)VALUES(2, "Wed","3.30PM");

INSERT INTO faculty(name,subject,email,password)VALUES("SDR","DBE","sdr@gmail.com","sdr");
INSERT INTO faculty_availability(faculty_id,day_of_week,time_slot)VALUES(2, "Mon","9.40AM");
INSERT INTO faculty_availability(faculty_id,day_of_week,time_slot)VALUES(2, "Fri","12.50PM");
INSERT INTO faculty_availability(faculty_id,day_of_week,time_slot)VALUES(2, "Wed","3.30PM");

INSERT INTO faculty(name,subject,email,password)VALUES("ST","CV","cv@gmail.com","st");
INSERT INTO faculty_availability(faculty_id,day_of_week,time_slot)VALUES(2, "Fri","9.40AM");
INSERT INTO faculty_availability(faculty_id,day_of_week,time_slot)VALUES(2, "Mon","12.50PM");
INSERT INTO faculty_availability(faculty_id,day_of_week,time_slot)VALUES(2, "thur","3.30PM");


INSERT INTO autoTime(day,time_slot,subject,faculty_id,roomNo,year,course)VALUES("Wed","12.50PM","ML","1","CS02","Third","AIML");
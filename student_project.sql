CREATE DATABASE IF NOT EXISTS college;
USE college;

-- Warning: this removes existing students and courses
DROP TABLE IF EXISTS students;
DROP TABLE IF EXISTS courses;

-- Tables with primary key and foreign key
CREATE TABLE courses (
    course_id INT PRIMARY KEY,
    course_name VARCHAR(50) NOT NULL
);

CREATE TABLE students (
    id INT PRIMARY KEY,
    name VARCHAR(50) NOT NULL,
    department VARCHAR(20) NOT NULL,
    marks INT NOT NULL,
    course_id INT,
    FOREIGN KEY (course_id) REFERENCES courses(course_id)
);

-- Insert
INSERT INTO courses VALUES (101, 'Java Programming'), (102, 'DBMS'), (103, 'Data Structures');
INSERT INTO students VALUES
    (1, 'Arun', 'CSE', 85, 101),
    (2, 'Priya', 'IT', 92, 102),
    (3, 'Karthik', 'CSE', 74, 103),
    (4, 'Divya', 'ECE', 66, 102),
    (5, 'Rahul', 'IT', 58, 101);

-- Update and delete
UPDATE students SET marks = 78 WHERE id = 3;
DELETE FROM students WHERE id = 5;

-- Retrieve, filter and search
SELECT * FROM students;
SELECT * FROM students WHERE department = 'CSE';
SELECT * FROM students WHERE name LIKE 'P%';

-- Aggregate functions
SELECT COUNT(*) AS total, AVG(marks) AS average, MAX(marks) AS highest FROM students;

-- Department-wise analysis
SELECT department, COUNT(*) AS total, AVG(marks) AS average
FROM students GROUP BY department;

-- Inner join
SELECT s.id, s.name, c.course_name
FROM students s
INNER JOIN courses c ON s.course_id = c.course_id;
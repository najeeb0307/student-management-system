# Student Database Management System

A console application in Java, connected to MySQL through JDBC, to manage student records.

## Features
- Add, view, search, update and delete students
- Filtering and searching with WHERE and LIKE
- COUNT, AVG, MAX and GROUP BY queries
- INNER JOIN between students and courses
- Primary key and foreign key constraints

## Technology
Java, JDBC, MySQL

## How to run
1. Run student_project.sql in MySQL Workbench (it recreates the students and courses tables).
2. Set your MySQL password and port in StudentManagement.java.
3. Put the MySQL Connector/J jar in the same folder.
4. Compile: javac StudentManagement.java
5. Run: java -cp ".;*" StudentManagement

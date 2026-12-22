CREATE DATABASE IF NOT EXISTS college;
USE college;
CREATE TABLE department (
  dept_id INT PRIMARY KEY,
  dept_name VARCHAR(50) NOT NULL UNIQUE
);
CREATE TABLE student (
  student_id INT PRIMARY KEY,
  student_name VARCHAR(50) NOT NULL,
  age INT CHECK (age >= 16),
  marks DECIMAL(5,2),
  dept_id INT,
  FOREIGN KEY (dept_id) REFERENCES department(dept_id)
);

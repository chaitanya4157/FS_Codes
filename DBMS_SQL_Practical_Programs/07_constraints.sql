USE college;
CREATE TABLE course (
  course_id INT PRIMARY KEY,
  course_name VARCHAR(60) NOT NULL,
  course_code VARCHAR(15) UNIQUE,
  credits INT DEFAULT 3,
  fee DECIMAL(8,2) CHECK (fee >= 0)
);
INSERT INTO course(course_id,course_name,course_code,fee)
VALUES (1,'Database Systems','DBMS101',2500.00);
SELECT * FROM course;

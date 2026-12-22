USE college;
INSERT INTO department VALUES (1,'CSE'),(2,'ECE'),(3,'IT');
INSERT INTO student VALUES
(101,'Anu',20,85.50,1),(102,'Ravi',21,78.00,2),
(103,'Meena',20,91.00,1),(104,'Kiran',22,67.50,3);
UPDATE student SET marks=88 WHERE student_id=102;
DELETE FROM student WHERE student_id=104;
SELECT * FROM student;

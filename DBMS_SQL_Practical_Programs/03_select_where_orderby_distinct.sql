USE college;
SELECT student_name, marks FROM student;
SELECT * FROM student WHERE marks >= 80;
SELECT * FROM student ORDER BY marks DESC;
SELECT DISTINCT dept_id FROM student;
SELECT * FROM student WHERE marks BETWEEN 70 AND 90;
SELECT * FROM student WHERE student_name LIKE 'A%';

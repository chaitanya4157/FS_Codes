USE college;
SELECT student_name,marks FROM student
WHERE marks > (SELECT AVG(marks) FROM student);
SELECT student_name,marks FROM student
WHERE marks = (SELECT MAX(marks) FROM student);
SELECT student_name FROM student
WHERE dept_id=(SELECT dept_id FROM department WHERE dept_name='CSE');

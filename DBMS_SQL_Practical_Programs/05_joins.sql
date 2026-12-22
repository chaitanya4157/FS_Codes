USE college;
SELECT s.student_name,d.dept_name FROM student s
INNER JOIN department d ON s.dept_id=d.dept_id;
SELECT s.student_name,d.dept_name FROM student s
LEFT JOIN department d ON s.dept_id=d.dept_id;
SELECT s.student_name,d.dept_name FROM student s
RIGHT JOIN department d ON s.dept_id=d.dept_id;
SELECT s.student_name,d.dept_name FROM student s CROSS JOIN department d;

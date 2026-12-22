USE college;
SELECT COUNT(*) AS total_students FROM student;
SELECT MAX(marks), MIN(marks), AVG(marks), SUM(marks) FROM student;
SELECT dept_id, COUNT(*), AVG(marks)
FROM student GROUP BY dept_id;
SELECT dept_id, AVG(marks) FROM student
GROUP BY dept_id HAVING AVG(marks) > 80;

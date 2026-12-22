USE college;
SELECT UPPER(student_name), LOWER(student_name), LENGTH(student_name)
FROM student;
SELECT CONCAT(student_name,' - ',marks) AS student_info FROM student;
SELECT CURDATE(), NOW(), YEAR(CURDATE());

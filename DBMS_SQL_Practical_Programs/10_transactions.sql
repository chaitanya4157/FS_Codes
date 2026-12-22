USE college;
START TRANSACTION;
UPDATE student SET marks=marks+2 WHERE student_id=101;
COMMIT;

START TRANSACTION;
UPDATE student SET marks=0 WHERE student_id=101;
ROLLBACK;
SELECT * FROM student;

USE college;
CREATE INDEX idx_student_name ON student(student_name);
SELECT * FROM student WHERE student_name='Anu';
-- To remove: DROP INDEX idx_student_name ON student;

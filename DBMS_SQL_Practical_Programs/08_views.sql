USE college;
CREATE OR REPLACE VIEW high_scorers AS
SELECT student_id,student_name,marks FROM student WHERE marks >= 80;
SELECT * FROM high_scorers;

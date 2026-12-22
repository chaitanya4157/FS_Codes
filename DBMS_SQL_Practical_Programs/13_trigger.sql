USE college;
CREATE TABLE student_audit (
  audit_id INT AUTO_INCREMENT PRIMARY KEY,
  student_id INT,
  action_text VARCHAR(30),
  action_time TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);
DELIMITER //
CREATE TRIGGER after_student_insert
AFTER INSERT ON student
FOR EACH ROW
BEGIN
  INSERT INTO student_audit(student_id,action_text)
  VALUES (NEW.student_id,'INSERT');
END //
DELIMITER ;
-- Test with an unused student_id:
INSERT INTO student VALUES (105,'TestUser',20,75.00,1);
SELECT * FROM student_audit;

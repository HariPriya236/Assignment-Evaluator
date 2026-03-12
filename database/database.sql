CREATE DATABASE assignment_system;
USE assignment_system;
CREATE TABLE submissions (
submission_id INT AUTO_INCREMENT PRIMARY KEY,
student_id INT,
assignment_id INT,
answer TEXT
);
SELECT * FROM submissions,student_id,assignment_id,answer ;
SHOW TABLES;
INSERT INTO submissions(student_id,assignment_id,answer)
VALUES(1,101,'Machine learning uses data to train models');
SELECT * FROM submissions;
# Experiment 9 - Hive ORDER BY, SORT BY, GROUP BY, HAVING and aggregates

Run after Experiment 8 has created and loaded `my_database.emp1`.

```sql
USE my_database;

-- Department 1
SELECT * FROM emp1 WHERE dno = 1;

-- Salary above 75000
SELECT * FROM emp1 WHERE salary > 75000;

-- Average salary by department
SELECT dno, AVG(salary) AS avg_salary
FROM emp1 GROUP BY dno;

-- Highest salary
SELECT MAX(salary) AS highest_salary FROM emp1;

-- Employee(s) with highest salary
SELECT * FROM emp1
WHERE salary = (SELECT MAX(salary) FROM emp1);

-- Employee count per department
SELECT dno, COUNT(*) AS employee_count
FROM emp1 GROUP BY dno;

-- Names beginning with s
SELECT * FROM emp1 WHERE ename LIKE 's%';

-- Global ordering
SELECT * FROM emp1 ORDER BY salary DESC;

-- Sorting within each reducer; not necessarily global order
SELECT * FROM emp1 SORT BY salary ASC;

-- Filter grouped results
SELECT dno, AVG(salary) AS avg_salary
FROM emp1
GROUP BY dno
HAVING AVG(salary) > 75000;

-- Other aggregate examples
SELECT SUM(salary), AVG(salary), MIN(salary), MAX(salary), COUNT(*)
FROM emp1;
```

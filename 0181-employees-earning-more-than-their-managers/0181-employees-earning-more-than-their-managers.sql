# Write your MySQL query statement below
SELECT e.name AS employee
FROM Employee AS e
JOIN Employee AS m
ON e.managerId=m.id
WHERE e.salary>m.salary;
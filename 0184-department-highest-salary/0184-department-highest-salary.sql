# Write your MySQL query statement below
SELECT 
Department.name AS Department,
Employee.name AS Employee,
Employee.salary AS Salary
FROM Employee
LEFT JOIN Department
ON Employee.departmentID=Department.id
WHERE (Employee.departmentId, Employee.salary) IN (
    SELECT
        departmentId,
        MAX(salary)
    FROM Employee
    GROUP BY departmentId
);
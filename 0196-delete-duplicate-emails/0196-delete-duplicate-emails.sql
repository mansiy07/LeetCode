# Write your MySQL query statement below
/*
DELETE p1
FROM Person p1, Person p2
WHERE p1.email = p2.email
AND p1.id > p2.id;
*/


#WITH HELP OF INNER JOIN
DELETE p1
FROM Person AS p1
JOIN Person p2
ON p1.email=p2.email
WHERE p1.id>p2.id; 
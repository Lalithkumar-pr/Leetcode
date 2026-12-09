# Write your MySQL query statement below
select e.name from Employee m join  Employee e 
on e.id = m.managerId 
group by m.managerID
having count(m.managerID) >= 5
;
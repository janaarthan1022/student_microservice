insert into student (id, student_name)
values
(10001, 'Michael'), (10002, 'James'), (10003, 'Alex');

insert into address (id, door, street, city, student_id)
values 
(101, 413, 'ABC street', 'Chennai', 10001),
(102, 2011, 'DEF street', 'Coimbatore', 10001),
(103, 12, 'GHI street', 'Pune', 10002),
(104, 124, 'JKL street', 'Mumbai', 10002);

insert into course(id, course_Name) values 
(1,'Mathematics'),(2,'Computer Science'),(3,'Physics');


insert into student_course(student_id, course_id) values 
(10001, 1), (10002, 1), (10003, 1), (10002, 2);
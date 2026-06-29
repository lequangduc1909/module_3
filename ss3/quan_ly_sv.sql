-- c1
select *
from student
where studentname like 'h%';

-- c2
select *
from class
where month(startdate) = 12;

-- c3
select *
from subject
where credit between 3 and 5;

-- c4
update student
set classid = 2
where studentname = 'Hung';

-- c5
select
    s.studentname,
    sub.subname,
    m.mark
from student s
join mark m
on s.studentid = m.studentid
join subject sub
on m.subid = sub.subid
order by m.mark desc, s.studentname asc;
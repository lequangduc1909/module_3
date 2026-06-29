-- c1
select *
from subject
where credit = (
    select max(credit)
    from subject
);

-- c2
select s.*
from subject s
join mark m
    on s.subid = m.subid
where m.mark = (
    select max(mark)
    from mark
);

-- c3
select
    s.studentid,
    s.studentname,
    avg(m.mark) as diem_trung_binh
from student s
join mark m
    on s.studentid = m.studentid
group by
    s.studentid,
    s.studentname
order by diem_trung_binh desc;
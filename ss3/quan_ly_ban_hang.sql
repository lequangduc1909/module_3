use quanlybanhang;

insert into customer (cid, cname, cage) values
(1,'Minh Quan',10),
(2,'Ngoc Oanh',20),
(3,'Hong Ha',50);

insert into orders (oid, cid, odate, ototalprice) values
(1,1,'2006-03-21',null),
(2,2,'2006-03-23',null),
(3,1,'2006-03-16',null);

insert into product (pid, pname, pprice) values
(1,'May Giat',3),
(2,'Tu Lanh',5),
(3,'Dieu Hoa',7),
(4,'Quat',1),
(5,'Bep Dien',2);

insert into orderdetail (oid, pid, odqty) values
(1,1,3),
(1,3,7),
(1,4,2),
(2,1,1),
(3,1,8),
(2,5,4),
(2,3,3);

-- c1
select oid, odate, ototalprice
from orders;

-- c2
select c.cname, p.pname
from customer c
join orders o
    on c.cid = o.cid
join orderdetail od
    on o.oid = od.oid
join product p
    on od.pid = p.pid;

-- c3
select c.cid, c.cname, c.cage
from customer c
left join orders o
    on c.cid = o.cid
where o.oid is null;

-- c4
select
    o.oid,
    o.odate,
    sum(od.odqty * p.pprice) as totalprice
from orders o
join orderdetail od
    on o.oid = od.oid
join product p
    on od.pid = p.pid
group by
    o.oid,
    o.odate;
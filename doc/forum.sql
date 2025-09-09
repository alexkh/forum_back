create database forum;
\c forum
create table usr (
uid serial primary key,
uname varchar(50) not null,
uemail varchar(128) not null,
uactive smallint not null default 0,
upassword varchar not null,
check (uactive between 0 and 1)
);
create table tag (
tag varchar(60) primary key,
tag_display varchar(120) unique
);
create table thread (
tid serial primary key,
tuid int references usr(uid),
tcreated timestamptz not null default now(),
ttitle varchar(240) not null unique
);
create table thread_tag (
tt_tag varchar(60) references tag(tag),
tt_tid int references thread(tid)
);
create table post (
pid serial primary key,
puid int references usr(uid),
ptid int references thread(tid),
pcreated timestamptz not null default now(),
ptext text not null default ''
);
create table liked (
luid int references usr(uid),
lpid int references post(pid)
);
create table notify (
nuid int references usr(uid),
ntid int references thread(tid)
);
create table sess (
sid bigint primary key,
suid int references usr(uid) default null,
sagent varchar(240) not null,
screated timestamptz not null default now(),
svalid_until timestamptz not null default (now() + interval '6
months'),
sactive smallint not null default 0, check (sactive between 0
and 1),stoken varchar(10) not null default '',
stoken_attempts_left smallint not null default 0,
stoken_valid_until timestamptz
NOT NULL default (now() + interval '10 minutes')
);
Add some initial data:
insert into usr (uname, uemail, uactive) values ('alice',
'alice@gmail.com', 1);
insert into usr (uname, uemail, uactive) values ('bob',
'bob@gmail.com', 1);
insert into usr (uname, uemail, uactive) values ('cat',
'cat@gmail.com', 1);
insert into usr (uname, uemail, uactive) values ('don',
'don@gmail.com', 1);
insert into usr (uname, uemail, uactive) values ('emily',
'emily@gmail.com', 1);
insert into tag (tag, tag_display) values ('general', 'General');
insert into tag (tag, tag_display) values ('news', 'News');
insert into tag (tag, tag_display) values ('announcements',
'Announcements');
insert into tag (tag, tag_display) values ('releases', 'Releases');
insert into tag (tag, tag_display) values ('development',
'Development');
insert into thread (tuid, ttitle) values (1, 'Welcome to our new
forum!');
insert into post (puid, ptid, ptext) values (1, 1, 'Hello, everyone.
Finally, we now have our own forum and no need to cram all the
discussions into discord chats anymore');
insert into thread_tag (tt_tag, tt_tid) values ('announcements', 1);
insert into liked (luid, lpid) values (2, 1);
insert into sess (sid, sagent) values (4454402353455160930, 'Mozilla
Linux');



alter table notify add primary key (nuid, ntid);
-- add primary key to table thread_tag
alter table thread_tag add primary key (tt_tag, tt_tid);
-- add primary key to table liked
alter table liked add primary key (luid, lpid);
-- add unique constraints to uname and uemail in usr table
alter table usr add constraint unique_uname unique (uname);
alter table usr add constraint unique_uemail unique (uemail);

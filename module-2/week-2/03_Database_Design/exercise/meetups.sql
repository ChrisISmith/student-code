--database name:meetups;
DROP TABLE IF EXISTS group_member;
DROP TABLE IF EXISTS event_member;
DROP TABLE IF EXISTS members;
DROP TABLE IF EXISTS interest_groups;
DROP TABLE IF EXISTS events

BEGIN TRANSACTION;

--member table
--member_id
--last_name
--first_name
--email_address
--phone_number (some members may not provide one)
--birthday
--reminder_email


CREATE TABLE member (
member_id serial,
last_name varchar(80) NOT NULL,   -- member last name
first_name varchar(80) NOT NULL,  -- member first name
email_address varchar(100),       -- member contact email
phone_number varchar (20),        -- member contact phone
birthday date NOT NULL,           -- member birthdate
reminder_email boolean NOT NULL DEFAULT FALSE,  -- reminder for up coming events
CONSTRAINT pk_member_member_id PRIMARY KEY (member_id)
);

--interest_group table
--group_id
--group_name (no two groups can have the same name)
--group_member_id

CREATE TABLE interest_group (
group_id serial,
group_name varchar(80) NOT NULL,   -- name of the interest group
CONSTRAINT pk_interest_group_group_id PRIMARY KEY (group_id)
);

CREATE TABLE group_member (
group_member_id integer references interest_group (group_id),  -- (FK) interest_group (group_id)
member_id integer references member (member_id)                -- (FK) member (member_id)
);

CREATE TABLE event_member (
member_id integer references member (member_id),  -- (FK) member (member_id)
event_id integer references event (event_id)      -- (FK) event (event_id)
);

--event
--event_id
--event_name
--description
--event_start Date and Time
--duration (minimum of 30 minutes)
--event_group running this event
--event_member

CREATE TABLE event (
event_id serial,
event_name varchar(100) NOT NULL,   -- name of event
description varchar(500) NOT NULL,  -- description of event
event_start timestamp NOT NULL,     -- date and time event starts
duration integer NOT NULL,          -- length of event
event_group integer NOT NULL,       -- group hosting the event
event_member integer NOT NULL,      -- member attending the event
CONSTRAINT pk_event_event_id PRIMARY KEY (event_id)
CONSTRAINT
);

-- Members
INSERT INTO member (last_name, first_name, email_address, phone_number, birthday, reminder_email)
VALUES ('Stein', 'Mary', 'MissStein@AOL.com', '567-5309', '1978-05-06', true);

INSERT INTO member (last_name, first_name, email_address, phone_number, birthday, reminder_email)
VALUES ('Jones', 'Joe', 'JoeSmith@AOL.com', '513-555-5309', '1984-10-05', false);

INSERT INTO member (last_name, first_name, email_address, phone_number, birthday, reminder_email)
VALUES ('Smith', 'Chris', 'wertwer@AOL.com', '875-5342', '1979-04-18', true);

INSERT INTO member (last_name, first_name, email_address, phone_number, birthday, reminder_email)
VALUES ('Brown', 'Jason', 'jdog@AOL.com', '124-3309', '1962-05-06', true);

INSERT INTO member (last_name, first_name, email_address, phone_number, birthday, reminder_email)
VALUES ('Murray', 'Susie', 'suzzyq@AOL.com', '742-5566', '1953-02-15', false);

INSERT INTO member (last_name, first_name, email_address, phone_number, birthday, reminder_email)
VALUES ('Milton', 'Ambros', 'owbn@AOL.com', '123-456-7890', '1812-07-06', true);

INSERT INTO member (last_name, first_name, email_address, phone_number, birthday, reminder_email)
VALUES ('Witiker', 'Jane', 'donothing@AOL.com', '447-5344', '1982-06-05', true);

INSERT INTO member (last_name, first_name, email_address, phone_number, birthday, reminder_email)
VALUES ('Armetage', 'Warrick', 'prince@AOL.com', '999-9999', '1978-05-06', true);

-- Groups
INSERT INTO interest_group (group_name, first_name)
VALUES ('One World by Night');

INSERT INTO interest_group (group_name, first_name)
VALUES ('Cincinnati Adventurer Guild');

INSERT INTO interest_group (group_name, first_name)
VALUES ('Gamers R Us');

-- Events
INSERT INTO event (event_name, description, event_start, duration, event_group)
VALUES ('Memories of GreyWin', 'Weekend of fun building a fantasy narrative together', '2025-07-30 20:30:00', 2200, (select group_id from interest_group where group_name = 'Cincinnati Adventurer Guild'));

INSERT INTO event (event_name, description, event_start, duration, event_group)
VALUES ('ORIGINS Game Fair', 'The best four days in gaming', '2025-06-18 08:30:00', 4320, (select group_id from inteerest_group where group_name = 'Gamers R Us'));

INSERT INTO event (event_name, description, event_start, duration, event_group)
VALUES ('Grand Elysium', 'Mingle with creatures of the night for mystery and scandal', '2025-06-20 18:15:00', 240, (select group_id from interest_group where group_name = 'One World by Night'));

INSERT INTO event (event_name, description, event_start, duration, event_group)
VALUES ('October Fest', 'Come celebrate German heritage in Cincinnati', '2025-09-05 15:00:00', 420, (select group_id from interest_group where group_name = 'Cincinnati Adventurer Guild'));

-- group membership
INSERT INTO group_member (group_id , member_id)
Values ((select group_id from interest_group where group_name = 'One World by Night'), (select member-id from member where first_name = 'Ambros'));

INSERT INTO group_member (group_id , member_id)
Values ((select group_id from interest_group where group_name = 'One World by Night'), (select member-id from member where first_name = 'Warrick'));

INSERT INTO group_member (group_id , member_id)
Values ((select group_id from interest_group where group_name = 'One World by Night'), (select member-id from member where first_name = 'Chris'));

INSERT INTO group_member (group_id , member_id)
Values ((select group_id from interest_group where group_name = 'Cincinnati Adventurer Guild'), (select member-id from member where first_name = 'Mary'));

INSERT INTO group_member (group_id , member_id)
Values ((select group_id from interest_group where group_name = 'Cincinnati Adventurer Guild'), (select member-id from member where first_name = 'Jane'));

INSERT INTO group_member (group_id , member_id)
Values ((select group_id from interest_group where group_name = 'Cincinnati Adventurer Guild'), (select member-id from member where first_name = 'Susie'));

INSERT INTO group_member (group_id , member_id)
Values ((select group_id from interest_group where group_name = 'Cincinnati Adventurer Guild'), (select member-id from member where first_name = 'Ambros'));

INSERT INTO group_member (group_id , member_id)
Values ((select group_id from interest_group where group_name = 'Gamers R Us'), (select member-id from member where first_name = 'Chris'));

INSERT INTO group_member (group_id , member_id)
Values ((select group_id from interest_group where group_name = 'Gamers R Us'), (select member-id from member where first_name = 'Jason'));

INSERT INTO group_member (group_id , member_id)
Values ((select group_id from interest_group where group_name = 'Gamers R Us'), (select member-id from member where first_name = 'Joe'));

-- event member
INSERT INTO group_member (event_id , member_id)
Values ((select event_id from event where event_name = 'Memories of GreyWin'), (select member-id from member where first_name = 'Mary'));

INSERT INTO group_member (event_id , member_id)
Values ((select event_id from event where event_name = 'Memories of GreyWin'), (select member-id from member where first_name = 'Jane'));

INSERT INTO group_member (event_id , member_id)
Values ((select event_id from event where event_name = 'ORIGINS Game Fair'), (select member-id from member where first_name = 'Chrisgit '));

INSERT INTO group_member (event_id , member_id)
Values ((select event_id from event where event_name = 'Grand Elysium'), (select member-id from member where first_name = 'Ambros'));

INSERT INTO group_member (event_id , member_id)
Values ((select event_id from event where event_name = 'Grand Elysium'), (select member-id from member where first_name = 'Warrick'));

INSERT INTO group_member (event_id , member_id)
Values ((select event_id from event where event_name = 'Grand Elysium'), (select member-id from member where first_name = 'Chris'));

INSERT INTO group_member (event_id , member_id)
Values ((select event_id from event where event_name = 'October Fest'), (select member-id from member where first_name = 'Joe'));

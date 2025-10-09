-- database m2_final_project
BEGIN TRANSACTION;

-- *************************************************************************************************
-- Drop all db objects in the proper order
-- *************************************************************************************************

DROP TABLE IF EXISTS users;
DROP TABLE if exists pet;
DROP TABLE IF exists parent;

-- *************************************************************************************************
-- Create the tables and constraints
-- *************************************************************************************************

--users (name is pluralized because 'user' is a SQL keyword)
CREATE TABLE users (
	user_id SERIAL,
	username varchar(50) NOT NULL UNIQUE,
	password_hash varchar(200) NOT NULL,
	role varchar(50) NOT NULL,
	name varchar(50) NOT NULL,
	address varchar(100) NULL,
	city varchar(50) NULL,
	state_code char(2) NULL,
	zip varchar(5) NULL,
	CONSTRAINT PK_user PRIMARY KEY (user_id)
);

create table parent (
	id serial,
	name VARCHAR(50),
	CONSTRAINT PK_parent PRIMARY KEY(id)
);

create table pet (
	id serial,
	name VARCHAR(50),
	weight INT,
	species VARCHAR(50),
	paper_trained BOOLEAN,
	parent_id INT,
	CONSTRAINT PK_puppies PRIMARY KEY(id),
	CONSTRAINT FK_pet_parent FOREIGN KEY(parent_id) REFERENCES parent(id)
);
-- *************************************************************************************************
-- Insert some sample starting data
-- *************************************************************************************************

-- Users
-- Password for all users is password
INSERT INTO users (username,password_hash,role, name, address, city, state_code, zip) VALUES 
    ('user', '$2a$10$tmxuYYg1f5T0eXsTPlq/V.DJUKmRHyFbJ.o.liI1T35TFbjs2xiem','ROLE_USER',  'Jack O''Lantern', null, 'Cleveland', 'OH', '44123'),
    ('admin','$2a$10$tmxuYYg1f5T0eXsTPlq/V.DJUKmRHyFbJ.o.liI1T35TFbjs2xiem','ROLE_ADMIN', 'Jill O''Lantern', null, 'Beverly Hills', 'CA', '90210');

insert into parent(name) values ('Looking for Home!');
insert into pet (name, weight, species, paper_trained, parent_id) values ('Dogerina', 8, 'Cat', true,1);
insert into pet (name, weight, species, paper_trained, parent_id) values ('Moon-Moon', 15, 'Dog', true,1);
insert into pet (name, weight, species, paper_trained, parent_id) values ('Cheems', 10, 'Dog', false,1);
insert into pet (name, weight, species, paper_trained, parent_id) values ('Sally', 9, 'Cat', true,1);
insert into pet (name, weight, species, paper_trained, parent_id) values ('Gustavo Flexington III', 14, 'Dog', false,1);
COMMIT TRANSACTION;

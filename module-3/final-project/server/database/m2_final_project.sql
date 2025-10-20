-- database m2_final_project
BEGIN TRANSACTION;

-- *************************************************************************************************
-- Drop all db objects in the proper order
-- *************************************************************************************************

DROP TABLE IF EXISTS users, products, carts_items;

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
--products (name is pluralized because 'product' is a SQL keyword)
CREATE TABLE products (
	product_id SERIAL,
	product_sku varchar(50) NOT NULL UNIQUE,
	name varchar(200) NOT NULL,
	description varchar(200) NOT NULL,
	price decimal(8,2) NOT NULL,
	image_name varchar(200) NOT NULL,
	CONSTRAINT PK_product PRIMARY KEY (product_id)
);
--carts_items (name is pluralized because 'cart' is a SQL keyword)
CREATE TABLE carts_items (
	cart_item_id SERIAL,
	user_id int references users (user_id),
	product_id int references products (product_id),
	product_total int NOT NULL check (product_total>=0),
	CONSTRAINT PK_cart_items PRIMARY KEY (cart_item_id),
	CONSTRAINT FK_user_id FOREIGN KEY (user_id) REFERENCES users (user_id),
	CONSTRAINT FK_product_id FOREIGN KEY (product_id) REFERENCES products (product_id)
);
-- *************************************************************************************************
-- Insert some sample starting data
-- *************************************************************************************************

-- Users
-- Password for all users is password
INSERT INTO users (username,password_hash,role, name, address, city, state_code, zip) VALUES 
    ('user', '$2a$10$tmxuYYg1f5T0eXsTPlq/V.DJUKmRHyFbJ.o.liI1T35TFbjs2xiem','ROLE_USER',  'Jack O''Lantern', null, 'Cleveland', 'OH', '44123'),
    ('admin','$2a$10$tmxuYYg1f5T0eXsTPlq/V.DJUKmRHyFbJ.o.liI1T35TFbjs2xiem','ROLE_ADMIN', 'Jill O''Lantern', null, 'Beverly Hills', 'CA', '90210');

INSERT INTO
    products (product_sku, name, description, price, image_name)
VALUES
    ('MUG-023', 'Solar Geeks coffee mug', 'Start your day off right!', 14.99, 'Product-MUG-023.jpg'),
    ('YET-001', 'Solar Geeks Yeti', 'Keep cool all day long.', 21.99, 'Product-YET-001.jpg'),
    ('ART-256', 'Galactic poster', 'Beautiful view of a galaxy', 9.59, 'Product-ART-256.jpg'),
    ('TOY-978', 'Toy rocket', 'To infinite imagination', 39.99, 'Product-TOY-978.jpg'),
    ('EAT-235', 'Astronaut ice cream', 'As cold as space', 5.79, 'Product-EAT-235.jpg'),
    ('HAT-928', 'Solar Geeks baseball cap', 'Look stylish with our logo', 16.89, 'Product-HAT-928.jpg'),
    ('LIT-612', 'Intro to Astrophysics', 'Learn about astrophysics', 7.99, 'Product-LIT-612.jpg');

COMMIT TRANSACTION;

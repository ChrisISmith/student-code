-- enter solution here

drop table if exists customer, artist, artwork, artist_artwork, purchase, purchase_item;

/*
customer
- customer_id serial (PK)
- first_name varchar(50) not null
- last_name varchar(50) not null
- house_number varchar(10) 
- street_name varchar(50)
- city varchar(50)
- state char(2)
- zip varchar(10)
- phone varchar(10)
*/

create table customer
(
	customer_id serial primary key,
	first_name varchar(50) not null,
	last_name varchar(50) not null,
	house_number varchar(10),
	street_name varchar(50),
	city varchar(50),
	state char(2),
	zip varchar(10),
	phone varchar(10) unique
);


/*
artist
- artist_id serial (PK)
- first_name varchar(50) not null
- last_name varchar(50) not null
*/

create table artist
(
	artist_id serial primary key,
	first_name varchar(50) not null,
	last_name varchar(50) not null
);

/*
artwork
- artwork_id serial (PK)
- title varchar(250) not null
*/

create table artwork
(
	artwork_id serial primary key,
	title varchar(250) not null
);

/*
artist_artwork 
- artist_id int (FK) -> artist (artist_id)     
- artwork_id int (FK) -> artwork (artwork_id)
*/

create table artist_artwork
(
	artist_id int not null,
	artwork_id int references artwork (artwork_id) not null,
	
	constraint pk_artist_artwork primary key (artist_id, artwork_id),
	constraint fk_artist_id foreign key (artist_id) references artist (artist_id)
);


/*
purchase
- purchase_id serial (PK)
- customer_id int (FK) -> customer (customer_id) not null
- purchase_date date not null

*/

create table purchase
(
	purchase_id serial primary key,
	customer_id int references customer (customer_id) not null,
	purchase_date date default(current_date)
);

/*
purchase_item
- purchase_item_id serial (PK)
- purchase_id int (FK) -> purchase (purchase_id) not null
- artwork_id int (FK) -> artwork (artwork_id) not null
- sales_price numeric (15,2) not null check (>= 0)


...?
*/
create table purchase_item
(
	purchase_item_id serial primary key,
	purchase_id int references purchase (purchase_id) not null,
	artwork_id int references artwork (artwork_id) not null,
	sales_price numeric(15,2) not null check (sales_price >= 0)
);
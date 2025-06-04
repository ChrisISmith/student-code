-- INNER JOIN

-- Write a query to retrieve the name and state abbreviation for the 2 cities named "Columbus" in the database
select city_name, state_abbreviation
	from city
	where city_name = 'Columbus';


-- Modify the previous query to retrieve the names of the states (rather than their abbreviations).
select city_name, (select state_name from state where state.state_abbreviation = city.state_abbreviation)
	from city
	where city_name = 'Columbus';
	
select city_name, state_name
	from city
	inner join state on state.state_abbreviation = city.state_abbreviation
	where city_name = 'Columbus';
	
-- Write a query to retrieve the names of all the national parks with their state abbreviations.
-- (Some parks will appear more than once in the results, because they cross state boundaries.)
select park_name, state_abbreviation
	from park_state
	join park using (park_id); -- same as on park.park_id = park_state.park_id

-- The park_state table is an associative table that can be used to connect the park and state tables.
-- Modify the previous query to retrieve the names of the states rather than their abbreviations.
select park_name, state_name
	from park_state
	join park using (park_id)
	join state using (state_abbreviation);

-- Modify the previous query to include the name of the state's capital city.
select park_name, state_name, city_name as capital_city_name
	from park_state
	join park using (park_id)
	join state using (state_abbreviation)
	join city on city.city_id = state.capital;
	

-- Modify the previous query to include the area of each park.
select park_name, state_name, city_name as capital_city_name, park.area as park_area
	from park_state
	join park using (park_id)
	join state using (state_abbreviation)
	join city on city.city_id = state.capital;

-- Write a query to retrieve the names and populations of all the cities in the Midwest census region.
select city_name, city.population
	from city
	join state using (state_abbreviation)
	where census_region = 'Midwest';


-- Write a query to retrieve the number of cities in the city table for each state in the Midwest census region.
select state_abbreviation, count(city_id) as number_of_cities
	from city
	join state using (state_abbreviation)
	where census_region = 'Midwest'
	group by state_abbreviation;
	

-- Modify the previous query to sort the results by the number of cities in descending order.
select state_abbreviation, count(city_id) as number_of_cities
	from city
	join state using (state_abbreviation)
	where census_region = 'Midwest'
	group by state_abbreviation
	order by count(city_id) desc;


-- LEFT JOIN aka LEFT OUTER JOIN. Which is almost the same as RIGHT JOIN aka RIGHT OUTER JOIN

-- Write a query to retrieve the state name and the earliest date a park was established in that state (or territory) 
-- for every record in the state table that has park records associated with it.
select state_name, min(date_established) as earliest_date_park_established
	from state
	join park_state using (state_abbreviation)
	join park using (park_id)
	group by state_name
	order by state_name;


-- Modify the previous query so the results include entries for all the records in the state table, 
-- even if they have no park records associated with them.
select state_name, min(date_established) as earliest_date_park_established
	from state
	left join park_state using (state_abbreviation)
	left join park using (park_id)
	group by state_name
	order by state_name;


-- show me all the states that don't have parks
select state_name, min(date_established) as earliest_date_park_established
	from state
	left join park_state using (state_abbreviation)
	left join park using (park_id)
	where park_state.park_id is null
	group by state_name
	order by state_name;

-- using right join, we have to change the order of the tables being joined to acheieve the same results
select state_name, min(date_established) as earliest_date_park_established
	from park
	right join park_state using (park_id)
	right join state using (state_abbreviation)
	where park_state.park_id is null
	group by state_name
	order by state_name;


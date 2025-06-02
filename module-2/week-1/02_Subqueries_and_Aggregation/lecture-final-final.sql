-- CONCATENATING OUTPUTS

-- All city names and their state abbreviation.

select city_name || ', ' || state_abbreviation as city_state_name
	from city;


-- SUBQUERIES

-- List all cities in the western census region
select city_name
	from city
	where state_abbreviation in (select state_abbreviation
									from state
									where census_region = 'West');



-- Get the state name and census region for all states with a national park
select state_name, census_region
	from state
	where state_abbreviation in (select state_abbreviation
									from park_state);



-- Subqueries aren't limited to WHERE clauses, can appear in SELECT list (must return only 1 result)
-- Include state name rather than the state abbreviation while counting the number of cities in each state,
--   ordered from most cities to least.
select city_name, (select state_name from state where state.state_abbreviation = city.state_abbreviation)
	from city
	where population > 1000000
	order by population desc;


-- AGGREGATE FUNCTIONS

-- Average population across all the states. Note the use of alias, common with aggregated values.
select avg(population) as average_population
	from state;


-- Total population in the West and South census regions
select sum(population) as average_population_sw
	from state
	where census_region in ('West', 'South');

-- The number of cities with populations greater than 1 million
select count(population) as total_cities_over_1_million
	from city
	where population > 1000000;
	

-- The number of state nicknames.
select count(state_nickname) as state_nickname_count -- counting a column does not include null values in the count.
	from state;
	
select count(*) as state_count -- counting '*' always returns the total number of rows including null values.
	from state;

-- The area of the smallest and largest parks.
select min(area) as smallest_park_area, max(area) as largest_park_area
	from park;


-- GROUP BY

-- Count the number of cities in each state, ordered from most cities to least.
select state_abbreviation, count(city_id) as count_of_cities
	from city
	group by state_abbreviation
	order by count(city_id) desc;

-- Determine the average park area depending upon whether parks allow camping or not.
select has_camping, avg(area) as average_park_area
	from park
	group by has_camping;


-- Sum of the population of cities in each state ordered by state abbreviation.
select state_abbreviation, sum(population) as total_population
	from city
	group by state_abbreviation
	order by state_abbreviation;

-- The smallest city population in each state ordered by city population.
select state_abbreviation, min(population) as smallest_population
	from city
	group by state_abbreviation
	order by smallest_population;
	

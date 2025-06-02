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


-- Subqueries aren't limited to WHERE clauses, can appear in SELECT list (must return only 1 result)
-- Include state name rather than the state abbreviation while counting the number of cities in each state,
--   ordered from most cities to least.
select city_name, (select state_name from state where state.state_abbreviation = city.state_abbreviation)
	from city
	where population > 1000000
	order by population desc;


-- AGGREGATE FUNCTIONS

-- Average population across all the states. Note the use of alias, common with aggregated values.


-- Total population in the West and South census regions


-- The number of cities with populations greater than 1 million


-- The number of state nicknames.


-- The area of the smallest and largest parks.



-- GROUP BY

-- Count the number of cities in each state, ordered from most cities to least.


-- Determine the average park area depending upon whether parks allow camping or not.


-- Sum of the population of cities in each state ordered by state abbreviation.


-- The smallest city population in each state ordered by city population.


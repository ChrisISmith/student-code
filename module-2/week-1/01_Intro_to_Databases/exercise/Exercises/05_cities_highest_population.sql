-- 5. The name, state abbreviation, and population of the 5 cities with the highest population.
-- (5 rows)

select state_name, state_abbreviation, population
from state
order by population desc
limit 5;
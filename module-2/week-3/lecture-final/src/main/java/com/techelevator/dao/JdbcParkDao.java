package com.techelevator.dao;

import com.techelevator.exception.DaoException;
import com.techelevator.model.Park;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.jdbc.CannotGetJdbcConnectionException;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.support.rowset.SqlRowSet;

import javax.sql.DataSource;
import java.sql.Date;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class JdbcParkDao implements ParkDao {
    private final JdbcTemplate jdbcTemplate;

    public JdbcParkDao(DataSource dataSource) {
        this.jdbcTemplate = new JdbcTemplate(dataSource);
    }

    @Override
    public int getParkCount() {
        // 1. Write the query
        String sql = "select count(park_id) from park;";

        // 2. Execute the query, capture the results
        // 3. Parse the results into an answer

        try {
            Integer count = jdbcTemplate.queryForObject(sql, Integer.class);

            // 4. Return the answer
            return count;
        } catch (CannotGetJdbcConnectionException e) {
            throw new DaoException("Unable to connect to server or database", e);
        }
    }
    
    @Override
    public List<String> getParkNames() {
        String sql = "select park_name from park order by park_name;";

        SqlRowSet results = jdbcTemplate.queryForRowSet(sql);

        List<String> parkNames = new ArrayList<>();

        while (results.next()) {
            String parkName = results.getString("park_name");
            parkNames.add(parkName);
        }

        return parkNames;
    }
    
    @Override
    public Park getRandomPark() {
        String sql =
                "select park_id, park_name, date_established, area, has_camping " +
                "from park " +
                "order by random() " +
                "limit 1;";

        SqlRowSet results = jdbcTemplate.queryForRowSet(sql);

        if (results.next()) {
//            int parkId = results.getInt("park_id");
//            String parkName = results.getString("park_name");
//
//            Date dateEstablishedSql = results.getDate("date_established");
//            LocalDate dateEstablished = null;
//            if (dateEstablishedSql != null) {
//                dateEstablished = dateEstablishedSql.toLocalDate();
//            }
//
//            double area = results.getDouble("area");
//            boolean hasCamping = results.getBoolean("has_camping");
//
//            Park park = new Park();
//            park.setParkId(parkId);
//            park.setParkName(parkName);
//            park.setDateEstablished(dateEstablished);
//            park.setArea(area);
//            park.setHasCamping(hasCamping);

            return mapRowToPark(results);
        }

        return null;
    }

    @Override
    public List<Park> getParksWithCamping() {
        String sql = "select park_id, park_name, date_established, area, has_camping " +
                "from park " +
                "where has_camping is true;";

        SqlRowSet results = jdbcTemplate.queryForRowSet(sql);

        List<Park> parksWithCamping = new ArrayList<>();

        while (results.next()) {
            Park park = mapRowToPark(results);
            parksWithCamping.add(park);
        }

        return parksWithCamping;
    }

    @Override
    public Park getParkById(int parkId) {
        String sql = "select park_id, park_name, date_established, area, has_camping " +
                "from park " +
                "where park_id = ?;";

        SqlRowSet results = jdbcTemplate.queryForRowSet(sql, parkId);

        if (results.next()) {
            return mapRowToPark(results);
        }

        return null;
    }

    @Override
    public List<Park> getParksByState(String stateAbbreviation) {
        String sql = "select park_id, park_name, date_established, area, has_camping " +
                "from park " +
                "where state_abbreviation = ? " +
                "order by park_name;";

        SqlRowSet results = jdbcTemplate.queryForRowSet(sql, stateAbbreviation);

        List<Park> parksWithinState = new ArrayList<>();

        while (results.next()) {
            Park park = mapRowToPark(results);
            parksWithinState.add(park);
        }

        return parksWithinState;
    }

    @Override
    public List<Park> searchParksByName(String name, boolean useWildCard) {
        String sql = "select park_id, park_name, date_established, area, has_camping " +
                "from park " +
                "where park_name ILIKE ? " +
                "order by park_name;";

        if (useWildCard) {
            name = "%" + name + "%";
        }

        SqlRowSet results = jdbcTemplate.queryForRowSet(sql, name);

        List<Park> parks = new ArrayList<>();

        while (results.next()) {
            Park park = mapRowToPark(results);
            parks.add(park);
        }

        return parks;
    }

    @Override
    public Park createPark(Park park) {
        String sql = "" +
                "insert into park (park_name, date_established, area, has_camping) " +
                "values (?,?,?,?) " +
                "returning park_id;";

        try {
            Integer parkId = jdbcTemplate.queryForObject(sql, Integer.class,
                    park.getParkName(), park.getDateEstablished(), park.getArea(), park.getHasCamping());

            if (parkId == null) {
                throw new DaoException("Park was not inserted successfully");
            }

            return getParkById(parkId);
        } catch (CannotGetJdbcConnectionException e) {
            throw new DaoException("Unable to connect to server or database", e);
        } catch (DataIntegrityViolationException e) {
            throw new DaoException("Data integrity violation", e);
        }
    }

    @Override
    public Park updatePark(Park park) {
        String sql =
                "       update park " +
                "       set park_name = ?, " +
                        "   date_established = ?, " +
                        "   area = ?," +
                        "   has_camping = ? " +
                        "where park_id = ?;";

        try {
            int rowsAffected = jdbcTemplate.update(sql, park.getParkName(), park.getDateEstablished(),
                    park.getArea(), park.getHasCamping(), park.getParkId());

            if (rowsAffected == 0) {
                throw new DaoException("Park was not updated successfully");
            }

            return getParkById(park.getParkId());
        } catch (CannotGetJdbcConnectionException e) {
            throw new DaoException("Unable to connect to server or database", e);
        } catch (DataIntegrityViolationException e) {
            throw new DaoException("Data integrity violation", e);
        }
    }

    @Override
    public int deleteParkById(int parkId) {
        String sqlDeleteFromParkState = "delete from park_state where park_id = ?;";
        String sqlDeletePark = "delete from park where park_id = ?;";

        try {
            jdbcTemplate.update(sqlDeleteFromParkState, parkId);
            int parksRemoved = jdbcTemplate.update(sqlDeletePark, parkId);

            return parksRemoved;
        } catch (CannotGetJdbcConnectionException e) {
            throw new DaoException("Unable to connect to server or database", e);
        } catch (DataIntegrityViolationException e) {
            throw new DaoException("Data integrity violation", e);
        }
    }

    @Override
    public void linkParkState(int parkId, String stateAbbreviation) {
        try {
            String sql = "insert into park_state (park_id, state_abbreviation) values (?, ?);";

            jdbcTemplate.update(sql, parkId, stateAbbreviation);
        } catch (CannotGetJdbcConnectionException e) {
            throw new DaoException("Unable to connect to server or database", e);
        } catch (DataIntegrityViolationException e) {
            throw new DaoException("Data integrity violation", e);
        }
    }

    private Park mapRowToPark(SqlRowSet rowSet) {
        Park park = new Park();
        park.setParkId(rowSet.getInt("park_id"));
        park.setParkName(rowSet.getString("park_name"));
        park.setDateEstablished(rowSet.getDate("date_established").toLocalDate());
        park.setArea(rowSet.getDouble("area"));
        park.setHasCamping(rowSet.getBoolean("has_camping"));
        return park;
    }
}

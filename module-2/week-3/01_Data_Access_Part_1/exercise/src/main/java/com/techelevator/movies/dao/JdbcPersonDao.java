package com.techelevator.movies.dao;

import com.techelevator.movies.model.Genre;
import com.techelevator.movies.model.Movie;
import com.techelevator.movies.model.Person;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.support.rowset.SqlRowSet;

import javax.sql.DataSource;
import java.util.ArrayList;
import java.util.List;

public class JdbcPersonDao implements PersonDao {

    private final JdbcTemplate jdbcTemplate;

    public JdbcPersonDao(DataSource dataSource) {
        this.jdbcTemplate = new JdbcTemplate(dataSource);
    }

    @Override
    public List<Person> getPersons() {
        String sql = "select * from person;";

        SqlRowSet results = jdbcTemplate.queryForRowSet(sql);

        List<Person> allPersons = new ArrayList<>();

        while (results.next()) {
            Person person = mapRowToPerson(results);
            allPersons.add(person);
        }

        return allPersons;
    }

    @Override
    public Person getPersonById(int id) {
        Person person = null;
        String sql = "select * from person " +
                "where person_id = ?;";

        SqlRowSet results = jdbcTemplate.queryForRowSet(sql, id);
        if (results.next()) {
            return mapRowToPerson(results);
        }

        return null;
    }

    @Override
    public List<Person> getPersonsByName(String name, boolean useWildCard) {
        String sql = "select * from person " +
                "where person_name ILIKE ?;";

        if (useWildCard) {
            name = "%" + name + "%";
        }

        SqlRowSet results = jdbcTemplate.queryForRowSet(sql, name);

        List<Person> persons = new ArrayList<>();

        while (results.next()) {
            Person person = mapRowToPerson(results);
            persons.add(person);
        }

        return persons;
    }

    @Override
    public List<Person> getPersonsByCollectionName(String collectionName, boolean useWildCard) {

        String sql = "SELECT * FROM person " +
            "JOIN movie ON person.person_id = movie.director_id " +
            "JOIN collection ON collection.collection_id = movie.collection_id " +
            "WHERE collection_name ILIKE ?;";

        if (useWildCard) {
        collectionName = "%" + collectionName + "%";
        }

        SqlRowSet results = jdbcTemplate.queryForRowSet(sql, collectionName);

        List<Person> persons = new ArrayList<>();

        while (results.next()) {
            Person person = mapRowToPerson(results);
            persons.add(person);
        }

        return persons;
    }

    private Person mapRowToPerson(SqlRowSet rowSet) {
        Person person = new Person();
        person.setId(rowSet.getInt("person_id"));
        person.setName(rowSet.getString("person_name"));
        person.setBirthday(rowSet.getDate("birthday").toLocalDate());
        person.setDeathDate(rowSet.getDate("deathday").toLocalDate());
        person.setBiography(rowSet.getString("biography"));
        person.setProfilePath(rowSet.getString("profile_path"));
        person.setHomePage(rowSet.getString("home_page"));
        return person;
    }

}

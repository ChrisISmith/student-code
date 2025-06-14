package com.techelevator.movies.dao;

import com.techelevator.movies.model.Genre;
import com.techelevator.movies.model.Movie;
import com.techelevator.movies.model.Person;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.support.rowset.SqlRowSet;

import javax.sql.DataSource;
import java.util.ArrayList;
import java.util.List;

public class JdbcMovieDao implements MovieDao {

    private final JdbcTemplate jdbcTemplate;

    public JdbcMovieDao(DataSource dataSource) {
        this.jdbcTemplate = new JdbcTemplate(dataSource);
    }

    @Override
    public List<Movie> getMovies() {

        String sql = "select * from movie;";

        SqlRowSet results = jdbcTemplate.queryForRowSet(sql);

        List<Movie> allMovies = new ArrayList<>();

        while (results.next()) {
            Movie movie = mapRowToMovie(results);
            allMovies.add(movie);
        }

        return allMovies;
    }


    @Override
    public Movie getMovieById(int id) {
        Movie movie = null;
        String sql = "select * from movie " +
                "where movie_id = ?;";

        SqlRowSet results = jdbcTemplate.queryForRowSet(sql, id);
        if (results.next()) {
            return mapRowToMovie(results);
        }

        return null;
    }

    @Override
    public List<Movie> getMoviesByTitle(String title, boolean useWildCard) {

        String sql = "select * from movie " +
                "where title ILIKE ?;";

        if (useWildCard) {
            title = "%" + title + "%";
        }

        SqlRowSet results = jdbcTemplate.queryForRowSet(sql, title);

        List<Movie> movies = new ArrayList<>();

        while (results.next()) {
            Movie movie = mapRowToMovie(results);
            movies.add(movie);
        }

        return movies;
    }

    @Override
    public List<Movie> getMoviesByDirectorNameAndBetweenYears(String directorName, int startYear,
                                                              int endYear, boolean useWildCard) {
        String sql = "SELECT * FROM movie " +
                "JOIN person ON person.person_id = movie.director_id " +
                "WHERE person.person_name ILIKE ? AND release_date BETWEEN ? AND ?;";

        if (useWildCard) {
            directorName = "%" + directorName + "%";
        }

        SqlRowSet results = jdbcTemplate.queryForRowSet(sql, directorName);

        List<Movie> movies = new ArrayList<>();

        while (results.next()) {
            Movie movie = mapRowToMovie(results);
            movies.add(movie);
        }

        return movies;
    }

    private Movie mapRowToMovie(SqlRowSet rowSet) {
        Movie movie = new Movie();
        movie.setId(rowSet.getInt("movie_id"));
        movie.setTitle(rowSet.getString("title"));
        movie.setOverview(rowSet.getString("overview"));
        movie.setTagline(rowSet.getString("tagline"));
        movie.setPosterPath(rowSet.getString("poster_path"));
        movie.setHomePage(rowSet.getString("home_page"));
        movie.setReleaseDate(rowSet.getDate("release_date").toLocalDate());
        movie.setLengthMinutes(rowSet.getInt("length_minutes"));
        movie.setDirectorId(rowSet.getInt("director_id"));
        movie.setCollectionId(rowSet.getInt("collection_id"));
        return movie;
    }

}

package com.techelevator.movies.dao;

import com.techelevator.movies.model.Collection;
import com.techelevator.movies.model.Genre;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.support.rowset.SqlRowSet;

import javax.sql.DataSource;
import java.util.ArrayList;
import java.util.List;

public class JdbcGenreDao implements GenreDao {

    private final JdbcTemplate jdbcTemplate;

    public JdbcGenreDao(DataSource dataSource) {
        this.jdbcTemplate = new JdbcTemplate(dataSource);
    }

    @Override
    public List<Genre> getGenres() {
        String sql = "select genre_id, genre_name from genre;";

        SqlRowSet results = jdbcTemplate.queryForRowSet(sql);

        List<Genre> allGenres = new ArrayList<>();

        while (results.next()) {
            Genre genre = mapRowToGenre(results);
            allGenres.add(genre);
        }

        return allGenres;
    }

    @Override
    public Genre getGenreById(int id) {
        Genre genre = null;
        String sql = "select genre_id, genre_name " +
                "from genre " +
                "where genre_id = ?;";

        SqlRowSet results = jdbcTemplate.queryForRowSet(sql, id);
        if (results.next()) {
            return mapRowToGenre(results);
        }


        return null;
    }

    @Override
    public List<Genre> getGenresByName(String name, boolean useWildCard) {
        String sql = "select genre_id, genre_name " +
                "from genre " +
                "where genre_name ILIKE ?;";

        if (useWildCard) {
            name = "%" + name + "%";
        }

        SqlRowSet results = jdbcTemplate.queryForRowSet(sql, name);

        List<Genre> genres = new ArrayList<>();

        while (results.next()) {
            Genre genre = mapRowToGenre(results);
            genres.add(genre);
        }

        return genres;
    }

    private Genre mapRowToGenre(SqlRowSet rowSet) {
        Genre genre = new Genre();
        genre.setId(rowSet.getInt("genre_id"));
        genre.setName(rowSet.getString("genre_name"));
        return genre;
    }
}

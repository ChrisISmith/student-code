package com.techelevator.movies.dao;

import com.techelevator.movies.model.Collection;
import org.springframework.jdbc.CannotGetJdbcConnectionException;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.support.rowset.SqlRowSet;

import javax.sql.DataSource;
import java.util.ArrayList;
import java.util.List;

public class JdbcCollectionDao implements CollectionDao{

    private final JdbcTemplate jdbcTemplate;

    public JdbcCollectionDao(DataSource dataSource) {
        this.jdbcTemplate = new JdbcTemplate(dataSource);
    }

    @Override
    public List<Collection> getCollections() {

        String sql = "select collection_id, collection_name from collection;";

        SqlRowSet results = jdbcTemplate.queryForRowSet(sql);

        List<Collection> allCollections = new ArrayList<>();

            while (results.next()) {
                Collection collection = mapRowToCollection(results);
                allCollections.add(collection);
            }

        return allCollections;
    }

    @Override
    public Collection getCollectionById(int id) {
        Collection collection = null;
        String sql = "select collection_id, collection_name " +
        "from collection " +
        "where collection_id = ?;";

        SqlRowSet results = jdbcTemplate.queryForRowSet(sql, id);
        if (results.next()) {
            return mapRowToCollection(results);
        }
        return null;
    }

    @Override
    public List<Collection> getCollectionsByName(String name, boolean useWildCard) {
        String sql = "select collection_id, collection_name " +
        "from collection " +
        "where collection_name ILIKE ?;";

        if (useWildCard) {
            name = "%" + name + "%";
        }

        SqlRowSet results = jdbcTemplate.queryForRowSet(sql, name);

        List<Collection> collections = new ArrayList<>();

        while (results.next()) {
            Collection collection = mapRowToCollection(results);
            collections.add(collection);
        }

        return collections;
    }
    private Collection mapRowToCollection(SqlRowSet rowSet) {
        Collection collection = new Collection();
        collection.setId(rowSet.getInt("collection_id"));
        collection.setName(rowSet.getString("collection_name"));
        return collection;
    }
}

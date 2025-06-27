package com.techelevator.ssgeek.dao;

import com.techelevator.ssgeek.exception.DaoException;
import com.techelevator.ssgeek.model.Sale;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.jdbc.CannotGetJdbcConnectionException;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.support.rowset.SqlRowSet;

import javax.sql.DataSource;

import java.util.ArrayList;
import java.util.List;

public class JdbcSaleDao implements SaleDao {

    private final JdbcTemplate jdbcTemplate;

    public JdbcSaleDao(DataSource dataSource) {
        this.jdbcTemplate = new JdbcTemplate(dataSource);
    }

    @Override
    public Sale getSaleById(int saleId) {
        Sale sale = null;
        String sql = "SELECT sale_id, customer_id, sale_date, ship_date " +
                "FROM sale " +
                "WHERE sale_id = ?;";
        try {
            SqlRowSet results = jdbcTemplate.queryForRowSet(sql, saleId);
            if (results.next()) {
                sale = mapRowToSale(results);
            }
        } catch (CannotGetJdbcConnectionException e) {
            throw new DaoException("Unable to connect to server or database", e);
        }
        return sale;
    }
    @Override
    public List<Sale> getUnshippedSales() {
        List<Sale> sales = new ArrayList<>();
        String sql = "SELECT sale_id, customer_id, sale_date, ship_date " +
                "FROM sale " +
                "WHERE ship_date IS NULL " +
                "ORDER BY sale_id ;";
        try {
            SqlRowSet results = jdbcTemplate.queryForRowSet(sql);
            while (results.next()) {
                sales.add(mapRowToSale(results));
            }
        } catch (CannotGetJdbcConnectionException e) {
            throw new DaoException("Unable to connect to server or database", e);
        }
        return sales;
    }

    @Override
    public List<Sale> getSalesByCustomerId(int customerId) {
        List<Sale> sales = new ArrayList<>();
        String sql = "SELECT sale_id, customer_id, sale_date, ship_date " +
                "FROM sale " +
                "WHERE customer_id == ? " +
                "ORDER BY sale_id ;";
        try {
            SqlRowSet results = jdbcTemplate.queryForRowSet(sql);
            while (results.next()) {
                sales.add(mapRowToSale(results));
            }
        } catch (CannotGetJdbcConnectionException e) {
            throw new DaoException("Unable to connect to server or database", e);
        }
        return sales;
    }

    @Override
    public List<Sale> getSalesByProductId(int productId) {
        List<Sale> sales = new ArrayList<>();
        String sql = "SELECT sale_id, customer_id, sale_date, ship_date " +
                "FROM sale " +
                "JOIN line_item ON sale.sale_id = line_item.sale_id " +
                "WHERE product_id == ? " +
                "ORDER BY sale_id ;";
        try {
            SqlRowSet results = jdbcTemplate.queryForRowSet(sql);
            while (results.next()) {
                sales.add(mapRowToSale(results));
            }
        } catch (CannotGetJdbcConnectionException e) {
            throw new DaoException("Unable to connect to server or database", e);
        }
        return sales;
    }

    @Override
    public Sale createSale(Sale newSale) {
        Sale incertSale;
        String sql = "INSERT INTO sale (customer_id, sale_date, ship_date) " +
                "VALUES (?,?,?) RETURNING sale_id;";
        try {
            int newSaleId = jdbcTemplate.queryForObject(sql, int.class, newSale.getCustomerId(),
                    newSale.getSaleDate(), newSale.getShipDate());

            incertSale = getSaleById(newSaleId);
        } catch (CannotGetJdbcConnectionException e) {
            throw new DaoException("Unable to connect to server or database", e);
        } catch (DataIntegrityViolationException e) {
            throw new DaoException("Data integrity violation", e);
        }
        return incertSale;
    }

    @Override
    public Sale updateSale(Sale updatedSale) {
        Sale updateToSale = null;
        String sql = "UPDATE sale SET customer_id = ?, sale_date = ?, ship_date = ? " +
                "Where sale_id = ?;";
        try {
            int numberOfRows = jdbcTemplate.update(sql, updatedSale.getCustomerId(), updatedSale.getSaleDate(),
                    updatedSale.getShipDate(), updatedSale.getSaleId());

            if (numberOfRows == 0) {
                throw new DaoException("Zero rows affected, expected at least one");
            } else {
                updateToSale = getSaleById(updatedSale.getCustomerId());
            }
        }catch (CannotGetJdbcConnectionException e) {
            throw new DaoException("Unable to connect to server or database", e);
        } catch (DataIntegrityViolationException e) {
            throw new DaoException("Data integrity violation", e);
        }
        return updateToSale;
    }

    @Override
    public int deleteSaleById(int saleId) {
        int numberOfRows = 0;
        String sql1 = "DELETE FROM line_item WHERE sale_id = ?;";
        String sql2 = "DELETE FROM sale WHERE sale_id = ?;";
        try {
            jdbcTemplate.update(sql1, saleId);
            numberOfRows = jdbcTemplate.update(sql2, saleId);
        } catch (CannotGetJdbcConnectionException e) {
            throw new DaoException("Unable to connect to server or database", e);
        } catch (DataIntegrityViolationException e) {
            throw new DaoException("Data integrity violation", e);
        }
        return numberOfRows;
    }

    private Sale mapRowToSale(SqlRowSet rowSet) {
        Sale sale = new Sale();
        sale.setSaleId(rowSet.getInt("sale_id"));
        sale.setCustomerId(rowSet.getInt("customer_id"));
        sale.setSaleDate(rowSet.getDate("sale_date").toLocalDate());
        sale.setShipDate(rowSet.getDate("ship_date").toLocalDate());
        return sale;
    }

}

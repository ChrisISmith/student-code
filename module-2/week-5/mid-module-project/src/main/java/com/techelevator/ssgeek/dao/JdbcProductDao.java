package com.techelevator.ssgeek.dao;


import com.techelevator.ssgeek.exception.DaoException;
import com.techelevator.ssgeek.model.Product;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.jdbc.CannotGetJdbcConnectionException;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.support.rowset.SqlRowSet;

import javax.sql.DataSource;

import java.util.ArrayList;
import java.util.List;
public class JdbcProductDao implements ProductDao {

    private final JdbcTemplate jdbcTemplate;

    public JdbcProductDao(DataSource dataSource) {
        this.jdbcTemplate = new JdbcTemplate(dataSource);
    }

    @Override
    public Product getProductById(int productId) {
        Product product = null;
        String sql = "SELECT product_id, name, description, price, image_name " +
                "FROM product " +
                "WHERE product_id = ?;";
        try {
            SqlRowSet results = jdbcTemplate.queryForRowSet(sql, productId);
            if (results.next()) {
                product = mapRowToProduct(results);
            }
        } catch (CannotGetJdbcConnectionException e) {
            throw new DaoException("Unable to connect to server or database", e);
        }
        return product;
    }

    @Override
    public List<Product> getProducts() {
        List<Product> products = new ArrayList<>();
        String sql = "SELECT product_id, name, description, price, image_name " +
                "FROM product " +
                "ORDER BY product_id = ?;";
        try {
            SqlRowSet results = jdbcTemplate.queryForRowSet(sql);
            while (results.next()) {
                products.add(mapRowToProduct(results));
            }
        } catch (CannotGetJdbcConnectionException e) {
            throw new DaoException("Unable to connect to server or database", e);
        }
        return products;
    }

    public List<Product> getProductsWithNoSales() {
        List<Product> noSale = new ArrayList<>();
        String sql = "SELECT product_id, name, description, price, image_name " +
                "FROM product " +
                "LEFT JOIN line_item ON product.product_id = line_item.product_id " + "JOIN sale ON sale.sale_id = line_item.sale_id " +
                "WHERE sale_id IS NULL " +
                "ORDER BY product_id  ;";
        try {
            SqlRowSet results = jdbcTemplate.queryForRowSet(sql);
            while (results.next()) {
                noSale.add(mapRowToProduct(results));
            }
        } catch (CannotGetJdbcConnectionException e) {
            throw new DaoException("Unable to connect to server or database", e);
        }
        return noSale;
    }




    @Override
    public Product createProduct(Product newProduct) {
        Product incertProduct;
        String sql = "INSERT INTO customer (name, description, price, image_name) " +
                "VALUES (?,?,?,?) RETURNING product_id;";
        try {
            int newCustomerId = jdbcTemplate.queryForObject(sql, int.class, newProduct.getName(),
                    newProduct.getDescription(), newProduct.getPrice(), newProduct.getImageName());

            incertProduct = getProductById(newCustomerId);
        } catch (CannotGetJdbcConnectionException e) {
            throw new DaoException("Unable to connect to server or database", e);
        } catch (DataIntegrityViolationException e) {
            throw new DaoException("Data integrity violation", e);
        }
        return incertProduct;
    }

        @Override
        public Product updateProduct(Product updatedProduct) {
            Product updateToProduct = null;
            String sql = "UPDATE product SET name = ?, description = ?, price = ?, image_name = ? " +
                    "Where product_id = ?;";
            try {
                int numberOfRows = jdbcTemplate.update(sql, updatedProduct.getName(), updatedProduct.getDescription(),
                        updatedProduct.getPrice(), updatedProduct.getImageName(), updatedProduct.getProductId());

                if (numberOfRows == 0) {
                    throw new DaoException("Zero rows affected, expected at least one");
                } else {
                    updateToProduct = getProductById(updatedProduct.getProductId());
                }
            }catch (CannotGetJdbcConnectionException e) {
                throw new DaoException("Unable to connect to server or database", e);
            } catch (DataIntegrityViolationException e) {
                throw new DaoException("Data integrity violation", e);
            }
                return updateToProduct;

        }

    @Override
    public int deleteProductById(int productId) {
        int numberOfRows = 0;
        String sql1 = "DELETE FROM line_item WHERE product_id = ?;";
        String sql2 = "DELETE FROM product WHERE product_id = ?;";
        try {
            jdbcTemplate.update(sql1, productId);
            numberOfRows = jdbcTemplate.update(sql2, productId);
        } catch (CannotGetJdbcConnectionException e) {
            throw new DaoException("Unable to connect to server or database", e);
        } catch (DataIntegrityViolationException e) {
            throw new DaoException("Data integrity violation", e);
        }
        return numberOfRows;
    }

        private Product mapRowToProduct(SqlRowSet rowSet) {        Product product = new Product();
        product.setProductId(rowSet.getInt("product_id"));
        product.setName(rowSet.getString("name"));
        product.setDescription(rowSet.getString("description"));
        product.setPrice(rowSet.getBigDecimal("price"));
        product.setImageName(rowSet.getString("image_name"));
        return product;
    }
}

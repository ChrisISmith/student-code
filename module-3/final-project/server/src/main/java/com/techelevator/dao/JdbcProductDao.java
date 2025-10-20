package com.techelevator.dao;


import com.techelevator.exception.DaoException;
import com.techelevator.model.Product;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.jdbc.CannotGetJdbcConnectionException;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.support.rowset.SqlRowSet;
import org.springframework.stereotype.Component;

import javax.sql.DataSource;

import java.util.ArrayList;
import java.util.List;
@Component
public class JdbcProductDao implements ProductDao {

    private final JdbcTemplate jdbcTemplate;


    public JdbcProductDao(DataSource dataSource) {
        this.jdbcTemplate = new JdbcTemplate(dataSource);
    }

    @Override
    public Product getProductById(int productId) {
        Product product = null;
        String sql = "SELECT product_id, product_sku, name, description, price, image_name " +
                "FROM products " +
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
    public List<Product> getProductsByName(String name, boolean useWildCard) {
        List<Product> products = new ArrayList<>();
        String sql = "SELECT product_id, product_sku, name, description, price, image_name " +
                "FROM products " +
                "WHERE name ILIKE ?;";
        try {
            if (useWildCard) {
                name = "%" + name + "%";
            }
            SqlRowSet results = jdbcTemplate.queryForRowSet(sql, name);
            while (results.next()) {
                Product product = mapRowToProduct(results);
                products.add(product);
            }
        } catch (CannotGetJdbcConnectionException e) {
            throw new DaoException("Unable to connect to server or database", e);
        }
        return products;
    }



    @Override
    public List<Product> getProductsByProductSku(String productSku, boolean useWildCard) {
        List<Product> products = new ArrayList<>();
        String sql = "SELECT product_id, product_sku, name, description, price, image_name " +
                "FROM products " +
                "WHERE product_sku ILIKE ?;";
        try {
            if (useWildCard) {
                productSku = "%" + productSku + "%";
            }
            SqlRowSet results = jdbcTemplate.queryForRowSet(sql, productSku);
            while (results.next()) {
                Product product = mapRowToProduct(results);
                products.add(product);
            }

        } catch (CannotGetJdbcConnectionException e) {
            throw new DaoException("Unable to connect to server or database", e);
        }
        return products;
    }

    @Override
    public List<Product> getProducts() {
        List<Product> products = new ArrayList<>();
        String sql = "SELECT product_id, product_sku, name, description, price, image_name " +
                "FROM products " +
                "ORDER BY product_id ;";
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






    @Override
    public Product createProduct(Product newProduct) {
        Product incertProduct;
        String sql = "INSERT INTO products (product_sku, name, description, price, image_name) " +
                "VALUES (?,?,?,?,?) RETURNING product_id;";
        try {
            int newProductId = jdbcTemplate.queryForObject(sql, int.class, newProduct.getProductSku(), newProduct.getName(),
                    newProduct.getDescription(), newProduct.getPrice(), newProduct.getImageName());

            incertProduct = getProductById(newProductId);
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
        String sql = "UPDATE products SET product_sku = ?, name = ?, description = ?, price = ?, image_name = ? " +
                "Where product_id = ?;";
        try {
            int numberOfRows = jdbcTemplate.update(sql, updatedProduct.getProductSku(), updatedProduct.getName(), updatedProduct.getDescription(),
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

    private Product mapRowToProduct(SqlRowSet rowSet) {        Product product = new Product();
        product.setProductId(rowSet.getInt("product_id"));
        product.setProductSku(rowSet.getString("product_sku"));
        product.setName(rowSet.getString("name"));
        product.setDescription(rowSet.getString("description"));
        product.setPrice(rowSet.getBigDecimal("price"));
        product.setImageName(rowSet.getString("image_name"));
        return product;
    }
}

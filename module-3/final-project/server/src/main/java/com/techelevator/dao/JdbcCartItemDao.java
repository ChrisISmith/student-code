package com.techelevator.dao;

import com.techelevator.exception.DaoException;
import com.techelevator.model.CartItem;
import com.techelevator.model.Cart;
import com.techelevator.model.Product;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.jdbc.CannotGetJdbcConnectionException;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.support.rowset.SqlRowSet;
import org.springframework.stereotype.Component;

import javax.sql.DataSource;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

@Component
public class JdbcCartItemDao implements CartItemDao {

    List<CartItem> cartItems;
    private static List<Cart> carts = new ArrayList<>();
    private final JdbcTemplate jdbcTemplate;

    public JdbcCartItemDao(DataSource dataSource) {
        this.jdbcTemplate = new JdbcTemplate(dataSource);
    }

    @Override
    public List<CartItem> getCartItems() {
        List<CartItem> cartItems = new ArrayList<>();
        String sql = "SELECT cart_item_id, user_id, name, price, quantity" +
                "FROM carts_items ci" +
                "JOIN products p ON p.product_id = ci.product_id" +
                "WHERE user_id = ?;";
        try {
            SqlRowSet results = jdbcTemplate.queryForRowSet(sql);
            while (results.next()) {
                cartItems.add(mapRowToCartItem(results));
            }
        } catch (CannotGetJdbcConnectionException e) {
            throw new DaoException("Unable to connect to server or database", e);
        }
        return cartItems;
    }

    @Override
    public List<CartItem> getCartItemsByUserId(int userId) {
        List<CartItem> cartItems = new ArrayList<>();
        String sql = "SELECT cart_item_id, user_id, name, price, quantity" +
                "FROM carts_items ci" +
                "JOIN products p ON p.product_id = ci.product_id" +
                "WHERE user_id = ?;";
        try {
            SqlRowSet results = jdbcTemplate.queryForRowSet(sql, userId);
            while (results.next()) {
                cartItems.add(mapRowToCartItem(results));
            }
        } catch (CannotGetJdbcConnectionException e) {
            throw new DaoException("Unable to connect to server or database", e);
        }
        return cartItems;
    }

    @Override
    public CartItem getCartItemByproductId(int productId) {
        CartItem cartItem = null;
        String sql = "SELECT cart_item_id, p.product_id, user_id, name, price, quantity " +
                "FROM carts_items ci " +
                "JOIN products p ON p.product_id = ci.product_id " +
                "WHERE product_id = ?;";
        try {
            SqlRowSet results = jdbcTemplate.queryForRowSet(sql, productId);
            if (results.next()) {
                cartItem = mapRowToCartItem(results);
            }
        } catch (CannotGetJdbcConnectionException e) {
            throw new DaoException("Unable to connect to server or database", e);
        }
        return cartItem;
    }

    @Override
    public CartItem getItemByUserId(int userId) {
        CartItem item = null;
        String sql = "SELECT item_id, user_id, product_id, quantity" +
                "FROM carts_items" +
                "WHERE user_id = ?;";
        try {
            SqlRowSet results = jdbcTemplate.queryForRowSet(sql, userId);
            if (results.next()) {
                item = mapRowToCartItem(results);
            }
        } catch (CannotGetJdbcConnectionException e) {
            throw new DaoException("Unable to connect to server or database", e);
        }
        return item;

    }

    @Override
    public CartItem getCartItemByCartItemId(int CartItemId) {
        CartItem item = null;
        String sql = "SELECT item_id, user_id, product_id, quantity" +
                "FROM carts_items" +
                "WHERE user_id = ?;";
        try {
            SqlRowSet results = jdbcTemplate.queryForRowSet(sql, CartItemId);
            if (results.next()) {
                item = mapRowToCartItem(results);
            }
        } catch (CannotGetJdbcConnectionException e) {
            throw new DaoException("Unable to connect to server or database", e);
        }
        return item;

    }

    @Override
    public CartItem createCartItem(CartItem newCartItem) {
        CartItem cartItemToAdd = null;
        String sql = "INSERT INTO carts_items (user_id, product_id,  quantity) " +
                "VALUES (?,?,?) " +
                "RETURNING cart_item_id;";

        try {
            int cartItemId = jdbcTemplate.queryForObject(sql, int.class, newCartItem.getUserId(),
                    newCartItem.getProductId(), newCartItem.getQuantity());

            cartItemToAdd = getCartItemByCartItemId(cartItemId);
        } catch (CannotGetJdbcConnectionException e) {
            throw new DaoException("Unable to connect to server or database", e);
        } catch (DataIntegrityViolationException e) {
            throw new DaoException("Data integrity violation", e);
        }
        return cartItemToAdd;
    }

    @Override
    public CartItem updateCartItem(CartItem updatedCartItem) {
        CartItem updateToCartItem = null;
        String sql = "UPDATE carts_items SET user_id = ?, product_name = ?, product_price = ?, quantity = ? " +
                "Where cart_item_id = ?;";
        try {
            int numberOfRows = jdbcTemplate.update(sql, updatedCartItem.getUserId(), updatedCartItem.getProductId(),
                    updatedCartItem.getProductPrice(), updatedCartItem.getQuantity(), updatedCartItem.getCartItemId());

            if (numberOfRows == 0) {
                throw new DaoException("Zero rows affected, expected at least one");
            } else {
                updateToCartItem = getCartItemByCartItemId(updatedCartItem.getCartItemId());
            }
        }catch (CannotGetJdbcConnectionException e) {
            throw new DaoException("Unable to connect to server or database", e);
        } catch (DataIntegrityViolationException e) {
            throw new DaoException("Data integrity violation", e);
        }
        return updateToCartItem;
    }

    @Override
    public void removeItem(int productId){
        try {
            String sql = "DELETE FROM carts_items " +
                    "WHERE product_id = ?;";

            jdbcTemplate.update(sql, productId);
        } catch (DataIntegrityViolationException e) {
            throw new DaoException("Error deleting cartItem " + productId, e);
        }
    }

    @Override
    public void emptyCart(int userId){
        try {
            String sql = "DELETE FROM carts_items " +
                    "WHERE user_id = ?;";

            jdbcTemplate.update(sql, userId);
        } catch (DataIntegrityViolationException e) {
            throw new DaoException("Error deleting cartItem " + userId, e);
        }
    }

    private int nextId() {
        int maxId = 0;
        for (CartItem cartItem : cartItems) {
            if (cartItem.getCartItemId() > maxId) {
                maxId = cartItem.getCartItemId();
            }
        }
        return maxId + 1;
    }



    private CartItem mapRowToCartItem(SqlRowSet rowSet) {
        //cart_item_id, user_id, name, price, quantity
        CartItem cartItem = new CartItem();
        cartItem.setCartItemId(rowSet.getInt("cart_item_id"));
        cartItem.setUserId(rowSet.getInt("user_id"));
        cartItem.setProductId(rowSet.getInt("product_id"));
        cartItem.setProductPrice(rowSet.getBigDecimal("price"));
        cartItem.setQuantity(rowSet.getInt("quantity"));
        return cartItem;
    }



    private int getMaxId() {
        int maxId = 0;
        for (Cart c : carts) {
            if (c.getCartId() > maxId) {
                maxId = c.getCartId();
            }
        }
        return maxId;
    }

    private int getMaxIdPlusOne() {
        return getMaxId() + 1;
    }


}

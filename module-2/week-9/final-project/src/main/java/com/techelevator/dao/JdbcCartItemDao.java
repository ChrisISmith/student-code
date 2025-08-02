package com.techelevator.dao;

import com.techelevator.exception.DaoException;
import com.techelevator.model.CartItem;
import com.techelevator.model.Cart;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.jdbc.CannotGetJdbcConnectionException;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.support.rowset.SqlRowSet;

import javax.sql.DataSource;
import java.util.ArrayList;
import java.util.List;

public class JdbcCartItemDao implements CartItemDao {

    List<CartItem> cartItems;
    private static List<Cart> carts = new ArrayList<>();
    private final JdbcTemplate jdbcTemplate;

    public JdbcCartItemDao(DataSource dataSource) {
        this.jdbcTemplate = new JdbcTemplate(dataSource);
    }

    @Override
    public CartItem getCartItemByCartItemId(int id) {
        for (CartItem cartItem : cartItems) {
            if (cartItem.getCartItemId() == id) {
                return cartItem;
            }
        }
        throw new DaoException("Todo not found");
    }

    @Override
    public Cart getCartByCartId(int id) {
        for (Cart cart : carts) {
            if (cart.getCartId() == id) {
                return cart;
            }
        }
        throw new DaoException("Todo not found");
    }

    @Override
    public List<Cart> getCarts(String username) {
        List<Cart> matchingCarts = new ArrayList<>();
        for (Cart cart : carts) {
            if (cart.getCreatedBy().equals(username) ||
                    (cart.getCollaborators() != null && cart.getCollaborators().contains(username))) {
                matchingCarts.add(cart);
            }
        }
        return matchingCarts;
    }

    @Override
    public List<CartItem> getCartItems(String username) {
        List<CartItem> matchingCartItems = new ArrayList<>();
        for (CartItem cartItem : cartItems) {
            if (cartItem.getCreatedBy().equals(username) ||
                    (cartItem.getCollaborators() != null && cartItem.getCollaborators().contains(username))) {
                matchingCartItems.add(cartItem);
            }
        }
        return matchingCartItems;
    }

    @Override
    public Cart createCart(Cart cart) {
        cart.setCartId(getMaxIdPlusOne());
        this.carts.add(cart);
        return cart;
    }

    @Override
    public List<CartItem> getCartItemByCart(int cartId) {
        return null;
    }

    @Override
    public CartItem getCartItemsByUserId(int userId) {
        return null;
    }

    @Override
    public Cart getCartById(int cartId) {
        for (Cart cart : carts) {
            if (cart.getCartId() == cartId) {
                return cart;
            }
        }
        throw new DaoException("Cart not found");
    }



    @Override
    public int deleteCart(int cartId) {
        Cart cart = getCartById(cartId);
        if (cart != null) {
            carts.remove(cart);
            return 1;
        } else {
            return 0;
        }
    }

    @Override
    public CartItem getCartItemById(int cartItemId) {
        return null;
    }

    @Override
    public List<CartItem> getCartItemsByCart(int cartId) {
        List<Cart> carts = CartItemDao.getCarts();
        boolean cartExists = false;
        for (Cart cart : carts) {
            if (cart.getCartId() == cartId) {
                cartExists = true;
                break;
            }
        }

        if (!cartExists) {
            return null;
        }
        List<CartItem> cartCartItem = new ArrayList<>();
        for (CartItem c : cartItems) {
            if (c.getCartItemId() == cartId) {
                cartCartItem.add(c);
            }
        }
        return cartCartItem;
    }

    @Override
    public CartItem createCartItem(CartItem cartItem) {
        if (cartItem == null){
            throw new DaoException("CartItem is null");
        }
        CartItem newCartItem = new CartItem(nextId(), cartItem.getUserId(), cartItem.getProductId(), cartItem.getProductTotal(), cartItem.getCreatedBy(), cartItem.getCollaborators());
        cartItems.add(newCartItem);
        return newCartItem;
    }

    @Override
    public CartItem updateCartItem(CartItem updatedCartItem) {
        CartItem cartItem = getCartItemByCartItemId(updatedCartItem.getCartItemId());
        if (cartItem == null) {
            throw new DaoException("Cart Item to update not found");
        }

        cartItem.setUserId(updatedCartItem.getUserId());
        cartItem.setProductId(updatedCartItem.getProductId());
        cartItem.setProductTotal(updatedCartItem.getProductTotal());
        cartItem.setCollaborators(updatedCartItem.getCollaborators());
        return cartItem;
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
        CartItem cartItem = new CartItem();
        cartItem.setCartItemId(rowSet.getInt("cart_item_id"));
        cartItem.setUserId(rowSet.getInt("user_id"));
        cartItem.setProductId(rowSet.getInt("product_id"));
        cartItem.setProductTotal(rowSet.getInt("product_total"));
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

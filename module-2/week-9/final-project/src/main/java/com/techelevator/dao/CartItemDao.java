package com.techelevator.dao;

import com.techelevator.model.Cart;
import com.techelevator.model.CartItem;
import com.techelevator.model.Product;

import java.util.List;

public interface CartItemDao {

    CartItem getCartItemByCartItemId(int id);

    Cart getCartByCartId(int id);

    List<Cart> getCarts(String username);

    List<CartItem> getCartItems(String username);

    /**
     * Add a new cart into the datastore.
     *
     * @param cart The Cart object to add.
     * @return The added Cart object with its new id filled in.
     */
    Cart createCart (Cart cart);

    /**
     * Get a list of cart items in the cart datastore.
     *
     * @param cartId The identifier of the cart object.
     * @return The list of CartItem objects the Cart Object.
     */
    List<CartItem> getCartItemByCart(int cartId);

    /**
     * Get  cart items associated with a user, ordered by cart_item_id.
     * @param userId The id of the user to get cart items from.
     * @return All cart items for a user as CartItem objects in a List.
     */
    CartItem getCartItemsByUserId(int userId);

    List<CartItem> getCartItemsByCart(int cartId);

    /**
     * Add a new cartitem into the datastore.
     *
     * @param newCartItem The CartItem object to add.
     * @return The added CartItem object with its new id filled in.
     */
    CartItem createCartItem(CartItem newCartItem);

    /**
     * Update a cart item in the cart datastore. Only called on cart items that
     * are already in the datastore.
     *
     * @param updatedCartItem The CartItem object to update.
     * @return The updated CartItem object with its new id filled in.
     */
    CartItem updateCartItem(CartItem updatedCartItem);


    Cart getCartById(int cartId);

    /**
     * Delete a cart in the datastore. Only called on cart that
     * are already in the datastore.
     *
     * @param cartId The Cart object to delete.
     */
    int deleteCart(int cartId);

    static List<Cart> getCarts() {
        return null;
    }

    CartItem getCartItemById(int cartItemId);
}

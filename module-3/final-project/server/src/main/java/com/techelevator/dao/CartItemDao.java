package com.techelevator.dao;

import com.techelevator.model.Cart;
import com.techelevator.model.CartItem;

import com.techelevator.model.Product;
import com.techelevator.model.User;

import java.util.List;

public interface CartItemDao {

    /**
     * list of car items in a user cart
     */
    List<CartItem> getCartItems();

    /**
     * Get list of cart items in users cart by cart_item_id.
     * @param userId The id of the user to get cart items from.
     * @return All cart items for a user as CartItem objects in a List.
     */
    List<CartItem> getCartItemsByUserId(int userId);

    /**
     * get a specific item in a user cart by its ID
     */
    CartItem getCartItemByproductId(int productId);

    CartItem getCartItemByCartItemId(int cartItemId);

    /**
     * Add a new cart item into the user cart.
     *
     * @param newCartItem The CartItem object to add.
     * @return The added CartItem object with its new id filled in.
     */
    CartItem createCartItem(CartItem newCartItem);

    /**
     * create a new cart item and add it to a user cart
     */

    /**
     * Update a cart item quantity in the cart  Only called on cart items that
     * are already in the datastore.
     *
     * @param updatedCartItem The CartItem object to update.
     * @return The updated CartItem object with its new id filled in.
     */
    CartItem updateCartItem(CartItem updatedCartItem);

    CartItem getItemByUserId(int userId);

    void removeItem(int productId);

    void emptyCart(int userId);


}

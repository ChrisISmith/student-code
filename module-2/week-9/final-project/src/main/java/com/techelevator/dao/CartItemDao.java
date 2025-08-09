package com.techelevator.dao;

import com.techelevator.model.Cart;
import com.techelevator.model.CartItem;
import com.techelevator.model.Item;
import com.techelevator.model.Product;

import java.util.List;

public interface CartItemDao {

    CartItem getCartItemByCartItemId(int cartItemId);


    List<CartItem> getCartItems();


    CartItem createItem(Item item);



    CartItem getItemByUserId(int userId);
    /**
     * Get  cart items associated with a user, ordered by cart_item_id.
     * @param userId The id of the user to get cart items from.
     * @return All cart items for a user as CartItem objects in a List.
     */
    List<CartItem> getCartItemsByUserId(int userId);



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

    void removeCartItem(int cartItemId);



}

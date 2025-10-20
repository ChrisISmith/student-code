package com.techelevator.controller;

import com.techelevator.dao.CartItemDao;
import com.techelevator.dao.JdbcCartItemDao;
import com.techelevator.dao.UserDao;
import com.techelevator.dao.ProductDao;
import com.techelevator.exception.DaoException;
import com.techelevator.model.CartItem;
import com.techelevator.model.Cart;
import com.techelevator.model.User;
import com.techelevator.model.Product;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.security.Principal;
import java.util.List;

@RequestMapping("/carts_items")
@RestController
@PreAuthorize("isAuthenticated()")
@CrossOrigin
public class CartItemController {


    private CartItemDao cartItemDao;
    private UserDao userDao;


    public CartItemController(CartItemDao cartItemDao, UserDao userDao) {
        this.cartItemDao = cartItemDao;
        this.userDao = userDao;
    }

    @GetMapping()
    @PreAuthorize("hasAnyRole('ADMIN', 'USER')")
    public List<CartItem> getCartItems(){
        return cartItemDao.getCartItems();
    }

    @GetMapping("users/{userId}")
    @PreAuthorize("hasAnyRole('ADMIN', 'USER')")
    public List<CartItem> getCartItemsByUserId(@PathVariable int userId) {
        return cartItemDao.getCartItemsByUserId(userId);
    }

    @GetMapping("carts/{cartItemId}")
    @PreAuthorize("hasAnyRole('ADMIN', 'USER')")
    public CartItem getCartItemByCartItemId(@PathVariable int cartItemId) {
        CartItem cartItem = cartItemDao.getCartItemByCartItemId(cartItemId);
        if (cartItem == null) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "CartItem w/ id, " + cartItemId +", does not exist");
        }
        return cartItem;
    }

    @PostMapping()
    @ResponseStatus(HttpStatus.CREATED)
    @PreAuthorize("hasAnyRole('ADMIN', 'USER')")
    public CartItem createCartItem(@Valid @RequestBody CartItem newCartItem, Principal principal) {
        String usernameOfLoggedInUser = principal.getName();
        int loggedInUserId = userDao.getUserByUsername(usernameOfLoggedInUser).getId();
        newCartItem.setUserId(loggedInUserId); // set the userId to be the logged-in user's  userId


        CartItem createdCartItem = cartItemDao.createCartItem(newCartItem);
        auditLog("create cartItem", createdCartItem.getCartItemId(), principal.getName());

        return createdCartItem;
    }

    @PutMapping("/{cartItemId}")
    @PreAuthorize("hasAnyRole('ADMIN', 'USER')")
    public CartItem updateCartItem(@Valid @PathVariable int cartItemId, @RequestBody CartItem updatedCartItem, Principal principal) {
        updatedCartItem.setCartItemId(cartItemId);
        try {
            CartItem storedCartItem = cartItemDao.getItemByUserId(updatedCartItem.getCartItemId());
            String usernameOfLoggedInUser = principal.getName();
            int userIdOfLoggedInUser = userDao.getUserByUsername(usernameOfLoggedInUser).getId();
            if (userIdOfLoggedInUser != storedCartItem.getUserId()) {
                throw new ResponseStatusException(HttpStatus.FORBIDDEN, "You are not permitted to update a CartItem created by another user.");
            }

            return cartItemDao.updateCartItem(updatedCartItem);
        } catch (DaoException e) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "CartItem with id, " + cartItemId + ", was not found");
        }
    }

    @DeleteMapping("/{cartItemId}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    @PreAuthorize("hasAnyRole('ADMIN', 'USER')")
    public void removeItem(@Valid @PathVariable int productId, Principal principal) {
        try {
            CartItem storedCartItem = cartItemDao.getCartItemByproductId(productId);
            String usernameOfLoggedInUser = principal.getName();
            int userIdOfLoggedInUser = userDao.getUserByUsername(usernameOfLoggedInUser).getId();
            if (userIdOfLoggedInUser != storedCartItem.getUserId()) {
                throw new ResponseStatusException(HttpStatus.FORBIDDEN, "You are not permitted to update a CartItem created by another user.");
            }
            cartItemDao.removeItem(productId);
        } catch (DaoException e) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "CartItem was not found");
        }
    }

    @DeleteMapping("/{cartItemId}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    @PreAuthorize("hasAnyRole('ADMIN', 'USER')")
    public void emptyCart(@Valid @PathVariable int userId, Principal principal) {
        try {
            CartItem storedCartItem = cartItemDao.getItemByUserId(userId);
            String usernameOfLoggedInUser = principal.getName();
            int userIdOfLoggedInUser = userDao.getUserByUsername(usernameOfLoggedInUser).getId();
            if (userIdOfLoggedInUser != storedCartItem.getUserId()) {
                throw new ResponseStatusException(HttpStatus.FORBIDDEN, "You are not permitted to update a CartItem created by another user.");
            }
            cartItemDao.removeItem(userId);
        } catch (DaoException e) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "CartItem was not found");
        }
    }




    static private boolean emptyString(String s) {
        // Check if a string is null or empty
        return (s == null || s.trim().length() == 0);
    }

    private void auditLog(String operation, int cartItem, String username) {
        System.out.println(
                "User: " + username + " performed the operation: " + operation + "on carItem: " + cartItem);
    }

}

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
import io.swagger.v3.oas.annotations.parameters.RequestBody;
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
public class CartItemController {


    private CartItemDao cartItemDao;

    public CartItemController(CartItemDao dao) {
        this.cartItemDao = dao;
    }


    @GetMapping("/{user_id}")
    @PreAuthorize("hasAnyRole('ADMIN', 'USER')")
    public CartItem getCartItemsByUserId(@PathVariable int userId, Principal principal) {
        CartItem result = cartItemDao.getCartItemsByUserId(userId);
        if (result == null) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "CartItem not found");
        }
        String username = principal.getName();
        if (!result.getCreatedBy().equals(username) && !result.getCollaborators().contains(username)) {
            throw new ResponseStatusException(HttpStatus.FORBIDDEN, "Not authorized to view this Todo");
        }

        return result;
    }

    @PostMapping()
    @ResponseStatus(HttpStatus.CREATED)
    @PreAuthorize("hasAnyRole('ADMIN', 'USER')")
    public CartItem createCartItem(@Valid @RequestBody CartItem newCartItem, Principal principal) {
        newCartItem.setCreatedBy(principal.getName());
        return cartItemDao.createCartItem(newCartItem);
    }

    @PutMapping("/{cart_item_id}")
    @PreAuthorize("hasAnyRole('ADMIN', 'USER')")
    public CartItem updateCartItem(@RequestBody CartItem newCartItem, @PathVariable int cartItemId, @PathVariable int userId, Principal principal) {
        if (newCartItem.getUserId() != userId) {
            throw new ResponseStatusException(HttpStatus.FORBIDDEN, "You are not permitted to update this.");
        }

        String username = principal.getName();

        CartItem existingCartItem = cartItemDao.getCartItemById(userId);
        if (existingCartItem == null) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Cart item not found.");
        }
        boolean hasAccess = existingCartItem.getCreatedBy().equalsIgnoreCase(username) ||
                existingCartItem.getCollaborators().stream()
                        .anyMatch(collab -> collab.equalsIgnoreCase(username));
        if (!hasAccess) {
            throw new ResponseStatusException(HttpStatus.FORBIDDEN, "You do not have access to update this todo");
        }
        try {
            CartItem updatedCartItem = cartItemDao.updateCartItem(newCartItem);
            return updatedCartItem;
        } catch (DaoException e) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Error updating todo", e);
        }
    }

    @RequestMapping()
    @ResponseStatus(HttpStatus.NO_CONTENT)
    @PreAuthorize("hasAnyRole('ADMIN', 'USER')")
    public void deleteCart(@PathVariable int cartId) {
        cartItemDao.deleteCart(cartId);
    }

}

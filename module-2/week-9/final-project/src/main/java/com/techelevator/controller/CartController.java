package com.techelevator.controller;

import com.techelevator.dao.CartItemDao;
import com.techelevator.dao.ProductDao;
import com.techelevator.model.CartItem;
import com.techelevator.model.Product;
import org.springframework.http.HttpStatus;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;


import java.util.List;


@RestController
@PreAuthorize("isAuthenticated()")
public class CartController {

    private final CartItemDao cartItemDao;

    public CartController(CartItemDao cartItemDao) {
        this.cartItemDao = cartItemDao;
    }

    @RequestMapping("/carts/{cartId}/carts_items")
    public List<CartItem> getItemsInCart(@PathVariable int userId) {
        return cartItemDao.getCartItemsByUserId(userId);
    }

}

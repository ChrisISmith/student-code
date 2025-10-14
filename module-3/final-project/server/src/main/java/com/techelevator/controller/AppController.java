package com.techelevator.controller;

import com.techelevator.dao.CartItemDao;
import com.techelevator.dao.ProductDao;
import com.techelevator.model.CartItem;
import com.techelevator.model.Product;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
@RestController
@CrossOrigin
public class AppController {

    @Autowired
    private ProductDao productDao;
    @Autowired
    private CartItemDao cartItemDao;

    @RequestMapping(path="/products", method= RequestMethod.GET)
    public List<Product> getProducts() {
        return productDao.getProducts();
    }

    @RequestMapping(path="/products/{id}", method= RequestMethod.GET)
    public Product getProduct(@PathVariable int id) {
        return productDao.getProductById(id);
    }

    @RequestMapping(path="/carts_items", method= RequestMethod.GET)
    public List<CartItem> getCartItems() {
        return cartItemDao.getCartItems();
    }

    @RequestMapping(path="/carts_items/{id}", method= RequestMethod.GET)
    public CartItem getCartItem(@PathVariable int id) {
        return cartItemDao.getCartItemByCartItemId(id);
    }

    @RequestMapping(path="/add-carts_items", method= RequestMethod.POST)
    public CartItem addCartItem(@RequestBody CartItem cartItem) {
        return cartItemDao.createCartItem(cartItem);
    }

    @RequestMapping(path="/update-carts_items", method= RequestMethod.PUT)
    public CartItem getCartItem(@RequestBody CartItem cartItem) {
        return cartItemDao.updateCartItem(cartItem);
    }
}

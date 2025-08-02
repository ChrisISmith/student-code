package com.techelevator.model;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

public class Cart {
    private int cartId;
    private int cartItemId;
    private int userId;
    private int productId;
    private int quantity;
    // NOTE: When cart-items are read, the DAO will join to the product table and pull the product name and price
    // to save an additional lookup later.When you display a cart-item, you almost always want to display the
    // product name.
    // You can use this technique for any related field, but product name and price should be enough for now.
    private String productName;
    private BigDecimal price;
    private String createdBy;
    private List<String> collaborators;

    public int getCartId() {
        return cartId;
    }

    public void setCartId(int cartId) {
        this.cartId = cartId;
    }
    public int getCartItemId() {
        return cartItemId;
    }

    public void setCartItemId(int cartItemId) {
        this.cartItemId = cartItemId;
    }

    public int getUserId() {
        return userId;
    }

    public void setUserId(int saleId) {
        this.userId = userId;
    }

    public int getProductId() {
        return productId;
    }

    public void setProductId(int productId) {
        this.productId = productId;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public String getProductName() {
        return productName;
    }

    public void setProductName(String productName) {
        this.productName = productName;
    }

    public BigDecimal getPrice() {
        return price;
    }

    public void setPrice(BigDecimal price) {
        this.price = price;
        this.price.setScale(2);
    }
    public void setCreatedBy(String createdBy) {
        this.createdBy = createdBy;
    }

    public String getCreatedBy() {
        return this.createdBy;
    }
    public BigDecimal getExtendedPrice() {
        return price.multiply(BigDecimal.valueOf(quantity, 0));
    }

    public void setCollaborators(List<String> collaborators) {
        if (collaborators == null) {
            this.collaborators = new ArrayList<String>();
        } else {
            this.collaborators = collaborators;
        }
    }

    public List<String> getCollaborators() {
        return this.collaborators;
    }

    public Cart() {}

    public Cart(int cartId, int cartItemId, int userId, int productId, int quantity, String productName, BigDecimal price, String createdBy, List<String> collaborators) {
        this.cartId = cartId;
        this.cartItemId = cartItemId;
        this.userId = userId;
        this.productId = productId;
        this.quantity = quantity;
        this.productName = productName;
        this.price = price;
        this.price.setScale(2);
        this.createdBy = createdBy;
        setCollaborators(collaborators);
    }
}


package com.techelevator.model;

import jakarta.validation.constraints.NotEmpty;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

public class CartItem {
    private int cartItemId;
    @NotEmpty
    private int userId;
    @NotEmpty
    private String productName;
    @NotEmpty
    private BigDecimal productPrice;
    @NotEmpty
    private int quantity;

    public String getProductName() {
        return productName;
    }

    public void setProductName(String productName) {
        this.productName = productName;
    }

    public BigDecimal getProductPrice() {
        return productPrice;
    }

    public void setProductPrice(BigDecimal productPrice) {
        this.productPrice = productPrice;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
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



    public int getProductTotal() {
        return quantity;
    }

    public void setProductTotal(int productTotal) {
        this.quantity = productTotal;
    }




    public CartItem() {
    }

    public CartItem(int cartItemId, int userId, String productName, BigDecimal productPrice, int quantity) {
        this.cartItemId = cartItemId;
        this.userId = userId;
        this.productName = productName;
        this.productPrice = productPrice;
        this.quantity = quantity;

    }

}

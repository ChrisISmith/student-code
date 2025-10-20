package com.techelevator.model;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

public class CartItem {
    private int cartItemId;
    @Min(1)
    private int userId;
    @Min(1)
    private int productId;
    @NotNull
    private BigDecimal productPrice;
    @Min(1)
    private int quantity;

    public int getProductId() {
        return productId;
    }

    public void setProductId(int productId) {
        this.productId = productId;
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

    public void setUserId(int userId) {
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

    public CartItem(int cartItemId, int userId, int productId, BigDecimal productPrice, int quantity) {
        this.cartItemId = cartItemId;
        this.userId = userId;
        this.productId = productId;
        this.productPrice = productPrice;
        this.quantity = quantity;

    }

}

package com.techelevator.model;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

public class CartItem {
    private int cartItemId;
    private int userId;
    private int productId;
    private int productTotal;
    private String createdBy;
    private List<String> collaborators;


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

    public int getProductTotal() {
        return productTotal;
    }

    public void setProductTotal(int productTotal) {
        this.productTotal = productTotal;
    }

    public void setCreatedBy(String createdBy) {
        this.createdBy = createdBy;
    }

    public String getCreatedBy() {
        return this.createdBy;
    }

    public List<String> getCollaborators() {
        return this.collaborators;
    }

    public void setCollaborators(List<String> collaborators) {
        if (collaborators == null) {
            this.collaborators = new ArrayList<String>();
        } else {
            this.collaborators = collaborators;
        }
    }

    public CartItem() {
    }

    public CartItem(int cartItemId, int userId, int productId, int productTotal, String createdBy, List<String> collaborators) {
        this.cartItemId = cartItemId;
        this.userId = userId;
        this.productId = productId;
        this.productTotal = productTotal;
        this.createdBy = createdBy;
        setCollaborators(collaborators);
    }

    @Override
    public String toString() {
        return "Cart Item{" +
                "id-" + cartItemId +
                ", product='" + productId + '\'' +
                '}';
    }


}

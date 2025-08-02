package com.techelevator.dao;


import com.techelevator.model.Product;

import java.util.List;

public interface ProductDao {

    /**
     * Get a product from the datastore that has the given id.
     * If the id is not found, return null.
     *
     * @param productId The id of the product.
     * @return A filled out Product object, or null if the id is invalid.
     */
    Product getProductById(int productId);

    /**
     * Get a product from the datastore that has the given name.
     * If the name is not found, return null.
     *
     * @param name The name of the product.
     * @return A filled out Product object, or null if the name is invalid.
     */
    List<Product> getProductsByName(String name, boolean useWildCard);

    /**
     * Get a product from the datastore that has the given product sku.
     * If the name is not found, return null.
     *
     * @param productSku The product sku of the product.
     * @return A filled out Product object, or null if the product sku is invalid.
     */
    List<Product> getProductsByProductSku(String productSku, boolean useWildCard);



    /**
     * Get all products from the datastore, ordered by product_id.
     *
     * @return All products as Product objects in a List.
     */
    List<Product> getProducts();



    /**
     * Add a new product into the datastore.
     *
     * @param newProduct The Product object to add.
     * @return The added Product object with its new id filled in.
     */
    Product createProduct(Product newProduct);

    /**
     * Update a product in the datastore. Only called on products that
     * are already in the datastore.
     *
     * @param updatedProduct The Product object to update.
     * @return The updated Product object with its new id filled in.
     */
    Product updateProduct(Product updatedProduct);

    /**
     * Remove a product from the datastore.
     *
     * @param productId The id of the product to remove. If the id doesn't exist, no error will occur.
     * @return The number of rows deleted.
     */
    int deleteProductById(int productId);

}

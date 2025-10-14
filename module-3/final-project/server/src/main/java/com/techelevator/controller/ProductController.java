package com.techelevator.controller;

import com.techelevator.dao.ProductDao;
import com.techelevator.dao.UserDao;
import com.techelevator.model.Product;
import org.springframework.http.HttpStatus;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RequestMapping("/products")
@RestController
@PreAuthorize("isAuthenticated()")
public class ProductController {




    private ProductDao productDao;

    public ProductController(ProductDao productDao) {
        this.productDao = productDao;
    }


    @GetMapping()
    @PreAuthorize("permitAll")
    public List<Product> getProducts(@RequestParam(required = false) String name,
                                     @RequestParam(required = false) String productSku){
        if (emptyString(name) && emptyString(productSku)) {
            return productDao.getProducts();
        }
        if (emptyString(name)) {
            return productDao.getProductsByProductSku(productSku,true);
        }
        if (emptyString(productSku)) {
            return productDao.getProductsByName(name, true);
        }
        else return null;
    }


    @GetMapping("/{id}")
    @PreAuthorize("permitAll")
    public Product getProductById(int productId) {
        return productDao.getProductById(productId);
    }

    static private boolean emptyString(String s) {
        // Check if a string is null or empty
        return (s == null || s.trim().length() == 0);
    }
}

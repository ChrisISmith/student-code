package com.techelevator.controller;

import com.techelevator.dao.ProductDao;
import com.techelevator.dao.UserDao;
import com.techelevator.exception.DaoException;
import com.techelevator.model.CartItem;
import com.techelevator.model.Product;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.security.Principal;
import java.util.List;

@RequestMapping("/product")
@RestController
@PreAuthorize("isAuthenticated()")
@CrossOrigin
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

    @PutMapping("/update-product")
    @PreAuthorize("hasAnyRole('ADMIN')")
    public Product updateProduct(@RequestBody Product updatedProduct) {
        try {
            return productDao.updateProduct(updatedProduct);
        } catch (DaoException e) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, " Could not update Product");
        }
    }

    @GetMapping("/{id}")
    @PreAuthorize("permitAll")
    public Product getProductById(@PathVariable int id) {
        return productDao.getProductById(id);
    }

    static private boolean emptyString(String s) {
        // Check if a string is null or empty
        return (s == null || s.trim().length() == 0);
    }
}

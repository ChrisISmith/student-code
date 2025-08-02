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
    public List<Product> getProducts(){
        return productDao.getProducts();
    }

    @GetMapping("/{name}")
    @PreAuthorize("permitAll")
    public List<Product> getProductsByName(String name) {
        return productDao.getProductsByName(name,true);
    }

    @GetMapping("/{procuct_sku}")
    @PreAuthorize("permitAll")
    public List<Product> getProductByProductSku(String productSku) {
        return productDao.getProductsByName(productSku,true);
    }


    @GetMapping("/{id}")
    @PreAuthorize("permitAll")
    public Product getProductById(int productId) {
        return productDao.getProductById(productId);
    }
}

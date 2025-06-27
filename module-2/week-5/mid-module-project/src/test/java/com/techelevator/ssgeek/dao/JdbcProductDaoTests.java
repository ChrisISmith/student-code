package com.techelevator.ssgeek.dao;

import com.techelevator.ssgeek.model.Product;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

import java.math.BigDecimal;
import java.util.List;

public class JdbcProductDaoTests extends BaseDaoTest {

    private static final Product PRODUCT_1 = new Product(1, "mug", "for coffee",new BigDecimal(10.05), "ssg_mug.png");
    private static final Product PRODUCT_2 = new Product(2, "pen", "to write", new BigDecimal(2.99), "ssg_pen.png");
    private static final Product PRODUCT_4 = new Product(4, "mouse pad", "for mouse", new BigDecimal(5.99), "ssg_mouse.png");

    private Product testProduct;

    private JdbcProductDao sut;

    @BeforeEach
    public void setup() {
        sut = new JdbcProductDao(dataSource);
        testProduct = new Product(0, "map", "night sky", new BigDecimal(12.50), "ssg_map.png");
    }

    @Test
    public void getProductById_with_valid_id_returns_correct_product() {
        // Arrange

        // Act
        Product retrievedProduct = sut.getProductById(1);
        Product retrievedProduct2 = sut.getProductById(2);

        // Assert
        assertProductsMatch(PRODUCT_1, retrievedProduct);
        assertProductsMatch(PRODUCT_2, retrievedProduct2);
    }

    @Test
    public void getProductById_with_invalid_id_returns_null_product() {
        // Arrange

        // Act
        Product retrievedProduct = sut.getProductById(-1);
        Product retrievedProduct2 = sut.getProductById(234324);

        // Assert
        assertNull(retrievedProduct);
        assertNull(retrievedProduct2);
    }

    private void assertProductsMatch(Product expected, Product actual) {
        assertEquals(expected.getProductId(), actual.getProductId());
        assertEquals(expected.getName(), actual.getName());
        assertEquals(expected.getDescription(), actual.getDescription());
        assertEquals(expected.getPrice(), actual.getPrice());
        assertEquals(expected.getImageName(), actual.getImageName());
    }
}

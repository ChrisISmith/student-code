package com.techelevator.ssgeek.dao;

import com.techelevator.ssgeek.model.Product;
import com.techelevator.ssgeek.model.Sale;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

import java.time.LocalDate;
import java.util.List;

public class JdbcSaleDaoTests extends BaseDaoTest {

    private static final Sale SALE_1 = new Sale(1, 2, LocalDate.parse("2022-04-19"), LocalDate.parse("2022-05-22"),"dave");
    private static final Sale SALE_2 = new Sale(2, 3, LocalDate.parse("2021-06-18"), LocalDate.parse(""), "bob");
    private static final Sale SALE_4 = new Sale(4, 1, LocalDate.parse("2022-01-02"), LocalDate.parse("2022-05-03"), "June");

    private Sale testSale;

    private JdbcSaleDao sut;

    @BeforeEach
    public void setup() {
        sut = new JdbcSaleDao(dataSource);
        testSale = new Sale(0, 2, LocalDate.parse("2021-06-18"), LocalDate.parse("2022-01-20"), "May");
    }

    @Test
    public void getSaleById_with_valid_id_returns_correct_sale() {
        // Arrange

        // Act
        Sale retrievedSale = sut.getSaleById(1);
        Sale retrievedSale2 = sut.getSaleById(2);

        // Assert
        assertSalesMatch(SALE_1, retrievedSale);
        assertSalesMatch(SALE_2, retrievedSale2);
    }

    @Test
    public void getProductById_with_invalid_id_returns_null_sale() {
        // Arrange

        // Act
        Sale retrievedSale = sut.getSaleById(-1);
        Sale retrievedSale2 = sut.getSaleById(234324);

        // Assert
        assertNull(retrievedSale);
        assertNull(retrievedSale2);
    }

    private void assertSalesMatch(Sale expected, Sale actual) {
        assertEquals(expected.getSaleId(), actual.getSaleId());
        assertEquals(expected.getCustomerId(), actual.getCustomerId());
        assertEquals(expected.getSaleDate(), actual.getSaleDate());
        assertEquals(expected.getShipDate(), actual.getShipDate());

    }
}

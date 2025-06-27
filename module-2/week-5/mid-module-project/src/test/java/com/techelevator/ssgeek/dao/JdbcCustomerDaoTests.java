package com.techelevator.ssgeek.dao;

import com.techelevator.ssgeek.model.Customer;
import com.techelevator.ssgeek.model.Sale;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

import java.util.List;

public class JdbcCustomerDaoTests extends BaseDaoTest {

    private static final Customer CUSTOMER_1 = new Customer(1, "Bob Jones", "8111 Tarrytown", "apartment 2", "Dayton", "OH", "45209");
    private static final Customer CUSTOMER_2 = new Customer(2, "Jim Taylor", "8027 Quail St",  "apartment 1", "Mobile", "AL", "21641");
    private static final Customer CUSTOMER_4 = new Customer(4, "Sue Grant", "3050 Denver Rd", " ", "Denver", "CO", "35972");

    private Customer testCustomer;

    private JdbcCustomerDao sut;

    @BeforeEach
    public void setup() {
        sut = new JdbcCustomerDao(dataSource);
        testCustomer = new Customer(0, "Sue Smith", "3050 5th Ave", "Suite 2", "New York", "NY", "59723");
    }

    @Test
    public void getCustomerById_with_valid_id_returns_correct_customer() {
        // Arrange

        // Act
        Customer retrievedCustomer = sut.getCustomerById(1);
        Customer retrievedCustomer2 = sut.getCustomerById(2);

        // Assert
        assertCustomersMatch(CUSTOMER_1, retrievedCustomer);
        assertCustomersMatch(CUSTOMER_2, retrievedCustomer2);
    }

    @Test
    public void getCustomerById_with_invalid_id_returns_null_product() {
        // Arrange

        // Act
        Customer retrievedCustomer = sut.getCustomerById(-1);
        Customer retrievedCustomer2 = sut.getCustomerById(234324);

        // Assert
        assertNull(retrievedCustomer);
        assertNull(retrievedCustomer2);
    }

    private void assertCustomersMatch(Customer expected, Customer actual) {
        assertEquals(expected.getCustomerId(), actual.getCustomerId());
        assertEquals(expected.getName(), actual.getName());
        assertEquals(expected.getStreetAddress1(), actual.getStreetAddress1());
        assertEquals(expected.getStreetAddress2(), actual.getStreetAddress2());
        assertEquals(expected.getCity(), actual.getCity());
        assertEquals(expected.getState(), actual.getState());
        assertEquals(expected.getZipCode(), actual.getZipCode());
    }
}

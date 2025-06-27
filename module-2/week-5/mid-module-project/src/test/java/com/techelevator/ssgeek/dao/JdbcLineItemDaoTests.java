package com.techelevator.ssgeek.dao;

import com.techelevator.ssgeek.model.LineItem;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

import java.math.BigDecimal;
import java.util.List;

public class JdbcLineItemDaoTests extends BaseDaoTest {

    private static final LineItem LineItem_1 = new LineItem(1, 1, 2, 5,"mug",new BigDecimal(10.99));
    private static final LineItem LineItem_2 = new LineItem(2, 1, 3, 10, "pen", new BigDecimal(2.99));
    private static final LineItem LineItem_4 = new LineItem(4, 2, 1, 2, "map", new BigDecimal(12.50));

    private LineItem testLineItem;

    private JdbcLineItemDao sut;

    @BeforeEach
    public void setup() {
        sut = new JdbcLineItemDao(dataSource);
        testLineItem = new LineItem(0, 2, 4, 30, "rug", new BigDecimal(20.00));
    }

    @Test
    public void getLineItemsBySaleId_with_valid_saleId_returns_correct_lineItems() {
        List<LineItem> lineItems = sut.getLineItemsBySaleId(2);
        assertEquals(2, lineItems.size());
        assertLineItemsMatch(LineItem_1, lineItems.get(0), "getCitiesByState for state AA returned incorrect city");
        assertLineItemsMatch(LineItem_4, lineItems.get(1), "getCitiesByState for state AA returned incorrect city");

        lineItems = sut.getLineItemsBySaleId(1);
        assertEquals(1, lineItems.size());
        assertLineItemsMatch(LineItem_2, lineItems.get(0), "getCitiesByState for state BB returned incorrect city");
    }

    @Test
    public void getLineItemsBySaleId_with_invalid_saleId_returns_empty_list() {
        List<LineItem> lineItems = sut.getLineItemsBySaleId(99);
        assertNotNull(lineItems);
        assertEquals(0, lineItems.size(), "");
    }

    private void assertLineItemsMatch(LineItem expected, LineItem actual, String message) {
        assertEquals(expected.getLineItemId(), actual.getLineItemId(), message);
        assertEquals(expected.getSaleId(), actual.getSaleId(), message);
        assertEquals(expected.getProductId(), actual.getProductId(), message);
        assertEquals(expected.getQuantity(), actual.getQuantity(), message);
    }
}

package ca.ulaval.glo2003.domain;

import static org.junit.jupiter.api.Assertions.*;

import java.time.LocalDate;

import org.junit.jupiter.api.Test;

import ca.ulaval.glo2003.domain.model.Sale;

class SaleTest {

    private static final String PRODUCT_ID = "product-123";
    private static final Double PRICE = 99.99;
    private static final String SELLER_ID = "seller-456";

    @Test
    void givenValidData_whenCreateSale_thenIdIsGenerated() {
        LocalDate date = LocalDate.now();

        Sale sale = new Sale(PRODUCT_ID, PRICE, date, SELLER_ID);

        assertNotNull(sale.getId());
        assertFalse(sale.getId().isBlank());
        assertEquals(PRODUCT_ID, sale.getProductId());
        assertEquals(PRICE, sale.getPrice());
        assertEquals(date, sale.getDate());
        assertEquals(SELLER_ID, sale.getSellerId());
    }

    @Test
    void givenDifferentDates_whenCreateSales_thenDatesAreCorrect() {
        LocalDate today = LocalDate.now();
        LocalDate yesterday = today.minusDays(1);

        Sale sale1 = new Sale(PRODUCT_ID, PRICE, today, SELLER_ID);
        Sale sale2 = new Sale(PRODUCT_ID, PRICE, yesterday, SELLER_ID);

        assertEquals(today, sale1.getDate());
        assertEquals(yesterday, sale2.getDate());
    }
}
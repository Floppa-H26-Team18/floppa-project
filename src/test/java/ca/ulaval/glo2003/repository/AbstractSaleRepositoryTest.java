package ca.ulaval.glo2003.repository;

import static org.junit.jupiter.api.Assertions.*;

import java.time.LocalDate;
import java.util.List;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import ca.ulaval.glo2003.domain.model.Sale;
import ca.ulaval.glo2003.domain.repository.SaleRepository;

public abstract class AbstractSaleRepositoryTest {

    protected SaleRepository saleRepository;

    private static final String SELLER_ID_1 = "seller-123";
    private static final String SELLER_ID_2 = "seller-456";
    private static final String PRODUCT_ID = "product-789";
    private static final double PRICE = 99.99;

    protected abstract SaleRepository createRepository();

    @BeforeEach
    void setUp() {
        saleRepository = createRepository();
        saleRepository.clear();
    }

    @Test
    void givenNewSale_whenSave_thenSaleCanBeFound() {
        Sale sale = new Sale(PRODUCT_ID, PRICE, LocalDate.now(), SELLER_ID_1);

        saleRepository.save(sale);
        List<Sale> sales = saleRepository.findBySellerId(SELLER_ID_1);

        assertEquals(1, sales.size());
        assertEquals(sale.getId(), sales.get(0).getId());
    }

    @Test
    void givenMultipleSalesForSameSeller_whenFindBySellerId_thenReturnsAll() {
        Sale sale1 = new Sale(PRODUCT_ID, PRICE, LocalDate.now(), SELLER_ID_1);
        Sale sale2 = new Sale("product-2", 50.0, LocalDate.now(), SELLER_ID_1);

        saleRepository.save(sale1);
        saleRepository.save(sale2);

        List<Sale> sales = saleRepository.findBySellerId(SELLER_ID_1);

        assertEquals(2, sales.size());
    }

    @Test
    void givenNoSalesForSeller_whenFindBySellerId_thenReturnsEmptyList() {
        List<Sale> sales = saleRepository.findBySellerId(SELLER_ID_1);

        assertTrue(sales.isEmpty());
    }

    @Test
    void givenSalesFromDifferentSellers_whenFindBySellerId_thenReturnsOnlyMatching() {
        Sale sale1 = new Sale(PRODUCT_ID, PRICE, LocalDate.now(), SELLER_ID_1);
        Sale sale2 = new Sale(PRODUCT_ID, PRICE, LocalDate.now(), SELLER_ID_2);

        saleRepository.save(sale1);
        saleRepository.save(sale2);

        List<Sale> sales = saleRepository.findBySellerId(SELLER_ID_1);

        assertEquals(1, sales.size());
        assertEquals(SELLER_ID_1, sales.get(0).getSellerId());
    }

    @Test
    void whenClear_thenAllSalesAreRemoved() {
        saleRepository.save(new Sale(PRODUCT_ID, PRICE, LocalDate.now(), SELLER_ID_1));
        saleRepository.save(new Sale(PRODUCT_ID, PRICE, LocalDate.now(), SELLER_ID_2));

        saleRepository.clear();

        assertTrue(saleRepository.findBySellerId(SELLER_ID_1).isEmpty());
        assertTrue(saleRepository.findBySellerId(SELLER_ID_2).isEmpty());
    }
}
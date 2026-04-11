package ca.ulaval.glo2003.service;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

import java.time.LocalDate;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import ca.ulaval.glo2003.application.service.SaleService;
import ca.ulaval.glo2003.domain.exception.ItemNotFoundException;
import ca.ulaval.glo2003.domain.model.Sale;
import ca.ulaval.glo2003.domain.repository.SaleRepository;
import ca.ulaval.glo2003.domain.repository.SellerRepository;

class SaleServiceTest {

    @Mock private SaleRepository saleRepository;
    @Mock private SellerRepository sellerRepository;

    private SaleService saleService;

    private static final String SELLER_ID = "seller-123";
    private static final String PRODUCT_ID = "product-456";
    private static final Double PRICE = 99.99;
    private static final String NON_EXISTING_SELLER = "non-existing";

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
        saleService = new SaleService(saleRepository, sellerRepository);
    }


    @Test
    void givenExistingSeller_whenGetSales_thenReturnsSalesList() {
        Sale sale1 = new Sale(PRODUCT_ID, PRICE, LocalDate.now(), SELLER_ID);
        Sale sale2 = new Sale("product-789", 50.0, LocalDate.now(), SELLER_ID);
        List<Sale> expectedSales = Arrays.asList(sale1, sale2);

        when(sellerRepository.existSeller(SELLER_ID)).thenReturn(true);
        when(saleRepository.findBySellerId(SELLER_ID)).thenReturn(expectedSales);

        List<Sale> result = saleService.getSalesBySellerId(SELLER_ID);

        assertNotNull(result);
        assertEquals(2, result.size());
        verify(saleRepository).findBySellerId(SELLER_ID);
    }

    @Test
    void givenExistingSellerWithNoSales_whenGetSales_thenReturnsEmptyList() {
        when(sellerRepository.existSeller(SELLER_ID)).thenReturn(true);
        when(saleRepository.findBySellerId(SELLER_ID)).thenReturn(Collections.emptyList());

        List<Sale> result = saleService.getSalesBySellerId(SELLER_ID);

        assertNotNull(result);
        assertTrue(result.isEmpty());
        verify(saleRepository).findBySellerId(SELLER_ID);
    }

    @Test
    void givenNonExistingSeller_whenGetSales_thenThrowsItemNotFoundException() {
        when(sellerRepository.existSeller(NON_EXISTING_SELLER)).thenReturn(false);

        ItemNotFoundException exception = assertThrows(
                ItemNotFoundException.class,
                () -> saleService.getSalesBySellerId(NON_EXISTING_SELLER)
        );
        assertTrue(exception.getMessage().contains("Vendeur non trouvé"));
        verify(saleRepository, never()).findBySellerId(any());
    }


    @Test
    void givenExistingSeller_whenAddSale_thenSaleIsSaved() {
        when(sellerRepository.existSeller(SELLER_ID)).thenReturn(true);

        saleService.addSale(SELLER_ID, PRODUCT_ID, PRICE);

        verify(saleRepository).save(any(Sale.class));
    }

    @Test
    void givenExistingSeller_whenAddSale_thenSaleHasCorrectData() {
        when(sellerRepository.existSeller(SELLER_ID)).thenReturn(true);

        saleService.addSale(SELLER_ID, PRODUCT_ID, PRICE);

        verify(saleRepository).save(argThat(sale ->
                sale.getProductId().equals(PRODUCT_ID) &&
                        sale.getPrice().equals(PRICE) &&
                        sale.getSellerId().equals(SELLER_ID) &&
                        sale.getDate() != null
        ));
    }

    @Test
    void givenExistingSeller_whenAddSale_thenDateIsToday() {
        LocalDate today = LocalDate.now();
        when(sellerRepository.existSeller(SELLER_ID)).thenReturn(true);

        saleService.addSale(SELLER_ID, PRODUCT_ID, PRICE);

        verify(saleRepository).save(argThat(sale ->
                sale.getDate().equals(today)
        ));
    }

    @Test
    void givenNonExistingSeller_whenAddSale_thenThrowsItemNotFoundException() {
        when(sellerRepository.existSeller(NON_EXISTING_SELLER)).thenReturn(false);

        ItemNotFoundException exception = assertThrows(
                ItemNotFoundException.class,
                () -> saleService.addSale(NON_EXISTING_SELLER, PRODUCT_ID, PRICE)
        );
        assertTrue(exception.getMessage().contains("Vendeur non trouvé"));
        verify(saleRepository, never()).save(any());
    }

    @Test
    void givenMultipleSalesForSameSeller_whenAddSales_thenAllAreSaved() {
        when(sellerRepository.existSeller(SELLER_ID)).thenReturn(true);

        saleService.addSale(SELLER_ID, PRODUCT_ID, 100.0);
        saleService.addSale(SELLER_ID, "product-789", 50.0);
        saleService.addSale(SELLER_ID, "product-321", 75.0);

        verify(saleRepository, times(3)).save(any(Sale.class));
    }
}
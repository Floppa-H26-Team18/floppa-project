package ca.ulaval.glo2003.service;

import ca.ulaval.glo2003.domain.Product;
import ca.ulaval.glo2003.domain.ProductCategory;
import ca.ulaval.glo2003.domain.ProductFilters;
import ca.ulaval.glo2003.domain.Seller;
import ca.ulaval.glo2003.dto.ProductResponsedto;
import ca.ulaval.glo2003.repository.ProductRepository;
import ca.ulaval.glo2003.repository.SellerRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

public class ProductServiceTest {

    @Mock
    private ProductRepository productRepository;

    @Mock
    private SellerRepository sellerRepository;

    private ProductService productService;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);

        productService = new ProductService(productRepository, sellerRepository);
    }

    @Test
    void whenGetFilteredProducts_thenReturnsProducts() {
        Product product1 = new Product("Pink Brush", "Nice brush", 30.0, ProductCategory.BEAUTY, "seller1");
        Product product2 = new Product("Running Shoes", "Great shoes", 80.0, ProductCategory.SPORTS, "seller1");

        ProductFilters filters = new ProductFilters(null, null, null, null, null);

        when(productRepository.findAll(any(ProductFilters.class)))
                .thenReturn(Arrays.asList(product1, product2));

        List<ProductResponsedto> results = productService.getFilteredProducts(filters);

        assertNotNull(results);
        assertEquals(2, results.size());
        assertEquals("Pink Brush", results.get(0).getTitle());
        assertEquals("Running Shoes", results.get(1).getTitle());

        verify(productRepository).findAll(filters);
    }

    @Test
    void whenGetFilteredProductsWithTitleFilter_thenReturnsMatchingProducts() {
        Product product = new Product("Pink Brush", "Nice brush", 30.0, ProductCategory.BEAUTY, "seller1");

        ProductFilters filters = new ProductFilters(null, "brush", null, null, null);

        when(productRepository.findAll(any(ProductFilters.class)))
                .thenReturn(Arrays.asList(product));

        List<ProductResponsedto> results = productService.getFilteredProducts(filters);

        assertEquals(1, results.size());
        assertEquals("Pink Brush", results.get(0).getTitle());
    }

    @Test
    void whenGetFilteredProductsWithNoMatch_thenReturnsEmptyList() {
        ProductFilters filters = new ProductFilters(null, "nonexistent", null, null, null);

        when(productRepository.findAll(any(ProductFilters.class)))
                .thenReturn(Collections.emptyList());

        List<ProductResponsedto> results = productService.getFilteredProducts(filters);

        assertNotNull(results);
        assertTrue(results.isEmpty());
    }
}

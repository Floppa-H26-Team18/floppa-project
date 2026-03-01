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
import java.util.List;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

public class ProductServiceTest {

    @Mock
    private ProductRepository productRepository;

    @Mock
    private SellerRepository sellerRepository;

    private ProductService productService;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);

        productService = new ProductService();
    }

    @Test
    void whenGetFilteredProducts_thenReturnsProductsWithSellerAndOfferStats(){

    }
}

package ca.ulaval.glo2003.repository;

import static org.junit.jupiter.api.Assertions.*;

import java.util.List;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import ca.ulaval.glo2003.domain.model.Product;
import ca.ulaval.glo2003.domain.model.ProductCategory;
import ca.ulaval.glo2003.domain.model.ProductFilters;
import ca.ulaval.glo2003.domain.exception.ItemNotFoundException;
import ca.ulaval.glo2003.domain.repository.ProductRepository;

public abstract class AbstractProductRepositoryTest {

    protected ProductRepository productRepository;

    private static final String SELLER_ID = "seller-123";
    private static final String PRODUCT_TITLE = "Pink Brush";
    private static final String PRODUCT_DESCRIPTION = "A nice brush";
    private static final double PRODUCT_PRICE = 30.0;
    private static final ProductCategory PRODUCT_CATEGORY = ProductCategory.BEAUTY;
    private static final String UNKNOWN_ID = "unknown-id";

    protected abstract ProductRepository createRepository();

    @BeforeEach
    void setUp() {
        productRepository = createRepository();
        productRepository.clear();
    }

    @Test
    void givenValidProduct_whenSave_thenProductCanBeFound() {
        Product product = createValidProduct();

        productRepository.save(product);

        Product result = productRepository.findById(product.getId());
        assertNotNull(result);
        assertEquals(product.getId(), result.getId());
        assertEquals(PRODUCT_TITLE, result.getTitle());
    }

    @Test
    void givenNonExistingProduct_whenFindById_thenThrowsItemNotFoundException() {
        assertThrows(
                ItemNotFoundException.class,
                () -> productRepository.findById(UNKNOWN_ID));
    }

    @Test
    void givenTwoProducts_whenFindAllWithNoFilters_thenReturnsBothProducts() {
        Product product1 = createValidProduct();
        Product product2 = new Product(
                "Basketball shoes", "Great shoes",
                120.0, ProductCategory.SPORTS, SELLER_ID);

        productRepository.save(product1);
        productRepository.save(product2);

        List<Product> results = productRepository.findAll(
                new ProductFilters(null, null, null, null, null));

        assertEquals(2, results.size());
    }

    @Test
    void givenProductsWithDifferentTitles_whenFindAllWithTitleFilter_thenReturnsMatchingProducts() {
        Product product1 = createValidProduct();
        Product product2 = new Product(
                "Basketball shoes", "Great shoes",
                120.0, ProductCategory.SPORTS, SELLER_ID);

        productRepository.save(product1);
        productRepository.save(product2);

        List<Product> results = productRepository.findAll(
                new ProductFilters(null, "brush", null, null, null));

        assertEquals(1, results.size());
        assertEquals(PRODUCT_TITLE, results.get(0).getTitle());
    }

    @Test
    void givenProductsWithDifferentCategories_whenFindAllWithCategoryFilter_thenReturnsMatchingProducts() {
        Product product1 = createValidProduct();
        Product product2 = new Product(
                "Basketball shoes", "Great shoes",
                120.0, ProductCategory.SPORTS, SELLER_ID);

        productRepository.save(product1);
        productRepository.save(product2);

        List<Product> results = productRepository.findAll(
                new ProductFilters(null, null, ProductCategory.SPORTS, null, null));

        assertEquals(1, results.size());
        assertEquals(ProductCategory.SPORTS, results.get(0).getCategory());
    }

    @Test
    void givenProductsWithDifferentPrices_whenFindAllWithMinPriceFilter_thenReturnsMatchingProducts() {
        Product product1 = createValidProduct();
        Product product2 = new Product(
                "Basketball shoes", "Great shoes",
                120.0, ProductCategory.SPORTS, SELLER_ID);

        productRepository.save(product1);
        productRepository.save(product2);

        List<Product> results = productRepository.findAll(
                new ProductFilters(null, null, null, 50.0, null));

        assertEquals(1, results.size());
        assertEquals("Basketball shoes", results.get(0).getTitle());
    }

    @Test
    void givenProductsWithDifferentPrices_whenFindAllWithMaxPriceFilter_thenReturnsMatchingProducts() {
        Product product1 = createValidProduct();
        Product product2 = new Product(
                "Basketball shoes", "Great shoes",
                120.0, ProductCategory.SPORTS, SELLER_ID);

        productRepository.save(product1);
        productRepository.save(product2);

        List<Product> results = productRepository.findAll(
                new ProductFilters(null, null, null, null, 50.0));

        assertEquals(1, results.size());
        assertEquals(PRODUCT_TITLE, results.get(0).getTitle());
    }

    @Test
    void givenProductWithSellerId_whenFindAllWithSellerIdFilter_thenReturnsMatchingProducts() {
        Product product1 = createValidProduct();
        Product product2 = new Product(
                "Basketball shoes", "Great shoes",
                120.0, ProductCategory.SPORTS, "other-seller");

        productRepository.save(product1);
        productRepository.save(product2);

        List<Product> results = productRepository.findAll(
                new ProductFilters(SELLER_ID, null, null, null, null));

        assertEquals(1, results.size());
        assertEquals(SELLER_ID, results.get(0).getSellerId());
    }

    @Test
    void givenExistingProduct_whenClear_thenProductNoLongerExists() {
        Product product = createValidProduct();
        productRepository.save(product);

        productRepository.clear();

        assertThrows(
                ItemNotFoundException.class,
                () -> productRepository.findById(product.getId()));
    }

    protected Product createValidProduct() {
        return new Product(
                PRODUCT_TITLE, PRODUCT_DESCRIPTION,
                PRODUCT_PRICE, PRODUCT_CATEGORY, SELLER_ID);
    }
}
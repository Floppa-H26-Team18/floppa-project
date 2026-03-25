package ca.ulaval.glo2003.repository;

import static org.junit.jupiter.api.Assertions.*;

import java.util.List;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import ca.ulaval.glo2003.domain.model.Product;
import ca.ulaval.glo2003.domain.model.ProductCategory;
import ca.ulaval.glo2003.domain.model.ProductFilters;
import ca.ulaval.glo2003.infrastructure.persistence.memory.InMemoryProductRepository;

public class InMemoryProductRepositoryTest {

  private InMemoryProductRepository repository;
  private Product product1;
  private Product product2;
  public static final String PRODUCT_TITLE = "Pink Brush";

  @BeforeEach
  void setUp() {
    repository = new InMemoryProductRepository();
    repository.clear();

    product1 = new Product(PRODUCT_TITLE, "Good brush", 30.0, ProductCategory.BEAUTY, "seller1");
    product2 =
        new Product(
            "Basketball shoes", "Lamelo good shoes", 120.0, ProductCategory.SPORTS, "seller2");

    repository.save(product1);
    repository.save(product2);
  }

  @Test
  void whenFindAllWithNoFilters_thenReturnsAllProducts() {
    ProductFilters noFilters = new ProductFilters(null, null, null, null, null);

    List<Product> results = repository.findAll(noFilters);

    assertEquals(2, results.size());
  }

  @Test
  void whenFindAllWithTitleFilter_ThenReturnsMatchingProducts() {
    ProductFilters filters = new ProductFilters(null, "brush", null, null, null);

    List<Product> results = repository.findAll(filters);

    assertEquals(1, results.size());
    assertEquals(PRODUCT_TITLE, results.get(0).getTitle());
  }

  @Test
  void whenFindAllWithCategoryFilter_thenReturnsMatchingProducts() {
    ProductFilters filters = new ProductFilters(null, null, ProductCategory.SPORTS, null, null);

    List<Product> results = repository.findAll(filters);

    assertEquals(1, results.size());
    assertEquals(ProductCategory.SPORTS, results.get(0).getCategory());
  }

  @Test
  void whenFindAllWithMinPriceFilters_thenReturnsMatchingProducts() {
    ProductFilters filters = new ProductFilters(null, null, null, 50.0, null);

    List<Product> results = repository.findAll(filters);

    assertEquals(1, results.size());
    assertEquals("Basketball shoes", results.get(0).getTitle());
  }

  @Test
  void whenFindAllWithNoMatching_thenReturnsEmptylist() {
    ProductFilters filters = new ProductFilters(null, "ile", null, null, null);

    List<Product> results = repository.findAll(filters);

    assertTrue(results.isEmpty());
  }
}

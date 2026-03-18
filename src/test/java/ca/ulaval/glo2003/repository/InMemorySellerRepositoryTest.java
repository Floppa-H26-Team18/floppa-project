package ca.ulaval.glo2003.repository;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import ca.ulaval.glo2003.domain.Product;
import ca.ulaval.glo2003.domain.ProductCategory;
import ca.ulaval.glo2003.domain.Seller;
import ca.ulaval.glo2003.exceptions.ItemNotFoundException;
import ca.ulaval.glo2003.repository.memory.InMemorySellerRepository;

public class InMemorySellerRepositoryTest {

  private InMemorySellerRepository inMemorySellerRepository;
  private Seller seller;

  private static final String VALID_NAME = "John Doe";
  private static final String VALID_EMAIL = "john.doe@gmail.com";
  private static final String VALID_PHONE = "14181234567";
  private static final String VALID_BIO = "A simple man.";
  private static final String UNKNOWN_ID = "unknown-id";

  @BeforeEach
  void setUp() {
    inMemorySellerRepository = new InMemorySellerRepository();
    inMemorySellerRepository.clear();

    seller = createValidSeller();
    inMemorySellerRepository.save(seller);
  }

  @Test
  void givenExistingSeller_whenFindSellerById_thenReturnsSeller() {
    Seller result = inMemorySellerRepository.findSellerById(seller.getId());

    assertNotNull(result);
    assertEquals(seller.getId(), result.getId());
  }

  @Test
  void givenNonExistingSeller_whenFindSellerById_thenThrowsItemNotFoundException() {
    assertThrows(
        ItemNotFoundException.class, () -> inMemorySellerRepository.findSellerById(UNKNOWN_ID));
  }

  @Test
  void givenExistingSeller_whenExistSeller_thenReturnsTrue() {
    boolean result = inMemorySellerRepository.existSeller(seller.getId());

    assertTrue(result);
  }

  @Test
  void givenNonExistingSeller_whenExistSeller_thenReturnsFalse() {
    boolean result = inMemorySellerRepository.existSeller(UNKNOWN_ID);

    assertFalse(result);
  }

  @Test
  void givenExistingSeller_whenAddProductSeller_thenProductIsAddedToSeller() {
    Product product =
        new Product(
            "Nice hairbrush", "Pink and all.", 34.21, ProductCategory.BEAUTY, seller.getId());

    inMemorySellerRepository.addProductSeller(product, seller.getId());

    assertEquals(1, inMemorySellerRepository.findSellerById(seller.getId()).getProducts().size());
  }

  @Test
  void givenNonExistingSeller_whenAddProductSeller_thenThrowsItemNotFoundException() {
    Product product =
        new Product("Nice hairbrush", "Pink and all.", 34.21, ProductCategory.BEAUTY, UNKNOWN_ID);

    assertThrows(
        ItemNotFoundException.class,
        () -> inMemorySellerRepository.addProductSeller(product, UNKNOWN_ID));
  }

  private Seller createValidSeller() {
    Seller s = new Seller();
    s.setName(VALID_NAME);
    s.setEmail(VALID_EMAIL);
    s.setPhoneNumber(VALID_PHONE);
    s.setBio(VALID_BIO);
    return s;
  }
}

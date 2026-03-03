package ca.ulaval.glo2003.repository;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import ca.ulaval.glo2003.domain.Product;
import ca.ulaval.glo2003.domain.ProductCategory;
import ca.ulaval.glo2003.domain.Seller;
import ca.ulaval.glo2003.exceptions.ItemNotFoundException;

public class SellerRepositoryTest {

  private SellerRepository sellerRepository;
  private Seller seller;

  private static final String VALID_NAME = "John Doe";
  private static final String VALID_EMAIL = "john.doe@gmail.com";
  private static final String VALID_PHONE = "14181234567";
  private static final String VALID_BIO = "A simple man.";
  private static final String UNKNOWN_ID = "unknown-id";

  @BeforeEach
  void setUp() {
    sellerRepository = SellerRepository.getInstance();
    sellerRepository.clear();

    seller = createValidSeller();
    sellerRepository.save(seller);
  }

  @Test
  void givenExistingSeller_whenFindSellerById_thenReturnsSeller() {
    Seller result = sellerRepository.findSellerById(seller.getId());

    assertNotNull(result);
    assertEquals(seller.getId(), result.getId());
  }

  @Test
  void givenNonExistingSeller_whenFindSellerById_thenThrowsItemNotFoundException() {
    assertThrows(ItemNotFoundException.class, () -> sellerRepository.findSellerById(UNKNOWN_ID));
  }

  @Test
  void givenExistingSeller_whenExistSeller_thenReturnsTrue() {
    boolean result = sellerRepository.existSeller(seller.getId());

    assertTrue(result);
  }

  @Test
  void givenNonExistingSeller_whenExistSeller_thenReturnsFalse() {
    boolean result = sellerRepository.existSeller(UNKNOWN_ID);

    assertFalse(result);
  }

  @Test
  void givenExistingSeller_whenAddProductSeller_thenProductIsAddedToSeller() {
    Product product =
        new Product(
            "Nice hairbrush", "Pink and all.", 34.21, ProductCategory.BEAUTY, seller.getId());

    sellerRepository.addProductSeller(product, seller.getId());

    assertEquals(1, sellerRepository.findSellerById(seller.getId()).getProducts().size());
  }

  @Test
  void givenNonExistingSeller_whenAddProductSeller_thenThrowsItemNotFoundException() {
    Product product =
        new Product("Nice hairbrush", "Pink and all.", 34.21, ProductCategory.BEAUTY, UNKNOWN_ID);

    assertThrows(
        ItemNotFoundException.class, () -> sellerRepository.addProductSeller(product, UNKNOWN_ID));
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

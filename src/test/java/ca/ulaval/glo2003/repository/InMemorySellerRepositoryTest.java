package ca.ulaval.glo2003.repository;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import ca.ulaval.glo2003.domain.model.Product;
import ca.ulaval.glo2003.domain.model.ProductCategory;
import ca.ulaval.glo2003.domain.model.Seller;
import ca.ulaval.glo2003.domain.exception.ItemNotFoundException;
import ca.ulaval.glo2003.infrastructure.persistence.memory.InMemorySellerRepository;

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
                ItemNotFoundException.class,
                () -> inMemorySellerRepository.findSellerById(UNKNOWN_ID));
    }

    @Test
    void givenExistingSeller_whenExistSeller_thenReturnsTrue() {
        assertTrue(inMemorySellerRepository.existSeller(seller.getId()));
    }

    @Test
    void givenNonExistingSeller_whenExistSeller_thenReturnsFalse() {
        assertFalse(inMemorySellerRepository.existSeller(UNKNOWN_ID));
    }

    @Test
    void givenExistingSeller_whenAddProductToSeller_thenProductIsAddedToSeller() {
        Product product = new Product(
                "Nice hairbrush", "Pink and all.", 34.21, ProductCategory.BEAUTY, seller.getId());

        seller.addProduct(product);
        inMemorySellerRepository.save(seller);

        assertEquals(1, inMemorySellerRepository.findSellerById(seller.getId()).getProducts().size());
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
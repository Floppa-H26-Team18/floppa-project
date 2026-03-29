package ca.ulaval.glo2003.repository;

import static org.junit.jupiter.api.Assertions.*;

import java.time.LocalDate;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import ca.ulaval.glo2003.domain.model.Seller;
import ca.ulaval.glo2003.domain.exception.ItemNotFoundException;
import ca.ulaval.glo2003.domain.repository.SellerRepository;

public abstract class AbstractSellerRepositoryTest {

    protected SellerRepository sellerRepository;

    private static final String VALID_NAME = "John Doe";
    private static final String VALID_EMAIL = "john.doe@gmail.com";
    private static final String VALID_PHONE = "14181234567";
    private static final String VALID_BIO = "A simple man.";
    private static final LocalDate VALID_BIRTHDATE = LocalDate.of(1990, 1, 1);
    private static final String UNKNOWN_ID = "unknown-id";

    protected abstract SellerRepository createRepository();

    @BeforeEach
    void setUp() {
        sellerRepository = createRepository();
        sellerRepository.clear();
    }

    @Test
    void givenValidSeller_whenSave_thenSellerCanBeFound() {
        Seller seller = createValidSeller();

        sellerRepository.save(seller);

        Seller result = sellerRepository.findSellerById(seller.getId());
        assertNotNull(result);
        assertEquals(seller.getId(), result.getId());
        assertEquals(VALID_NAME, result.getName());
        assertEquals(VALID_EMAIL, result.getEmail());
    }

    @Test
    void givenNonExistingSeller_whenFindSellerById_thenThrowsItemNotFoundException() {
        assertThrows(
                ItemNotFoundException.class,
                () -> sellerRepository.findSellerById(UNKNOWN_ID));
    }

    @Test
    void givenExistingSeller_whenExistSeller_thenReturnsTrue() {
        Seller seller = createValidSeller();
        sellerRepository.save(seller);

        assertTrue(sellerRepository.existSeller(seller.getId()));
    }

    @Test
    void givenNonExistingSeller_whenExistSeller_thenReturnsFalse() {
        assertFalse(sellerRepository.existSeller(UNKNOWN_ID));
    }

    @Test
    void givenExistingSeller_whenSaveUpdatedSeller_thenSellerIsUpdated() {
        Seller seller = createValidSeller();
        sellerRepository.save(seller);

        seller.setName("Jane Doe");
        sellerRepository.save(seller);

        Seller result = sellerRepository.findSellerById(seller.getId());
        assertEquals("Jane Doe", result.getName());
    }

    @Test
    void givenExistingSeller_whenClear_thenSellerNoLongerExists() {
        Seller seller = createValidSeller();
        sellerRepository.save(seller);

        sellerRepository.clear();

        assertFalse(sellerRepository.existSeller(seller.getId()));
    }

    protected Seller createValidSeller() {
        Seller seller = new Seller();
        seller.setName(VALID_NAME);
        seller.setEmail(VALID_EMAIL);
        seller.setPhoneNumber(VALID_PHONE);
        seller.setBio(VALID_BIO);
        seller.setBirthdate(VALID_BIRTHDATE);
        return seller;
    }
}
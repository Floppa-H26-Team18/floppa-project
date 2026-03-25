package ca.ulaval.glo2003.service;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

import java.time.LocalDate;

import ca.ulaval.glo2003.application.service.SellerService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import ca.ulaval.glo2003.domain.model.Seller;
import ca.ulaval.glo2003.domain.exception.InvalidParameterException;
import ca.ulaval.glo2003.domain.exception.ItemNotFoundException;
import ca.ulaval.glo2003.domain.exception.MissingParameterException;
import ca.ulaval.glo2003.domain.repository.SellerRepository;

public class SellerServiceTest {

    @Mock private SellerRepository sellerRepository;

    private SellerService sellerService;

    private static final String VALID_NAME = "John Doe";
    private static final String INVALID_EMAIL = "John Doe";
    private static final String VALID_EMAIL = "john.doe@gmail.com";
    private static final String VALID_PHONE = "14181234567";
    private static final String VALID_BIO = "A simple man.";
    private static final LocalDate VALID_BIRTHDATE = LocalDate.of(1990, 1, 1);
    private static final LocalDate UNDERAGE_BIRTHDATE = LocalDate.now().minusYears(17);
    private static final LocalDate FUTURE_BIRTHDATE = LocalDate.now().plusDays(1);

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
        sellerService = new SellerService(sellerRepository);
    }

    @Test
    void whenCreateSeller_thenSellerIsSaved() {
        Seller seller = createValidSeller();
        sellerService.createSeller(seller);
        verify(sellerRepository).save(any(Seller.class));
    }

    @Test
    void whenCreateSeller_thenReturnsNonNullId() {
        Seller seller = createValidSeller();
        String sellerId = sellerService.createSeller(seller);
        assertNotNull(sellerId);
        assertFalse(sellerId.isBlank());
    }

    @Test
    void givenMissingName_whenCreateSeller_thenThrowsMissingParameterException() {
        Seller seller = createValidSeller();
        seller.setName(null);
        assertThrows(MissingParameterException.class, () -> sellerService.createSeller(seller));
    }

    @Test
    void givenEmptyName_whenCreateSeller_thenThrowsInvalidParameterException() {
        Seller seller = createValidSeller();
        seller.setName(" ");
        assertThrows(InvalidParameterException.class, () -> sellerService.createSeller(seller));
    }

    @Test
    void givenMissingEmail_whenCreateSeller_thenThrowsMissingParameterException() {
        Seller seller = createValidSeller();
        seller.setEmail(null);
        assertThrows(MissingParameterException.class, () -> sellerService.createSeller(seller));
    }

    @Test
    void givenMissingPhoneNumber_whenCreateSeller_thenThrowsMissingParameterException() {
        Seller seller = createValidSeller();
        seller.setPhoneNumber(null);
        assertThrows(MissingParameterException.class, () -> sellerService.createSeller(seller));
    }

    @Test
    void givenMissingBio_whenCreateSeller_thenThrowsMissingParameterException() {
        Seller seller = createValidSeller();
        seller.setBio(null);
        assertThrows(MissingParameterException.class, () -> sellerService.createSeller(seller));
    }

    @Test
    void givenMissingBirthdate_whenCreateSeller_thenThrowsMissingParameterException() {
        Seller seller = createValidSeller();
        seller.setBirthdate(null);
        assertThrows(MissingParameterException.class, () -> sellerService.createSeller(seller));
    }

    @Test
    void givenInvalidEmail_whenCreateSeller_thenThrowsInvalidParameterException() {
        Seller seller = createValidSeller();
        seller.setEmail(INVALID_EMAIL);
        assertThrows(InvalidParameterException.class, () -> sellerService.createSeller(seller));
    }

    @Test
    void givenPhoneNumberWithLessThan11Digits_whenCreateSeller_thenThrowsInvalidParameterException() {
        Seller seller = createValidSeller();
        seller.setPhoneNumber("1234567890");
        assertThrows(InvalidParameterException.class, () -> sellerService.createSeller(seller));
    }

    @Test
    void givenUnderageSeller_whenCreateSeller_thenThrowsInvalidParameterException() {
        Seller seller = createValidSeller();
        seller.setBirthdate(UNDERAGE_BIRTHDATE);
        assertThrows(InvalidParameterException.class, () -> sellerService.createSeller(seller));
    }

    @Test
    void givenFutureBirthdate_whenCreateSeller_thenThrowsInvalidParameterException() {
        Seller seller = createValidSeller();
        seller.setBirthdate(FUTURE_BIRTHDATE);
        assertThrows(InvalidParameterException.class, () -> sellerService.createSeller(seller));
    }

    @Test
    void whenGetSeller_thenReturnsSeller() {
        Seller seller = createValidSeller();
        when(sellerRepository.findSellerById(seller.getId())).thenReturn(seller);

        Seller result = sellerService.getSeller(seller.getId());

        assertNotNull(result);
        assertEquals(VALID_NAME, result.getName());
        assertEquals(VALID_EMAIL, result.getEmail());
    }

    @Test
    void givenNonExistingSeller_whenGetSeller_thenThrowsItemNotFoundException() {
        String unknownId = "unknown-id";
        when(sellerRepository.findSellerById(unknownId))
                .thenThrow(new ItemNotFoundException("Le vendeur n'existe pas"));

        assertThrows(ItemNotFoundException.class, () -> sellerService.getSeller(unknownId));
    }

    private Seller createValidSeller() {
        Seller seller = new Seller();
        seller.setName(VALID_NAME);
        seller.setEmail(VALID_EMAIL);
        seller.setPhoneNumber(VALID_PHONE);
        seller.setBio(VALID_BIO);
        seller.setBirthdate(VALID_BIRTHDATE);
        return seller;
    }
}
package ca.ulaval.glo2003.service;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

import java.time.LocalDate;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import ca.ulaval.glo2003.domain.Seller;
import ca.ulaval.glo2003.dto.SellerDto;
import ca.ulaval.glo2003.exceptions.InvalidParameterException;
import ca.ulaval.glo2003.exceptions.ItemNotFoundException;
import ca.ulaval.glo2003.exceptions.MissingParameterException;
import ca.ulaval.glo2003.repository.SellerRepository;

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
    SellerDto request = createValidSellerDto();

    sellerService.createSeller(request);

    verify(sellerRepository).save(any(Seller.class));
  }

  @Test
  void whenCreateSeller_thenReturnsNonNullId() {
    SellerDto request = createValidSellerDto();

    String sellerId = sellerService.createSeller(request);

    assertNotNull(sellerId);
    assertFalse(sellerId.isBlank());
  }

  @Test
  void givenMissingName_whenCreateSeller_thenThrowsMissingParameterException() {
    SellerDto request = new SellerDto(null, VALID_EMAIL, VALID_PHONE, VALID_BIO, VALID_BIRTHDATE);

    assertThrows(MissingParameterException.class, () -> sellerService.createSeller(request));
  }

  @Test
  void givenEmptyName_whenCreateSeller_thenThrowsMissingParameterException() {
    SellerDto request = new SellerDto(" ", VALID_EMAIL, VALID_PHONE, VALID_BIO, VALID_BIRTHDATE);

    assertThrows(InvalidParameterException.class, () -> sellerService.createSeller(request));
  }

  @Test
  void givenMissingEmail_whenCreateSeller_thenThrowsMissingParameterException() {
    SellerDto request = new SellerDto(VALID_NAME, null, VALID_PHONE, VALID_BIO, VALID_BIRTHDATE);

    assertThrows(MissingParameterException.class, () -> sellerService.createSeller(request));
  }

  @Test
  void givenMissingPhoneNumber_whenCreateSeller_thenThrowsMissingParameterException() {
    SellerDto request = new SellerDto(VALID_NAME, VALID_EMAIL, null, VALID_BIO, VALID_BIRTHDATE);

    assertThrows(MissingParameterException.class, () -> sellerService.createSeller(request));
  }

  @Test
  void givenMissingBio_whenCreateSeller_thenThrowsMissingParameterException() {
    SellerDto request = new SellerDto(VALID_NAME, VALID_EMAIL, VALID_PHONE, null, VALID_BIRTHDATE);

    assertThrows(MissingParameterException.class, () -> sellerService.createSeller(request));
  }

  @Test
  void givenMissingBirthdate_whenCreateSeller_thenThrowsMissingParameterException() {
    SellerDto request = new SellerDto(VALID_NAME, VALID_EMAIL, VALID_PHONE, VALID_BIO, null);

    assertThrows(MissingParameterException.class, () -> sellerService.createSeller(request));
  }

  @Test
  void givenInvalidEmail_whenCreateSeller_thenThrowsInvalidParameterException() {
    SellerDto request =
        new SellerDto(VALID_NAME, INVALID_EMAIL, VALID_PHONE, VALID_BIO, VALID_BIRTHDATE);

    assertThrows(InvalidParameterException.class, () -> sellerService.createSeller(request));
  }

  @Test
  void givenPhoneNumberWithLessThan11Digits_whenCreateSeller_thenThrowsInvalidParameterException() {
    SellerDto request =
        new SellerDto(VALID_NAME, VALID_EMAIL, "1234567890", VALID_BIO, VALID_BIRTHDATE);

    assertThrows(InvalidParameterException.class, () -> sellerService.createSeller(request));
  }

  @Test
  void givenUnderageSeller_whenCreateSeller_thenThrowsInvalidParameterException() {
    SellerDto request =
        new SellerDto(VALID_NAME, VALID_EMAIL, VALID_PHONE, VALID_BIO, UNDERAGE_BIRTHDATE);

    assertThrows(InvalidParameterException.class, () -> sellerService.createSeller(request));
  }

  @Test
  void givenFutureBirthdate_whenCreateSeller_thenThrowsInvalidParameterException() {
    SellerDto request =
        new SellerDto(VALID_NAME, VALID_EMAIL, VALID_PHONE, VALID_BIO, FUTURE_BIRTHDATE);

    assertThrows(InvalidParameterException.class, () -> sellerService.createSeller(request));
  }

  @Test
  void whenGetSeller_thenReturnsSellerResponseDto() {
    Seller seller = createValidSeller();
    when(sellerRepository.findSellerById(seller.getId())).thenReturn(seller);

    SellerDto result = sellerService.getSellerResponse(seller.getId());

    assertNotNull(result);
    assertEquals(VALID_NAME, result.name());
    assertEquals(VALID_EMAIL, result.email());
  }

  @Test
  void givenNonExistingSeller_whenGetSeller_Response_thenThrowsItemNotFoundException() {
    String unknownId = "unknown-id";
    when(sellerRepository.findSellerById(unknownId))
        .thenThrow(new ItemNotFoundException("Le vendeur n'existe pas"));

    assertThrows(ItemNotFoundException.class, () -> sellerService.getSellerResponse(unknownId));
  }

  private SellerDto createValidSellerDto() {
    SellerDto dto = new SellerDto(VALID_NAME, VALID_EMAIL, VALID_PHONE, VALID_BIO, VALID_BIRTHDATE);
    return dto;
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

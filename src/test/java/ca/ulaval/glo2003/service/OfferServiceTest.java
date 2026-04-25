package ca.ulaval.glo2003.service;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import ca.ulaval.glo2003.api.dto.OfferDto;
import ca.ulaval.glo2003.application.service.OfferService;
import ca.ulaval.glo2003.domain.exception.AlreadyExistsException;
import ca.ulaval.glo2003.domain.exception.InvalidParameterException;
import ca.ulaval.glo2003.domain.exception.ItemNotFoundException;
import ca.ulaval.glo2003.domain.exception.MissingParameterException;
import ca.ulaval.glo2003.domain.model.Offer;
import ca.ulaval.glo2003.domain.model.Product;
import ca.ulaval.glo2003.domain.model.ProductCategory;
import ca.ulaval.glo2003.domain.repository.ProductRepository;

class OfferServiceTest {

  @Mock private ProductRepository productRepository;

  private OfferService offerService;

  private static final String PRODUCT_ID = "product1";
  private static final String BUYER_USERNAME = "buyer1";
  private static final String VALID_MESSAGE = "I am very interested in this product! ".repeat(5);
  private static final String SHORT_MESSAGE = "Short";
  private static final double VALID_AMOUNT = 50.0;
  private static final double INVALID_AMOUNT = 20.0;
  private static final double SUGGESTED_PRICE = 30.0;

  @BeforeEach
  void setUp() {
    MockitoAnnotations.openMocks(this);
    offerService = new OfferService(productRepository);
  }

  @Test
  void givenValidData_whenCreateOffer_thenOfferIsCreated() {
    OfferDto request = createValidOfferDto();
    Product product = createValidProduct(false);

    when(productRepository.findById(PRODUCT_ID)).thenReturn(product);

    OfferDto result = offerService.createOffer(request, PRODUCT_ID, BUYER_USERNAME);

    assertNotNull(result);
    assertEquals(BUYER_USERNAME, result.buyerUsername());
    assertEquals(VALID_AMOUNT, result.amount());
    assertEquals(VALID_MESSAGE, result.message());
    assertNotNull(result.createdAt());
    verify(productRepository).findById(PRODUCT_ID);
    verify(productRepository).save(product);
  }

  @Test
  void givenNullProductId_whenCreateOffer_thenThrowsMissingParameterException() {
    OfferDto request = createValidOfferDto();

    assertThrows(
        MissingParameterException.class,
        () -> offerService.createOffer(request, null, BUYER_USERNAME));
  }

  @Test
  void givenNullBuyerUsername_whenCreateOffer_thenThrowsMissingParameterException() {
    OfferDto request = createValidOfferDto();

    assertThrows(
        MissingParameterException.class, () -> offerService.createOffer(request, PRODUCT_ID, null));
  }

  @Test
  void givenNullMessage_whenCreateOffer_thenThrowsMissingParameterException() {
    OfferDto request = new OfferDto(null, VALID_AMOUNT, null, null);

    assertThrows(
        MissingParameterException.class,
        () -> offerService.createOffer(request, PRODUCT_ID, BUYER_USERNAME));
  }

  @Test
  void givenTooShortMessage_whenCreateOffer_thenThrowsInvalidParameterException() {
    OfferDto request = new OfferDto(null, VALID_AMOUNT, SHORT_MESSAGE, null);
    Product product = createValidProduct(false);

    when(productRepository.findById(PRODUCT_ID)).thenReturn(product);

    assertThrows(
        InvalidParameterException.class,
        () -> offerService.createOffer(request, PRODUCT_ID, BUYER_USERNAME));
  }

  @Test
  void givenNonExistingProduct_whenCreateOffer_thenThrowsItemNotFoundException() {
    OfferDto request = createValidOfferDto();

    when(productRepository.findById(PRODUCT_ID)).thenReturn(null);

    assertThrows(
        ItemNotFoundException.class,
        () -> offerService.createOffer(request, PRODUCT_ID, BUYER_USERNAME));
  }

  @Test
  void givenAmountBelowSuggestedPrice_whenCreateOffer_thenThrowsInvalidParameterException() {
    OfferDto request = new OfferDto(null, INVALID_AMOUNT, VALID_MESSAGE, null);
    Product product = createValidProduct(false);

    when(productRepository.findById(PRODUCT_ID)).thenReturn(product);

    assertThrows(
            InvalidParameterException.class,
        () -> offerService.createOffer(request, PRODUCT_ID, BUYER_USERNAME));
  }

  @Test
  void givenExistingOfferFromBuyer_whenCreateOffer_thenThrowsAlreadyExistsException() {
    OfferDto request = createValidOfferDto();
    Product product = createValidProduct(false);
    Offer existingOffer = new Offer(PRODUCT_ID, BUYER_USERNAME, 40.0, "Existing ".repeat(10));
    product.addOffer(existingOffer);

    when(productRepository.findById(PRODUCT_ID)).thenReturn(product);

    assertThrows(
        AlreadyExistsException.class,
        () -> offerService.createOffer(request, PRODUCT_ID, BUYER_USERNAME));
  }

  private OfferDto createValidOfferDto() {
    return new OfferDto(null, VALID_AMOUNT, VALID_MESSAGE, null);
  }

  private Product createValidProduct(boolean sold) {
    Product product =
        new Product(
            "Test Product", "Description", SUGGESTED_PRICE, ProductCategory.BEAUTY, "seller1");
    if (sold) {
      Offer offer = new Offer(PRODUCT_ID, BUYER_USERNAME, VALID_AMOUNT, VALID_MESSAGE);
      product.addOffer(offer);
      product.sell(offer);
    }
    return product;
  }
}

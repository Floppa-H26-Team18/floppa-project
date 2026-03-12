package ca.ulaval.glo2003.api;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

import java.time.LocalDate;

import org.glassfish.jersey.server.ResourceConfig;
import org.glassfish.jersey.test.JerseyTest;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import ca.ulaval.glo2003.domain.Offer;
import ca.ulaval.glo2003.domain.Product;
import ca.ulaval.glo2003.domain.ProductCategory;
import ca.ulaval.glo2003.domain.Seller;
import ca.ulaval.glo2003.dto.SellerDto;
import ca.ulaval.glo2003.exceptions.InvalidParameterException;
import ca.ulaval.glo2003.exceptions.MissingParameterException;
import ca.ulaval.glo2003.exceptions.mapper.InvalidParameterExceptionMapper;
import ca.ulaval.glo2003.exceptions.mapper.ItemNotFoundExceptionMapper;
import ca.ulaval.glo2003.exceptions.mapper.MissingParameterExceptionMapper;
import ca.ulaval.glo2003.service.SellerService;

import jakarta.ws.rs.client.Entity;
import jakarta.ws.rs.core.Application;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;

public class SellerResourceIntegrationTest extends JerseyTest {

  private SellerService sellerService;

  private static final String VALID_NAME = "John Doe";
  private static final String VALID_EMAIL = "john.doe@gmail.com";
  private static final String VALID_PHONE = "14181234567";
  private static final String VALID_BIO = "A simple man.";
  private static final LocalDate VALID_BIRTHDATE = LocalDate.of(1990, 1, 1);
  private static final String SELLER_ID = "seller-123";

  @Override
  protected Application configure() {
    sellerService = mock(SellerService.class);

    return new ResourceConfig()
        .register(new SellerResource(sellerService))
        .register(MissingParameterExceptionMapper.class)
        .register(InvalidParameterExceptionMapper.class)
        .register(ItemNotFoundExceptionMapper.class);
  }

  @BeforeEach
  void setUpMocks() {
    reset(sellerService);
  }

  @Test
  void givenValidRequest_whenCreateSeller_thenReturns201() {
    SellerDto request = createValidSellerDto();
    when(sellerService.createSeller(any(SellerDto.class))).thenReturn(SELLER_ID);

    Response response =
        target("/sellers").request().post(Entity.entity(request, MediaType.APPLICATION_JSON));

    assertEquals(201, response.getStatus());
    String location = response.getHeaderString("Location");
    assertNotNull(location);
    assertTrue(location.contains(SELLER_ID));
  }

  @Test
  void givenMissingName_whenCreateSeller_thenReturns400() {
    SellerDto request = createValidSellerDto();
    request.setName(null);

    when(sellerService.createSeller(any(SellerDto.class)))
        .thenThrow(new MissingParameterException("Le paramètre 'name' est obligatoire"));

    Response response =
        target("/sellers").request().post(Entity.entity(request, MediaType.APPLICATION_JSON));

    assertEquals(400, response.getStatus());
    String body = response.readEntity(String.class);
    assertTrue(body.contains("MISSING_PARAMETER"));
  }

  @Test
  void givenInvalidEmail_whenCreateSeller_thenReturns400() {
    SellerDto request = createValidSellerDto();
    request.setEmail("not-an-email");

    when(sellerService.createSeller(any(SellerDto.class)))
        .thenThrow(
            new InvalidParameterException(
                "Le paramètre 'email' doit être une adresse courriel valide"));

    Response response =
        target("/sellers").request().post(Entity.entity(request, MediaType.APPLICATION_JSON));

    assertEquals(400, response.getStatus());
    String body = response.readEntity(String.class);
    assertTrue(body.contains("INVALID_PARAMETER"));
  }

  @Test
  void givenNonExistingSeller_whenGetSeller_thenReturns404() {
    String unknownId = "unknown-id";

    when(sellerService.getSeller(unknownId)).thenReturn(null);

    Response response = target("/sellers/" + unknownId).request().get();

    assertEquals(404, response.getStatus());
    String body = response.readEntity(String.class);
    assertTrue(body.contains("NOT_FOUND"));
  }

  private SellerDto createValidSellerDto() {
    SellerDto dto = new SellerDto();
    dto.setName(VALID_NAME);
    dto.setEmail(VALID_EMAIL);
    dto.setPhoneNumber(VALID_PHONE);
    dto.setBio(VALID_BIO);
    dto.setBirthdate(VALID_BIRTHDATE);
    return dto;
  }

  // ---------------- FEATURE : Selected Offer ----------------
  @Test
  void givenSellerWithSoldProduct_whenGetSeller_thenSelectedOfferContainsBuyerAndAmount() {
    Seller seller = new Seller();
    seller.setName(VALID_NAME);
    seller.setEmail(VALID_EMAIL);
    seller.setPhoneNumber(VALID_PHONE);
    seller.setBio(VALID_BIO);
    seller.setBirthdate(VALID_BIRTHDATE);
    Product product =
        new Product("PS5", "Console", 100.0, ProductCategory.ELECTRONICS, seller.getId());

    Offer offer = new Offer(product.getId(), "buyer123", 150.0, "Valid message ".repeat(10));
    product.addOffer(offer);
    product.sell(offer);
    seller.addProduct(product);
    when(sellerService.getSeller(SELLER_ID)).thenReturn(seller);

    Response response = target("/sellers/" + SELLER_ID).request().get();

    assertEquals(200, response.getStatus());
    String body = response.readEntity(String.class);
    assertTrue(body.contains("buyer123"));
    assertTrue(body.contains("150.0"));
  }

  @Test
  void givenSellerWithUnsoldProduct_whenGetSeller_thenSelectedOfferIsNull() {
    Seller seller = new Seller();
    seller.setName(VALID_NAME);
    seller.setEmail(VALID_EMAIL);
    seller.setPhoneNumber(VALID_PHONE);
    seller.setBio(VALID_BIO);
    seller.setBirthdate(VALID_BIRTHDATE);

    Product product =
        new Product("PS5", "Console", 100.0, ProductCategory.ELECTRONICS, seller.getId());
    seller.addProduct(product);

    when(sellerService.getSeller(SELLER_ID)).thenReturn(seller);
    Response response = target("/sellers/" + SELLER_ID).request().get();

    assertEquals(200, response.getStatus());
    String body = response.readEntity(String.class);
    assertTrue(body.contains("\"selectedOffer\":null"));
  }
}

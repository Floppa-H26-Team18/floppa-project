package ca.ulaval.glo2003.api;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

import java.time.LocalDate;
import java.util.Collections;

import ca.ulaval.glo2003.application.service.SaleService;
import org.glassfish.jersey.server.ResourceConfig;
import org.glassfish.jersey.test.JerseyTest;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import ca.ulaval.glo2003.api.dto.SellerDto;
import ca.ulaval.glo2003.api.exception.mapper.InvalidParameterExceptionMapper;
import ca.ulaval.glo2003.api.exception.mapper.ItemNotFoundExceptionMapper;
import ca.ulaval.glo2003.api.exception.mapper.MissingParameterExceptionMapper;
import ca.ulaval.glo2003.application.service.SellerService;
import ca.ulaval.glo2003.application.service.ReviewerService;
import ca.ulaval.glo2003.domain.exception.InvalidParameterException;
import ca.ulaval.glo2003.domain.exception.ItemNotFoundException;
import ca.ulaval.glo2003.domain.exception.MissingParameterException;
import ca.ulaval.glo2003.domain.model.Seller;

import jakarta.ws.rs.client.Entity;
import jakarta.ws.rs.core.Application;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;

public class SellerResourceIntegrationTest extends JerseyTest {

  private SellerService sellerService;
  private ReviewerService reviewerService;
  private SaleService saleService;

  private static final String VALID_NAME = "John Doe";
  private static final String VALID_EMAIL = "john.doe@gmail.com";
  private static final String VALID_PHONE = "14181234567";
  private static final String VALID_BIO = "A simple man.";
  private static final LocalDate VALID_BIRTHDATE = LocalDate.of(1990, 1, 1);
  private static final String INVALID_EMAIL = "not-an-email";
  private static final String SELLER_ID = "seller-123";

  @Override
  protected Application configure() {
    sellerService = mock(SellerService.class);
    saleService = mock(SaleService.class);

    reviewerService = mock(ReviewerService.class);

    return new ResourceConfig()
            .register(new SellerResource(sellerService, reviewerService))
            .register(new SellerResource(sellerService, saleService))
            .register(MissingParameterExceptionMapper.class)
            .register(InvalidParameterExceptionMapper.class)
            .register(ItemNotFoundExceptionMapper.class);
  }

  @BeforeEach
  void setUpMocks() {
    reset(sellerService);
    reset(saleService);
    reset(sellerService, reviewerService);
  }

  @Test
  void givenValidRequest_whenCreateSeller_thenReturns201() {
    SellerDto request = createValidSellerDto();
    when(sellerService.createSeller(any(Seller.class))).thenReturn(SELLER_ID);

    Response response =
            target("/sellers").request().post(Entity.entity(request, MediaType.APPLICATION_JSON));

    assertEquals(201, response.getStatus());
    String location = response.getHeaderString("Location");
    assertNotNull(location);
    assertTrue(location.contains(SELLER_ID));
  }

  @Test
  void givenMissingName_whenCreateSeller_thenReturns400() {
    SellerDto request = new SellerDto(null, VALID_EMAIL, VALID_PHONE, VALID_BIO, VALID_BIRTHDATE);
    when(sellerService.createSeller(any(Seller.class)))
            .thenThrow(new MissingParameterException("Le paramètre 'name' est obligatoire"));

    Response response =
            target("/sellers").request().post(Entity.entity(request, MediaType.APPLICATION_JSON));

    assertEquals(400, response.getStatus());
    assertTrue(response.readEntity(String.class).contains("MISSING_PARAMETER"));
  }

  @Test
  void givenInvalidEmail_whenCreateSeller_thenReturns400() {
    SellerDto request =
            new SellerDto(VALID_NAME, INVALID_EMAIL, VALID_PHONE, VALID_BIO, VALID_BIRTHDATE);
    when(sellerService.createSeller(any(Seller.class)))
            .thenThrow(
                    new InvalidParameterException(
                            "Le paramètre 'email' doit être une adresse courriel valide"));

    Response response =
            target("/sellers").request().post(Entity.entity(request, MediaType.APPLICATION_JSON));

    assertEquals(400, response.getStatus());
    assertTrue(response.readEntity(String.class).contains("INVALID_PARAMETER"));
  }

  @Test
  void givenNonExistingSeller_whenGetSeller_thenReturns404() {
    String unknownId = "unknown-id";
    when(sellerService.getSeller(unknownId))
            .thenThrow(new ItemNotFoundException("Le vendeur n'existe pas"));

    Response response = target("/sellers/" + unknownId).request().get();

    assertEquals(404, response.getStatus());
    assertTrue(response.readEntity(String.class).contains("NOT_FOUND"));
  }

  private SellerDto createValidSellerDto() {
    return new SellerDto(VALID_NAME, VALID_EMAIL, VALID_PHONE, VALID_BIO, VALID_BIRTHDATE);
  }

  @Test
  void givenExistingSeller_whenGetSales_thenReturns200() {
    when(saleService.getSalesBySellerId(SELLER_ID)).thenReturn(Collections.emptyList());

    Response response = target("/sellers/" + SELLER_ID + "/sales").request().get();

    assertEquals(200, response.getStatus());
  }

  @Test
  void givenNonExistingSeller_whenGetSales_thenReturns404() {
    String unknownId = "unknown-id";
    when(saleService.getSalesBySellerId(unknownId))
            .thenThrow(new ItemNotFoundException("Vendeur non trouvé"));

    Response response = target("/sellers/" + unknownId + "/sales").request().get();

    assertEquals(404, response.getStatus());
  }
}

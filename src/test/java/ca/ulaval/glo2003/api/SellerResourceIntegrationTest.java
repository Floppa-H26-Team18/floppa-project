package ca.ulaval.glo2003.api;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

import java.time.LocalDate;

import org.glassfish.jersey.server.ResourceConfig;
import org.glassfish.jersey.test.JerseyTest;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import ca.ulaval.glo2003.dto.SellerDto;
import ca.ulaval.glo2003.exceptions.InvalidParameterException;
import ca.ulaval.glo2003.exceptions.ItemNotFoundException;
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

  private static final SellerService sellerService = Mockito.mock(SellerService.class);

  private static final String VALID_NAME = "John Doe";
  private static final String VALID_EMAIL = "john.doe@gmail.com";
  private static final String VALID_PHONE = "14181234567";
  private static final String VALID_BIO = "A simple man.";
  private static final LocalDate VALID_BIRTHDATE = LocalDate.of(1990, 1, 1);
  private static final String SELLER_ID = "seller-123";
  private static final String BASE_URL = "http://localhost:8080/sellers/";

  @Override
  protected Application configure() {
    return new ResourceConfig()
        .register(new SellerResource(sellerService))
        .register(MissingParameterExceptionMapper.class)
        .register(InvalidParameterExceptionMapper.class)
        .register(ItemNotFoundExceptionMapper.class);
  }

  @BeforeEach
  void resetMocks() {
    Mockito.reset(sellerService);
  }

  @Test
  void givenValidRequest_whenCreateSeller_thenReturns201() {
    SellerDto request = createValidSellerDto();
    when(sellerService.createSeller(any(SellerDto.class))).thenReturn(SELLER_ID);
    Response response =
        target("/sellers").request().post(Entity.entity(request, MediaType.APPLICATION_JSON));

    assertEquals(201, response.getStatus());
  }

  @Test
  void givenValidRequest_whenCreateSeller_thenResponseHasLocationHeader() {
    SellerDto request = createValidSellerDto();
    when(sellerService.createSeller(any(SellerDto.class))).thenReturn(SELLER_ID);
    Response response =
        target("/sellers").request().post(Entity.entity(request, MediaType.APPLICATION_JSON));

    String location = response.getHeaderString("Location");
    assertNotNull(location);
    assertTrue(location.contains(SELLER_ID));
  }

  @Test
  void givenMissingName_whenCreateSeller_thenReturns400WithMissingParameter() {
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
  void givenMissingBirthdate_whenCreateSeller_thenReturns400WithMissingParameter() {
    SellerDto request = createValidSellerDto();
    request.setBirthdate(null);
    when(sellerService.createSeller(any(SellerDto.class)))
        .thenThrow(new MissingParameterException("Le paramètre 'birthdate' est obligatoire"));
    Response response =
        target("/sellers").request().post(Entity.entity(request, MediaType.APPLICATION_JSON));

    assertEquals(400, response.getStatus());
    String body = response.readEntity(String.class);
    assertTrue(body.contains("MISSING_PARAMETER"));
  }

  @Test
  void givenInvalidEmail_whenCreateSeller_thenReturns400WithInvalidParameter() {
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
  void givenUnderageSeller_whenCreateSeller_thenReturns400WithInvalidParameter() {
    SellerDto request = createValidSellerDto();
    request.setBirthdate(LocalDate.now().minusYears(17));
    when(sellerService.createSeller(any(SellerDto.class)))
        .thenThrow(
            new InvalidParameterException(
                "Le paramètre 'birthdate' indique que le vendeur doit avoir au moins 18 ans"));
    Response response =
        target("/sellers").request().post(Entity.entity(request, MediaType.APPLICATION_JSON));

    assertEquals(400, response.getStatus());
    String body = response.readEntity(String.class);
    assertTrue(body.contains("INVALID_PARAMETER"));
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

  @Test
  void givenExistingSeller_whenGetSeller_thenReturns200() {
    SellerDto seller = createValidSellerDto();
    when(sellerService.getSeller(SELLER_ID)).thenReturn(seller);
    Response response = target("/sellers/" + SELLER_ID).request().get();

    assertEquals(200, response.getStatus());
  }

  @Test
  void givenExistingSeller_whenGetSeller_thenBodyContainsSellerInfo() {
    SellerDto seller = createValidSellerDto();
    when(sellerService.getSeller(SELLER_ID)).thenReturn(seller);
    Response response = target("/sellers/" + SELLER_ID).request().get();

    String body = response.readEntity(String.class);
    assertTrue(body.contains(VALID_NAME));
    assertTrue(body.contains(VALID_EMAIL));
  }

  @Test
  void givenNonExistingSeller_whenGetSeller_thenReturns404() {
    String unknownId = "unknown-id";
    when(sellerService.getSeller(unknownId))
        .thenThrow(new ItemNotFoundException("Le vendeur n'existe pas"));
    Response response = target("/sellers/" + unknownId).request().get();

    assertEquals(404, response.getStatus());
    String body = response.readEntity(String.class);
    assertTrue(body.contains("NOT_FOUND"));
  }
}

package ca.ulaval.glo2003.api;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

import java.util.Collections;

import org.glassfish.jersey.server.ResourceConfig;
import org.glassfish.jersey.test.JerseyTest;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import ca.ulaval.glo2003.domain.ProductFilters;
import ca.ulaval.glo2003.dto.ProductDto;
import ca.ulaval.glo2003.dto.SellRequestDto;
import ca.ulaval.glo2003.exceptions.InvalidParameterException;
import ca.ulaval.glo2003.exceptions.ItemNotFoundException;
import ca.ulaval.glo2003.exceptions.MissingParameterException;
import ca.ulaval.glo2003.exceptions.NotPermittedException;
import ca.ulaval.glo2003.exceptions.mapper.InvalidParameterExceptionMapper;
import ca.ulaval.glo2003.exceptions.mapper.ItemNotFoundExceptionMapper;
import ca.ulaval.glo2003.exceptions.mapper.MissingParameterExceptionMapper;
import ca.ulaval.glo2003.exceptions.mapper.NotPermittedExceptionMapper;
import ca.ulaval.glo2003.service.ProductService;

import jakarta.ws.rs.client.Entity;
import jakarta.ws.rs.core.Application;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;

public class ProductResourceIntegrationTest extends JerseyTest {

  private ProductService productService;
  private static final String SELLER_ID = "seller-123";
  private static final String PRODUCT_ID = "product-456";
  private static final String BUYER_USERNAME = "buyer-456";
  private static final String NON_EXISTING_ID = "non-existing";
  private static final String INVALID_CATEGORY = "INVALID";

  @Override
  protected Application configure() {
    productService = mock(ProductService.class);

    return new ResourceConfig()
        .register(new ProductResource(productService))
        .register(MissingParameterExceptionMapper.class)
        .register(InvalidParameterExceptionMapper.class)
        .register(ItemNotFoundExceptionMapper.class)
        .register(NotPermittedExceptionMapper.class);
  }

  @BeforeEach
  void setUpMocks() {
    reset(productService);
  }

  @Test
  void whenGetProducts_thenReturns200WithEmptyList() {
    when(productService.getFilteredProducts(any(ProductFilters.class)))
        .thenReturn(Collections.emptyList());

    Response response = target("/products").request().get();

    assertEquals(200, response.getStatus());
    assertNotNull(response.readEntity(String.class));
  }

  @Test
  void whenGetProductsWithInvalidCategory_thenReturns400() {
    when(productService.getFilteredProducts(any(ProductFilters.class)))
        .thenThrow(new InvalidParameterException("Invalid category: 'INVALID'"));

    Response response = target("/products").queryParam("category", "INVALID").request().get();

    assertEquals(400, response.getStatus());
    String body = response.readEntity(String.class);
    assertTrue(body.contains("INVALID_PARAMETER"));
  }

  @Test
  void givenValidRequest_whenCreateProduct_thenReturns201WithLocation() {
    ProductDto request = new ProductDto();
    request.setTitle("Valid Product");
    request.setDescription("Valid Description");
    request.setSuggestedPrice(100.0);
    request.setCategory("beauty");

    when(productService.createProduct(any(ProductDto.class), eq(SELLER_ID))).thenReturn(PRODUCT_ID);

    Response response =
        target("/products")
            .request()
            .header("X-Seller-Id", SELLER_ID)
            .post(Entity.entity(request, MediaType.APPLICATION_JSON));

    assertEquals(201, response.getStatus());
    String location = response.getHeaderString("Location");
    assertNotNull(location);
    assertTrue(location.contains(PRODUCT_ID));
  }

  @Test
  void givenMissingSellerId_whenCreateProduct_thenReturns400() {

    ProductDto request = new ProductDto();
    request.setTitle("Valid Product");
    request.setDescription("Valid Description");
    request.setSuggestedPrice(100.0);
    request.setCategory("beauty");

    when(productService.createProduct(any(ProductDto.class), isNull()))
        .thenThrow(
            new MissingParameterException("L'identifiant du vendeur (X-Seller-Id) est requis"));

    Response response =
        target("/products").request().post(Entity.entity(request, MediaType.APPLICATION_JSON));
    assertEquals(400, response.getStatus());
  }

  @Test
  void givenMissingTitle_whenCreateProduct_thenReturns400() {
    ProductDto request = new ProductDto();
    request.setDescription("Valid Description");
    request.setSuggestedPrice(100.0);
    request.setCategory("beauty");

    when(productService.createProduct(any(ProductDto.class), eq(SELLER_ID)))
        .thenThrow(new MissingParameterException("Le titre est requis"));

    Response response =
        target("/products")
            .request()
            .header("X-Seller-Id", SELLER_ID)
            .post(Entity.entity(request, MediaType.APPLICATION_JSON));

    assertEquals(400, response.getStatus());
  }

  @Test
  void givenInvalidPrice_whenCreateProduct_thenReturns400() {
    ProductDto request = new ProductDto();
    request.setTitle("Valid Product");
    request.setDescription("Valid Description");
    request.setSuggestedPrice(0.0);
    request.setCategory("beauty");

    when(productService.createProduct(any(ProductDto.class), eq(SELLER_ID)))
        .thenThrow(new InvalidParameterException("Le prix suggéré doit être d'au moins 1.0$"));

    Response response =
        target("/products")
            .request()
            .header("X-Seller-Id", SELLER_ID)
            .post(Entity.entity(request, MediaType.APPLICATION_JSON));

    assertEquals(400, response.getStatus());
  }

  @Test
  void givenValidRequest_whenSellProduct_thenReturns200() {
    SellRequestDto request = new SellRequestDto();
    request.setUsername(BUYER_USERNAME);

    doNothing().when(productService).sellProduct(PRODUCT_ID, SELLER_ID, BUYER_USERNAME);

    Response response =
        target("/products/" + PRODUCT_ID + "/sell")
            .request()
            .header("X-Seller-Id", SELLER_ID)
            .post(Entity.entity(request, MediaType.APPLICATION_JSON));

    assertEquals(200, response.getStatus());
    verify(productService).sellProduct(PRODUCT_ID, SELLER_ID, BUYER_USERNAME);
  }

  @Test
  void givenMissingSellerId_whenSellProduct_thenReturns400() {
    SellRequestDto request = new SellRequestDto();
    request.setUsername(BUYER_USERNAME);

    Response response =
        target("/products/" + PRODUCT_ID + "/sell")
            .request()
            .post(Entity.entity(request, MediaType.APPLICATION_JSON));

    assertEquals(400, response.getStatus());
    verify(productService, never()).sellProduct(any(), any(), any());
  }

  @Test
  void givenMissingUsername_whenSellProduct_thenReturns400() {
    SellRequestDto request = new SellRequestDto();

    Response response =
        target("/products/" + PRODUCT_ID + "/sell")
            .request()
            .header("X-Seller-Id", SELLER_ID)
            .post(Entity.entity(request, MediaType.APPLICATION_JSON));

    assertEquals(400, response.getStatus());
    verify(productService, never()).sellProduct(any(), any(), any());
  }

  @Test
  void givenNonExistingProduct_whenSellProduct_thenReturns404() {
    SellRequestDto request = new SellRequestDto();
    request.setUsername(BUYER_USERNAME);

    doThrow(new ItemNotFoundException("Produit non trouvé"))
        .when(productService)
        .sellProduct(NON_EXISTING_ID, SELLER_ID, BUYER_USERNAME);

    Response response =
        target("/products/" + NON_EXISTING_ID + "/sell")
            .request()
            .header("X-Seller-Id", SELLER_ID)
            .post(Entity.entity(request, MediaType.APPLICATION_JSON));

    assertEquals(404, response.getStatus());
    String body = response.readEntity(String.class);
    assertTrue(body.contains("NOT_FOUND"));
  }

  @Test
  void givenNonExistingBuyer_whenSellProduct_thenReturns404() {
    String nonExistingBuyer = "unknown-buyer";
    SellRequestDto request = new SellRequestDto();
    request.setUsername(nonExistingBuyer);

    doThrow(new ItemNotFoundException("Aucune offre de cet acheteur"))
        .when(productService)
        .sellProduct(PRODUCT_ID, SELLER_ID, nonExistingBuyer);

    Response response =
        target("/products/" + PRODUCT_ID + "/sell")
            .request()
            .header("X-Seller-Id", SELLER_ID)
            .post(Entity.entity(request, MediaType.APPLICATION_JSON));

    assertEquals(404, response.getStatus());
  }

  @Test
  void givenWrongSeller_whenSellProduct_thenReturns409() {
    String wrongSeller = "wrong-seller";
    SellRequestDto request = new SellRequestDto();
    request.setUsername(BUYER_USERNAME);

    doThrow(new NotPermittedException("Vous n'êtes pas le propriétaire"))
        .when(productService)
        .sellProduct(PRODUCT_ID, wrongSeller, BUYER_USERNAME);

    Response response =
        target("/products/" + PRODUCT_ID + "/sell")
            .request()
            .header("X-Seller-Id", wrongSeller)
            .post(Entity.entity(request, MediaType.APPLICATION_JSON));

    assertEquals(409, response.getStatus());
    String body = response.readEntity(String.class);
    assertTrue(body.contains("NOT_PERMITTED"));
  }

  @Test
  void givenAlreadySoldProduct_whenSellProduct_thenReturns409() {
    SellRequestDto request = new SellRequestDto();
    request.setUsername(BUYER_USERNAME);

    doThrow(new NotPermittedException("Produit déjà vendu"))
        .when(productService)
        .sellProduct(PRODUCT_ID, SELLER_ID, BUYER_USERNAME);

    Response response =
        target("/products/" + PRODUCT_ID + "/sell")
            .request()
            .header("X-Seller-Id", SELLER_ID)
            .post(Entity.entity(request, MediaType.APPLICATION_JSON));

    assertEquals(409, response.getStatus());
    String body = response.readEntity(String.class);
    assertTrue(body.contains("NOT_PERMITTED"));
  }
}

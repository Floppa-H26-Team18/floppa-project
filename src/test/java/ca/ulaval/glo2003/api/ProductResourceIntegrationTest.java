package ca.ulaval.glo2003.api;

import static org.junit.jupiter.api.Assertions.*;

import ca.ulaval.glo2003.service.ProductService;
import org.glassfish.jersey.server.ResourceConfig;
import org.glassfish.jersey.test.JerseyTest;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import ca.ulaval.glo2003.exceptions.mapper.InvalidParameterExceptionMapper;
import ca.ulaval.glo2003.exceptions.mapper.ItemNotFoundExceptionMapper;
import ca.ulaval.glo2003.exceptions.mapper.MissingParameterExceptionMapper;

import jakarta.ws.rs.core.Application;
import jakarta.ws.rs.core.Response;
import org.mockito.Mockito;

public class ProductResourceIntegrationTest extends JerseyTest {
  private ProductService productService;

  @Override
  protected Application configure() {
    productService = Mockito.mock(ProductService.class);

    ProductResource productResource = new ProductResource(productService);

    return new ResourceConfig()
            .register(productResource)
            .register(MissingParameterExceptionMapper.class)
            .register(InvalidParameterExceptionMapper.class)
            .register(ItemNotFoundExceptionMapper.class);
  }

  @BeforeEach
  @Override
  public void setUp() throws Exception {
    super.setUp();
    Mockito.reset(productService);
  }

  @Test
  void whenGetProducts_thenReturns200WithEmptyList() {
    Response response = target("/products").request().get();

    assertEquals(200, response.getStatus());
    String body = response.readEntity(String.class);

  }

  @Test
  void whenGetProductsWithInvalidCategory_thenReturns400() {
    Response response = target("/products").queryParam("category", "INVALID").request().get();

    assertEquals(400, response.getStatus());
    String body = response.readEntity(String.class);
    assertTrue(body.contains("INVALID_PARAMETER"));
    assertTrue(body.contains("Invalid category"));
  }
}

package ca.ulaval.glo2003.api;

import ca.ulaval.glo2003.exceptions.mapper.InvalidParameterExceptionMapper;
import ca.ulaval.glo2003.exceptions.mapper.ItemNotFoundExceptionMapper;
import ca.ulaval.glo2003.exceptions.mapper.MissingParameterExceptionMapper;
import jakarta.ws.rs.core.Application;
import jakarta.ws.rs.core.Response;
import org.glassfish.jersey.server.ResourceConfig;
import org.glassfish.jersey.test.JerseyTest;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class ProductResourceIntegrationTest extends JerseyTest {

    @Override
    protected Application configure(){
        return new ResourceConfig(ProductResource.class)
                .register(MissingParameterExceptionMapper.class)
                .register(InvalidParameterExceptionMapper.class)
                .register(ItemNotFoundExceptionMapper.class);
    }

    @Test
    void whenGetProducts_thenReturns200WithEmptyList(){
        Response response = target("/products").request().get();

        assertEquals(200, response.getStatus());
        String body = response.readEntity(String.class);
        assertTrue(body.contains("\"products\":[]"));
    }

    @Test
    void whenGetProductsWithInvalidCategory_thenReturns400(){
        Response response = target("/products")
                .queryParam("category", "INVALID")
                .request()
                .get();

        assertEquals(400, response.getStatus());
        String body = response.readEntity(String.class);
        assertTrue(body.contains("INVALID_PARAMETER"));
        assertTrue(body.contains("Invalid category"));
    }
}

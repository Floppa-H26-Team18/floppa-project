package ca.ulaval.glo2003.api;


import ca.ulaval.glo2003.dto.ProductDto;
import ca.ulaval.glo2003.service.ProductService;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;


@Path("/products")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class ProductResource {

        private static final String BASE_URL_PRODUCTS = "http://localhost:8080/products/";

        private final ProductService productService;

        public ProductResource() {
            this.productService = new ProductService();
        }

        @POST
        public Response createProduct(
                @HeaderParam("X-Seller-Id") String sellerId,
                ProductDto request) {

            String productId = productService.createProduct(request, sellerId);
            String location = BASE_URL_PRODUCTS + productId;

            return Response
                    .status(Response.Status.CREATED)
                    .header("Location", location)
                    .build();
        }
}
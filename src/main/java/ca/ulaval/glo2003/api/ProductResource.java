package ca.ulaval.glo2003.api;


import ca.ulaval.glo2003.domain.ProductCategory;
import ca.ulaval.glo2003.domain.ProductFilters;
import ca.ulaval.glo2003.dto.ProductDto;
import ca.ulaval.glo2003.dto.ProductResponsedto;
import ca.ulaval.glo2003.dto.ProductsResponsedto;
import ca.ulaval.glo2003.exceptions.InvalidParameterException;
import ca.ulaval.glo2003.service.ProductService;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;

import java.util.List;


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

        @GET
        public Response getProducts(
                @QueryParam("sellerId") String sellerId,
                @QueryParam("title") String title,
                @QueryParam("category") String category,
                @QueryParam("minPrice") Double minPrice,
                @QueryParam("maxPrice") Double maxPrice) {

            // 1. Convertir la catégorie string → enum
            ProductCategory categoryEnum = null;
            if (category != null && !category.trim().isEmpty()) {
                try {
                    categoryEnum = ProductCategory.valueOf(category.toUpperCase());
                } catch (IllegalArgumentException e) {
                    throw new InvalidParameterException(
                            "Invalid category: '" + category + "'. " +  "Accepted values: beauty, electronics, sports, apparel, housing"
                    );
                }
            }

            // 2. Créer l'objet de filtres
            ProductFilters filters = new ProductFilters(
                    sellerId,
                    title,
                    categoryEnum,
                    minPrice,
                    maxPrice
            );

            // 3. Récupérer les produits via le service
            List<ProductDto> products = productService.getFilteredProducts(filters);

            // 4. Retourner la réponse
            return Response
                    .ok(new ProductsResponsedto(products))
                    .build();
        }
}
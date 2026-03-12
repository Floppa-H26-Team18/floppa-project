package ca.ulaval.glo2003.api;

import java.util.List;

import ca.ulaval.glo2003.domain.Product;
import ca.ulaval.glo2003.domain.ProductCategory;
import ca.ulaval.glo2003.domain.ProductFilters;
import ca.ulaval.glo2003.domain.Seller;
import ca.ulaval.glo2003.dto.*;
import ca.ulaval.glo2003.dto.SellRequestDto;
import ca.ulaval.glo2003.exceptions.InvalidParameterException;
import ca.ulaval.glo2003.exceptions.MissingParameterException;
import ca.ulaval.glo2003.mappers.ProductMapper;
import ca.ulaval.glo2003.service.OfferService;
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
  private final OfferService offerService;

  public ProductResource() {
    this.productService = new ProductService();
    this.offerService = new OfferService();
  }

  public ProductResource(ProductService productService) {
    this.productService = productService;
    this.offerService = new OfferService();
  }

  @POST
  public Response createProduct(@HeaderParam("X-Seller-Id") String sellerId, ProductDto request) {

    String productId = productService.createProduct(request, sellerId);
    String location = BASE_URL_PRODUCTS + productId;

    return Response.status(Response.Status.CREATED).header("Location", location).build();
  }

  @GET
  public Response getProducts(
      @QueryParam("sellerId") String sellerId,
      @QueryParam("title") String title,
      @QueryParam("category") String category,
      @QueryParam("minPrice") Double minPrice,
      @QueryParam("maxPrice") Double maxPrice) {

    ProductCategory categoryEnum = null;
    if (category != null && !category.trim().isEmpty()) {
      try {
        categoryEnum = ProductCategory.valueOf(category.toUpperCase());
      } catch (IllegalArgumentException e) {
        throw new InvalidParameterException(
            "Invalid category: '"
                + category
                + "'. "
                + "Accepted values: beauty, electronics, sports, apparel, housing");
      }
    }

    ProductFilters filters = new ProductFilters(sellerId, title, categoryEnum, minPrice, maxPrice);

    List<ProductResponseDto> products = productService.getFilteredProducts(filters);

    return Response.ok(new ProductsResponseDto(products)).build();
  }

  @GET
  @Path("/{productId}")
  @Produces(MediaType.APPLICATION_JSON)
  public Response getProducts(@PathParam("productId") String productId) {
    Product product = productService.getProductById(productId);
    if (product == null) {
      return Response.status(Response.Status.NOT_FOUND)
          .entity(
              new ErrorResponse(
                  "NOT_FOUND", "Le produit avec l'ID '" + productId + "' n'existe pas"))
          .build();
    }
    Seller seller = productService.getSeller(product.getSellerId());

    return Response.ok(ProductMapper.toDto(product, seller)).build();
  }

  @POST
  @Path("/{productId}/sell")
  @Consumes(MediaType.APPLICATION_JSON)
  public Response sellProduct(
      @PathParam("productId") String productId,
      @HeaderParam("X-Seller-Id") String sellerId,
      SellRequestDto requestDto) {

    if (sellerId == null || sellerId.isBlank()) {
      throw new MissingParameterException("L'en-tête X-Seller-Id est requis");
    }

    if (requestDto == null
        || requestDto.getUsername() == null
        || requestDto.getUsername().isBlank()) {
      throw new MissingParameterException("Le username est requis");
    }

    productService.sellProduct(productId, sellerId, requestDto.getUsername());
    return Response.ok().build();
  }
}

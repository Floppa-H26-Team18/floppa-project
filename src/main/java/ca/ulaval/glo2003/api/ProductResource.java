package ca.ulaval.glo2003.api;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.List;
import java.util.stream.Collectors;

import ca.ulaval.glo2003.api.dto.*;
import ca.ulaval.glo2003.api.mapper.ProductMapper;
import ca.ulaval.glo2003.application.service.ProductService;
import ca.ulaval.glo2003.domain.exception.InvalidParameterException;
import ca.ulaval.glo2003.domain.exception.MissingParameterException;
import ca.ulaval.glo2003.domain.model.Offer;
import ca.ulaval.glo2003.domain.model.Product;
import ca.ulaval.glo2003.domain.model.ProductCategory;
import ca.ulaval.glo2003.domain.model.ProductFilters;
import ca.ulaval.glo2003.domain.model.Seller;
import ca.ulaval.glo2003.infrastructure.config.AppContext;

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
        this.productService = AppContext.getInstance().productService;
    }

    public ProductResource(ProductService productService) {
        this.productService = productService;
    }

    @POST
    public Response createProduct(@HeaderParam("X-Seller-Id") String sellerId, ProductDto request) {

        String productId =
                productService.createProduct(
                        request.title(),
                        request.description(),
                        request.suggestedPrice(),
                        request.category(),
                        sellerId);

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
                        "Catégorie invalide : '"
                                + category
                                + "'. "
                                + "Valeurs acceptées : beauty, electronics, sports, apparel, home");
            }
        }

        ProductFilters filters = new ProductFilters(sellerId, title, categoryEnum, minPrice, maxPrice);
        List<Product> products = productService.getFilteredProducts(filters);

        List<ProductDto> productDtos =
                products.stream()
                        .map(
                                product -> {
                                    Seller seller = productService.getSellerById(product.getSellerId());
                                    OffersStatDto offerStats = calculateOfferStatistics(product);
                                    return ProductMapper.toResponseDto(product, seller, offerStats);
                                })
                        .collect(Collectors.toList());

        return Response.ok(new ProductsDto(productDtos)).build();
    }

    @GET
    @Path("/{productId}")
    public Response getProductById(@PathParam("productId") String productId) {
        Product product = productService.getProductById(productId);
        Seller seller = productService.getSellerById(product.getSellerId());
        return Response.ok(ProductMapper.toDto1(product, seller)).build();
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
        if (requestDto == null || requestDto.username() == null || requestDto.username().isBlank()) {
            throw new MissingParameterException("Le username est requis");
        }

        productService.sellProduct(productId, sellerId, requestDto.username());
        return Response.ok().build();
    }



    private OffersStatDto calculateOfferStatistics(Product product) {
        List<Offer> offers = product.getOffers();
        if (offers.isEmpty()) {
            return new OffersStatDto(null, null, null, null, 0);
        }
        int count = offers.size();
        double sum = offers.stream().mapToDouble(Offer::getAmount).sum();
        double avgAmount =
                BigDecimal.valueOf(sum)
                        .divide(BigDecimal.valueOf(count), 2, RoundingMode.HALF_UP)
                        .doubleValue();
        return new OffersStatDto(avgAmount, null, null, null, count);
    }

    private OfferStatFullDto calculateFullOfferStatistics(Product product) {
        List<Offer> offers = product.getOffers();
        int count = offers.size();
        double sum = offers.stream().mapToDouble(Offer::getAmount).sum();
        double avgAmount =
                BigDecimal.valueOf(sum)
                        .divide(BigDecimal.valueOf(count), 2, RoundingMode.HALF_UP)
                        .doubleValue();
        return new OfferStatFullDto(avgAmount, 0.0, 0.0, null, count);
    }
}

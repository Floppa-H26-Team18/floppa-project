package ca.ulaval.glo2003.mappers;

import java.time.format.DateTimeFormatter;

import ca.ulaval.glo2003.domain.Product;
import ca.ulaval.glo2003.domain.Seller;
import ca.ulaval.glo2003.dto.OfferStatisticsDto;
import ca.ulaval.glo2003.dto.ProductDto;
import ca.ulaval.glo2003.dto.ProductResponseDto;
import ca.ulaval.glo2003.dto.SellerIdNameDto;

public final class ProductMapper {

  private static final DateTimeFormatter ISO_FORMATTER = DateTimeFormatter.ISO_DATE_TIME;

  private ProductMapper() {}

  public static ProductResponseDto toResponseDto(
      Product product, Seller seller, OfferStatisticsDto offerStats) {
    String createdAtISO = product.getCreatedAt().format(ISO_FORMATTER);
    String categoryLower = product.getCategory().name().toLowerCase();

    SellerIdNameDto sellerDto = new SellerIdNameDto(seller.getId(), seller.getName());

    return new ProductResponseDto(
        product.getId(),
        createdAtISO,
        product.getTitle(),
        product.getDescription(),
        product.getSuggestedPrice(),
        categoryLower,
        sellerDto,
        offerStats);
  }

  public static ProductDto toDto(Product product) {
    ProductDto dto = new ProductDto();
    dto.setId(product.getId());
    dto.setTitle(product.getTitle());
    dto.setDescription(product.getDescription());
    dto.setSuggestedPrice(product.getSuggestedPrice());
    dto.setCategory(product.getCategory().name().toLowerCase());
    return dto;
  }
}

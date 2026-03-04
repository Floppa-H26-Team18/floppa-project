package ca.ulaval.glo2003.mappers;

import java.time.format.DateTimeFormatter;
import java.util.stream.Collectors;

import ca.ulaval.glo2003.domain.Product;
import ca.ulaval.glo2003.domain.Seller;
import ca.ulaval.glo2003.dto.*;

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
    dto.setCreated_at(product.getCreatedAt());
    dto.setTitle(product.getTitle());
    dto.setDescription(product.getDescription());
    dto.setSuggestedPrice(product.getSuggestedPrice());
    dto.setCategory(product.getCategory().name().toLowerCase());
    dto.setOffers(
        new OfferStatDto(
            product.getAverageOfferAmount(),
            product.getminAmount(),
            product.getmaxAmount(),
            product.getOffer().stream().map(OfferMapper::toDto).collect(Collectors.toList())));

    return dto;
  }

  public static ProductDtoWhithStat toDto(Product product, Seller seller) {
    ProductDtoWhithStat dto = new ProductDtoWhithStat();
    dto.setId(product.getId());
    dto.setCreatedAt(product.getCreatedAt().format(ISO_FORMATTER));
    dto.setTitle(product.getTitle());
    dto.setDescription(product.getDescription());
    dto.setSuggestedPrice(product.getSuggestedPrice());
    dto.setCategory(product.getCategory().name().toLowerCase());
    dto.setSeller(new SellerIdNameDto(seller.getId(), seller.getName()));
    dto.setOffers(
        new OfferStatisticsDto(product.getOffer().size(), product.getAverageOfferAmount()));

    return dto;
  }
}

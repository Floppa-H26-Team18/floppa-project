package ca.ulaval.glo2003.mappers;

import java.time.format.DateTimeFormatter;
import java.util.stream.Collectors;

import ca.ulaval.glo2003.domain.Product;
import ca.ulaval.glo2003.domain.Seller;
import ca.ulaval.glo2003.dto.OfferStatisticsDto;
import ca.ulaval.glo2003.dto.ProductDto;
import ca.ulaval.glo2003.dto.SellerIdNameDto;
import ca.ulaval.glo2003.dto.ProductResponsedto;

public final class ProductMapper {

  private static final DateTimeFormatter ISO_FORMATTER = DateTimeFormatter.ISO_DATE_TIME;

  public static ProductDto toDto(Product product, Seller seller, OfferStatisticsDto offersStats) {
      ProductDto dto = new ProductDto();
      dto.setId(product.getId());
      dto.setCreatedAt(product.getCreatedAt().format(ISO_FORMATTER));
      dto.setTitle(product.getTitle());
      dto.setDescription(product.getDescription());
      dto.setSuggestedPrice(product.getSuggestedPrice());
      dto.setCategory(product.getCategory().name().toLowerCase());
      dto.setSeller(new SellerIdNameDto(seller.getId(), seller.getName()));
      dto.setOffers(offersStats);

      return dto;
  }

  public static ProductDto toDto(Product product) {
    ProductDto dto = new ProductDto();
    dto.setId(product.getId());
    dto.setTitle(product.getTitle());
    dto.setDescription(product.getDescription());
    dto.setSuggestedPrice(product.getSuggestedPrice());
    dto.setOffres(product.getOffer().stream().map(OfferMapper::toDto).collect(Collectors.toList()));
    return dto;
  }

  public static ProductDto toBasicDto(Product product) {
    ProductDto dto = new ProductDto();
    dto.setId(product.getId());
    dto.setTitle(product.getTitle());
    dto.setDescription(product.getDescription());
    dto.setSuggestedPrice(product.getSuggestedPrice());
    return dto;
  }

  public static ProductResponsedto toResponseDto(Product product) {
    String createdAtISO = product.getCreatedAt().format(ISO_FORMATTER);
    String categoryLower = product.getCategory().name().toLowerCase();

    return new ProductResponsedto(
        product.getId(),
        createdAtISO,
        product.getTitle(),
        product.getDescription(),
        product.getSuggestedPrice(),
        categoryLower);
  }
}

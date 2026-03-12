package ca.ulaval.glo2003.mappers;

import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.stream.Collectors;

import ca.ulaval.glo2003.domain.Offer;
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
    String saleStatusLower = product.getSaleStatus().name().toLowerCase();

    SelectedOfferDto selectedOfferDto = null;
    if (product.getSelectedOffer() != null) {
      Offer selectedOffer = product.getSelectedOffer();
      selectedOfferDto =
          new SelectedOfferDto(selectedOffer.getBuyerUsername(), selectedOffer.getAmount());
    }

    return new ProductResponseDto(
        product.getId(),
        createdAtISO,
        product.getTitle(),
        product.getDescription(),
        product.getSuggestedPrice(),
        categoryLower,
        sellerDto,
        offerStats,
        saleStatusLower,
        selectedOfferDto);
  }

  public static ProductDto toDto(Product product) {
    ProductDto dto = new ProductDto();
    dto.setId(product.getId());
    dto.setCreated_at(product.getCreatedAt());
    dto.setTitle(product.getTitle());
    dto.setDescription(product.getDescription());
    dto.setSuggestedPrice(product.getSuggestedPrice());
    dto.setCategory(product.getCategory().name().toLowerCase());
    /*dto.setOffers(
    new OfferStatDto(
            product.getAverageOfferAmount(),
            product.getMinAmount(),
            product.getMaxAmount(),
            product.getOffer() == null
                    ? java.util.List.of()
                    : product.getOffer().stream()
                    .map(OfferMapper::toDto)
                    .collect(Collectors.toList())));*/
    List<Offer> offerList = product.getOffer();
    boolean hasOffers = offerList != null && !offerList.isEmpty();

    dto.setOffers(
        new OfferStatDto(
            hasOffers ? product.getAverageOfferAmount() : 0.0,
            hasOffers ? product.getMinAmount() : 0.0,
            hasOffers ? product.getMaxAmount() : 0.0,
            hasOffers
                ? offerList.stream().map(OfferMapper::toDto).collect(Collectors.toList())
                : java.util.List.of()));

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

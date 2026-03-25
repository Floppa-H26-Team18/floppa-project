package ca.ulaval.glo2003.infrastructure.mapper;

import ca.ulaval.glo2003.domain.model.Offer;
import ca.ulaval.glo2003.api.dto.OfferDto;

public class OfferMapper {

  public static Offer toDomain(OfferDto request, String productId, String buyerUsername) {
    return new Offer(productId, buyerUsername, request.amount(), request.message());
  }

  public static OfferDto toDto(Offer offer) {
    return new OfferDto(
        offer.getBuyerUsername(), offer.getAmount(), offer.getMessage(), offer.getCreatedAt());
  }
}

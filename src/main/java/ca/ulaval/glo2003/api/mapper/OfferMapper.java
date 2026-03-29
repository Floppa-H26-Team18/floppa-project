package ca.ulaval.glo2003.api.mapper;

import ca.ulaval.glo2003.api.dto.OfferDto;
import ca.ulaval.glo2003.domain.model.Offer;

public class OfferMapper {

  public static Offer toDomain(OfferDto request, String productId, String buyerUsername) {
    return new Offer(productId, buyerUsername, request.amount(), request.message());
  }

  public static OfferDto toDto(Offer offer) {
    return new OfferDto(
        offer.getBuyerUsername(), offer.getAmount(), offer.getMessage(), offer.getCreatedAt());
  }
}

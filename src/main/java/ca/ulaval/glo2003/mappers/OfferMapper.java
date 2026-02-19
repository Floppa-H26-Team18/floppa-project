package ca.ulaval.glo2003.mappers;

import ca.ulaval.glo2003.domain.Offer;
import ca.ulaval.glo2003.dto.CreateOfferRequest;
import ca.ulaval.glo2003.dto.OfferDto;

public class OfferMapper {

    public Offer toEntity(CreateOfferRequest request, String productId,
                          String buyerUsername) {
        return new Offer(
                productId,
                buyerUsername,
                request.getAmount(),
                request.getMessage()
        );
    }
    public static OfferDto toDto(Offer offer) {
        return new OfferDto(
                offer.getId(),
                offer.getProductId(),
                offer.getBuyerUsername(),
                offer.getAmount(),
                offer.getMessage(),
                offer.getCreatedAt()
        );
    }
}
package ca.ulaval.glo2003.dto;

import jakarta.json.bind.annotation.JsonbNillable;


@JsonbNillable(false)
public record ProductDto(
        String id,
        String createdAt,
        String title,
        String description,
        Double suggestedPrice,
        String category,
        String saleStatus,
        SellerIdNameDto seller,
        OfferStatDto offers,
        SelectedOfferDto selectedOffer) {

}

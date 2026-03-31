package ca.ulaval.glo2003.api.dto;

import jakarta.json.bind.annotation.JsonbNillable;
import jakarta.json.bind.annotation.JsonbProperty;

@JsonbNillable(true)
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
    SelectedOfferDto selectedOffer) {}

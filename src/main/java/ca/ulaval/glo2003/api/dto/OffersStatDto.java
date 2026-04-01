package ca.ulaval.glo2003.api.dto;

import java.util.List;

import jakarta.json.bind.annotation.JsonbNillable;
import jakarta.json.bind.annotation.JsonbProperty;

@JsonbNillable(false)
public record OffersStatDto(
    @JsonbProperty(nillable = true) Double avgAmount,
    Double minAmount,
    Double maxAmount,
    List<OfferDto> items,
    int count)
    implements OfferStatDto {}

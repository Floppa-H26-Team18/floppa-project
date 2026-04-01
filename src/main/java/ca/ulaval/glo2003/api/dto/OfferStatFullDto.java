package ca.ulaval.glo2003.api.dto;

import java.util.List;

import jakarta.json.bind.annotation.JsonbNillable;

@JsonbNillable(true)
public record OfferStatFullDto(
    Double avgAmount, Double minAmount, Double maxAmount, List<OfferDto> items, int count)
    implements OfferStatDto {}

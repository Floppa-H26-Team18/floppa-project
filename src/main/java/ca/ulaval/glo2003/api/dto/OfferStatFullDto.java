package ca.ulaval.glo2003.api.dto;

import jakarta.json.bind.annotation.JsonbNillable;

import java.util.List;
@JsonbNillable(true)
public record OfferStatFullDto(
    Double avgAmount, Double minAmount, Double maxAmount, List<OfferDto> items, int count) implements OfferStatDto{

}

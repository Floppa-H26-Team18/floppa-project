package ca.ulaval.glo2003.dto;

import jakarta.json.bind.annotation.JsonbNillable;
import jakarta.json.bind.annotation.JsonbProperty;

import java.util.List;
import java.util.Optional;


@JsonbNillable(false)
public record OfferStatDto(
        @JsonbProperty(nillable = true)
        Double avgAmount,
        Double minAmount,
        Double maxAmount,
        List<OfferDto> items,
        int count) {

}

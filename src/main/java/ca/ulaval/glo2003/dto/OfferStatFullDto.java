package ca.ulaval.glo2003.dto;

import java.util.List;

public record OfferStatFullDto(
        Double avgAmount,
        Double minAmount,
        Double maxAmount,
        List<OfferDto> items,
        int count
) {
}

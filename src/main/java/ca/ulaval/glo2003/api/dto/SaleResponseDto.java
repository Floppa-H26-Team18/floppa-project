package ca.ulaval.glo2003.api.dto;

import java.time.LocalDate;

public record SaleResponseDto(
        String productId,
        Double price,
        LocalDate date
) {}
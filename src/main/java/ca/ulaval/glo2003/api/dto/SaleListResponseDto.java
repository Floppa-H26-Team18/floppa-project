package ca.ulaval.glo2003.api.dto;

import java.util.List;

public record SaleListResponseDto(
        List<SaleResponseDto> sales
) {

}
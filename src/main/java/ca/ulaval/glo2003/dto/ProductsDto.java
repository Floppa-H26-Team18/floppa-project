package ca.ulaval.glo2003.dto;

import java.util.List;

public record ProductsDto(List<ProductDto> products) {
    public ProductsDto(List<ProductDto> products) {
        this.products = products;
    }
}

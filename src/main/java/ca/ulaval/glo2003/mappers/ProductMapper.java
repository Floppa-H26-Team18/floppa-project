package ca.ulaval.glo2003.mappers;

import ca.ulaval.glo2003.domain.Product;
import ca.ulaval.glo2003.dto.ProductDto;

public final class ProductMapper {

    public static ProductDto toDto(Product product) {
        ProductDto dto = new ProductDto();
        dto.setId(product.getId());
        dto.setTitle(product.getTitle());
        dto.setDescription(product.getDescription());
        dto.setSuggestedPrice(product.getSuggestedPrice());
        return dto;
    }

    public static ProductDto toBasicDto(Product product) {
        ProductDto dto = new ProductDto();
        dto.setId(product.getId());
        dto.setTitle(product.getTitle());
        dto.setDescription(product.getDescription());
        dto.setSuggestedPrice(product.getSuggestedPrice());
        return dto;
    }
}

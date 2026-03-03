package ca.ulaval.glo2003.dto;

import java.util.List;

public class ProductsResponseDto {
  private List<ProductResponseDto> products;

  public ProductsResponseDto() {}

  public ProductsResponseDto(List<ProductResponseDto> products) {
    this.products = products;
  }

  public List<ProductResponseDto> getProducts() {
    return products;
  }

  public void setProducts(List<ProductResponseDto> products) {
    this.products = products;
  }
}

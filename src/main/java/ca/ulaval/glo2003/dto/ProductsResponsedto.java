package ca.ulaval.glo2003.dto;

import java.util.List;

public class ProductsResponsedto {
  private List<ProductResponsedto> products;

  public ProductsResponsedto(List<ProductResponsedto> products) {
    this.products = products;
  }

  public List<ProductResponsedto> getProducts() {
    return products;
  }

  public void setProducts(List<ProductResponsedto> products) {
    this.products = products;
  }
}

package ca.ulaval.glo2003.dto;

import java.util.List;

public class ProductsResponsedto {
    private List<ProductDto> products;

    public ProductsResponsedto(List<ProductDto> products) {
        this.products = products;
    }

    public List<ProductDto> getProducts() { return products; }
    public void setProducts(List<ProductDto> products) { this.products = products; }
}
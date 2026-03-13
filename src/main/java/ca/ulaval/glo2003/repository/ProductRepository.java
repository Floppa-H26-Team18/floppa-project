package ca.ulaval.glo2003.repository;

import ca.ulaval.glo2003.domain.Product;
import ca.ulaval.glo2003.domain.ProductFilters;

import java.util.List;

public interface ProductRepository {
    void save(Product product);

    void clear();

    Product findById(String id);

    List<Product> findAll(ProductFilters filters);

}

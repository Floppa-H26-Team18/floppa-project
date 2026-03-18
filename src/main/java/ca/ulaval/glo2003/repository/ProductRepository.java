package ca.ulaval.glo2003.repository;

import java.util.List;

import ca.ulaval.glo2003.domain.Product;
import ca.ulaval.glo2003.domain.ProductFilters;

public interface ProductRepository {
  void save(Product product);

  void clear();

  Product findById(String id);

  List<Product> findAll(ProductFilters filters);
}

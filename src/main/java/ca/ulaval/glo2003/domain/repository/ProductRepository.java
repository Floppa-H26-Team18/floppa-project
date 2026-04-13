package ca.ulaval.glo2003.domain.repository;

import java.util.List;

import ca.ulaval.glo2003.domain.model.Product;
import ca.ulaval.glo2003.domain.model.ProductFilters;
import ca.ulaval.glo2003.domain.model.ReviewerProduct;

public interface ProductRepository {
    void save(Product product);

    void clear();

    Product findById(String id);

    List<Product> findAll(ProductFilters filters);

    void saveReviewerProduct(ReviewerProduct reviewer);
}

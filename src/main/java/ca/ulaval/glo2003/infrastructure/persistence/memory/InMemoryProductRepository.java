package ca.ulaval.glo2003.infrastructure.persistence.memory;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import ca.ulaval.glo2003.domain.exception.AlreadyExistsException;
import ca.ulaval.glo2003.domain.exception.ItemNotFoundException;
import ca.ulaval.glo2003.domain.model.Product;
import ca.ulaval.glo2003.domain.model.ProductFilters;
import ca.ulaval.glo2003.domain.model.ReviewerProduct;
import ca.ulaval.glo2003.domain.repository.ProductRepository;

public class InMemoryProductRepository implements ProductRepository {
    private final Map<String, Product> products = new HashMap<>();
    private final Map<String, ReviewerProduct> reviewerProducts = new HashMap<>();

    public InMemoryProductRepository() {
    }

    public void save(Product product) {
        products.put(product.getId(), product);
    }

    @Override
    public void saveReviewerProduct(ReviewerProduct reviewer) {
        Product product = findById(reviewer.getProductid());

        if(product.getReviewers().stream()
                .anyMatch(o -> o.getReviewer().equals(reviewer.getReviewer())))
            throw new AlreadyExistsException(
                    reviewer.getReviewer() + "' a déjà donné son avis pour ce produit");
        else {
            reviewerProducts.put(reviewer.getId(), reviewer);
            product.addReviewer(reviewer);

        }
    }

    public void clear() {
        products.clear();
    }

    public List<Product> findAll(ProductFilters filters) {
        return products.values().stream()
                .filter(product -> matchesFilters(product, filters))
                .collect(Collectors.toList());
    }


    private boolean matchesFilters(Product product, ProductFilters filters) {

        if (filters.getSellerId() != null && !product.getSellerId().equals(filters.getSellerId())) {
            return false;
        }

        if (filters.getTitle() != null
                && !product.getTitle().toLowerCase().contains(filters.getTitle().toLowerCase())) {
            return false;
        }

        if (filters.getCategory() != null && product.getCategory() != filters.getCategory()) {
            return false;
        }

        if (filters.getMinPrice() != null && product.getSuggestedPrice() < filters.getMinPrice()) {
            return false;
        }

        if (filters.getMaxPrice() != null && product.getSuggestedPrice() > filters.getMaxPrice()) {
            return false;
        }

        return true;
    }

    public Product findById(String id) {
        Product product = products.get(id);
        if (product == null) {
            throw new ItemNotFoundException(String.format("Ce produit n'existe pas."));
        }
        return product;
    }
}

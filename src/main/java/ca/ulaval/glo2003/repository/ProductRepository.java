package ca.ulaval.glo2003.repository;

import ca.ulaval.glo2003.domain.Product;
import ca.ulaval.glo2003.domain.ProductFilters;import ca.ulaval.glo2003.exceptions.ItemNotFoundException;

import java.util.HashMap;
import java.util.List;import java.util.Map;import java.util.stream.Collectors;

public class ProductRepository {

    private static final ProductRepository INSTANCE = new ProductRepository();

    private final Map<String, Product> products = new HashMap<>();

    private ProductRepository() {
    }

    public void save(Product product) {
        products.put(product.getId(), product);
    }

    public static ProductRepository getInstance() {
        return INSTANCE;
    }

    public void clear(){
        products.clear();
    }

    public List<Product> findAll(ProductFilters filters) {
        return products.values().stream()
                .filter(product -> matchesFilters(product, filters))
                .collect(Collectors.toList());
    }

    private boolean matchesFilters(Product product, ProductFilters filters) {

        if (filters.getSellerId() != null &&
                !product.getSellerId().equals(filters.getSellerId())) {
            return false;
        }

        if (filters.getTitle() != null &&
                !product.getTitle().toLowerCase().contains(filters.getTitle().toLowerCase())) {
            return false;
        }

        if (filters.getCategory() != null &&
                product.getCategory() != filters.getCategory()) {
            return false;
        }

        if (filters.getMinPrice() != null &&
                product.getSuggestedPrice() < filters.getMinPrice()) {
            return false;
        }

        if (filters.getMaxPrice() != null &&
                product.getSuggestedPrice() > filters.getMaxPrice()) {
            return false;
        }

        return true;
    }

    public Product findById(String id) {
        Product product = products.get(id);
        if (product == null){
            throw new ItemNotFoundException(
                    String.format("Ce produit n'existe pas."));
        }
        return product;
    }
}

package ca.ulaval.glo2003.repository;

import ca.ulaval.glo2003.domain.Product;
import ca.ulaval.glo2003.domain.ProductFilters;


import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class ProductRepository {

    private static final Map<String, Product> produits = new HashMap<>();

    public void save(Product product) {
        produits.put(product.getId(), product);
    }

    public boolean existe(String id) {
        return produits.containsKey(id);
    }

    public List<Product> findAll(ProductFilters filters) {
        return produits.values().stream()
                .filter(product -> matchesFilters(product, filters))
                .collect(Collectors.toList());
    }

    private boolean matchesFilters(Product product, ProductFilters filters) {
        if (filters.getSellerId() != null) {
            if (!product.getSellerId().equals(filters.getSellerId())) {
                return false;
            }
        }

        if (filters.getTitle() != null) {
            String productTitle = product.getTitle().toLowerCase();
            String filterTitle = filters.getTitle().toLowerCase();
            if (!productTitle.contains(filterTitle)) {
                return false;
            }
        }

        if (filters.getCategory() != null) {
            if (product.getCategory() != filters.getCategory()) {
                return false;
            }
        }

        if (filters.getMinPrice() != null) {
            if (product.getSuggestPrice() < filters.getMinPrice()) {
                return false;
            }
        }

        if (filters.getMaxPrice() != null) {
            return !(product.getSuggestPrice() > filters.getMaxPrice());
        }

        return true;
    }
}

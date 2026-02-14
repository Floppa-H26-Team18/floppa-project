package ca.ulaval.glo2003.repository;

import ca.ulaval.glo2003.domain.Product;

import java.util.HashMap;
import java.util.Map;

public class ProductRepository {

    private static final Map<String, Product> produits = new HashMap<>();

    public void save(Product product) {
        produits.put(product.getId(), product);
    }

    public boolean existe(String id) {
        return produits.containsKey(id);
    }


}

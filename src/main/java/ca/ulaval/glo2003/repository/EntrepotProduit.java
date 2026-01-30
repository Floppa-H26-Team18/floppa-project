package ca.ulaval.glo2003.repository;

import ca.ulaval.glo2003.domain.Produit;

import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

public class EntrepotProduit {

    private final Map<String, Produit> produits = new HashMap<>();

    public void sauvegarder(Produit produit) {
        produits.put(produit.getId(), produit);
    }

    public boolean existe(String id) {
        return produits.containsKey(id);
    }
}

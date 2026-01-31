package ca.ulaval.glo2003.repository;

import ca.ulaval.glo2003.domain.Vendeur;

import java.util.ArrayList;
import java.util.List;

public class VendeurRepository {

    private final List<Vendeur> vendeurs = new ArrayList<>();

    public void sauvegarder(Vendeur vendeur) {
        vendeurs.add(vendeur);
    }
}
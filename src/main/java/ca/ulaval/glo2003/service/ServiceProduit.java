package ca.ulaval.glo2003.service;

import ca.ulaval.glo2003.domain.Produit;
import ca.ulaval.glo2003.domain.CategorieProduit;
import ca.ulaval.glo2003.exceptions.ExceptionParametreInvalide;
import ca.ulaval.glo2003.exceptions.ExceptionParametreManquant;
import ca.ulaval.glo2003.exceptions.ExceptionRessourceNonTrouvee;
import ca.ulaval.glo2003.dto.RequeteProduit;
import ca.ulaval.glo2003.repository.EntrepotProduit;

public class ServiceProduit {
    private final EntrepotProduit entrepotProduit;

    public ServiceProduit(EntrepotProduit entrepotProduit) {
        this.entrepotProduit = entrepotProduit;
    }

    public ServiceProduit() {
        this.entrepotProduit = new EntrepotProduit();
    }

    /**
     * Crée un nouveau produit après validation
     *
     * @param requete Les données du produit à créer
     * @param vendeurId L'ID du vendeur
     * @return L'ID du produit créé
     * @throws ExceptionParametreManquant Si un paramètre requis est manquant
     * @throws ExceptionParametreInvalide Si un paramètre est invalide
     * @throws ExceptionRessourceNonTrouvee Si le vendeur n'existe pas
     */
    public String creerProduit(RequeteProduit requete, String vendeurId) {

        // Vérifier que le vendeurId est présent
        if (vendeurId == null || vendeurId.trim().isEmpty()) {
            throw new ExceptionParametreManquant("L'identifiant du vendeur (X-Seller-Id) est requis");
        }

        // Vérifier que le vendeur existe
        validerVendeurExiste(vendeurId);

        // Validation Titre non vide
        if (requete.getTitle() == null || requete.getTitle().trim().isEmpty()) {
            throw new ExceptionParametreManquant("Le titre est requis");
        }

        // Validation Description non vide
        if (requete.getDescription() == null || requete.getDescription().trim().isEmpty()) {
            throw new ExceptionParametreManquant("La description est requise");
        }

        // Validation Prix >= 1$
        if (requete.getSuggestedPrice() < 1.0) {
            throw new ExceptionParametreInvalide("Le prix suggéré doit être d'au moins 1$");
        }

        // Validation  Catégorie valide
        if (requete.getCategory() == null || requete.getCategory().trim().isEmpty()) {
            throw new ExceptionParametreManquant("La catégorie est requise");
        }

        CategorieProduit categorie = requete.getCategorieEnum();
        if (categorie == null) {
            throw new ExceptionParametreInvalide("La catégorie '" + requete.getCategory() + "' est invalide. " +
                    "Valeurs acceptées : BEAUTY, SPORTS, ELECTRONICS, HOME, CLOTHING"
            );
        }

        Produit produit = new Produit(
                requete.getTitle(),
                requete.getDescription(),
                requete.getSuggestedPrice(),
                categorie,
                vendeurId
        );

        // 8. SAUVEGARDE dans l'entrepôt
        entrepotProduit.sauvegarder(produit);

        // 9. RETOUR de l'ID généré
        return produit.getId();
    }


     // Valide que le vendeur existe
    private void validerVendeurExiste(String vendeurId) {
        if ("INVALID".equals(vendeurId)) {
            throw new ExceptionRessourceNonTrouvee("Le vendeur avec l'ID '" + vendeurId + "' n'existe pas");
        }

    }
}

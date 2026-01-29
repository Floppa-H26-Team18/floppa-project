package ca.ulaval.glo2003.domain;

import java.time.LocalDateTime;
import java.util.UUID;

public class Produit {
    private String id;
    private String titre;
    private String description;
    private double prixSuggere;
    private CategorieProduit categorie;
    private LocalDateTime dateCreation;
    private String vendeurId;

    public Produit ( String titre, String description, double prixSuggere, CategorieProduit categorie,
                     String vendeurId){
        this.id = UUID.randomUUID().toString();
        this.titre = titre;
        this.description = description;
        this.prixSuggere = prixSuggere;
        this.categorie = categorie;
        this.dateCreation = LocalDateTime.now();
        this.vendeurId = vendeurId;
    }

    public String getId(){
        return this.id;
    }

    public String getTitre(){
        return this.titre;
    }

    public String getDescription(){
        return this.description;
    }

    public double getPrixSuggere(){
        return this.prixSuggere;
    }

    public CategorieProduit getCategorie(){
        return this.categorie;
    }

    public LocalDateTime getDateCreation(){
        return this.dateCreation;
    }

    public String getVendeurId() {
        return vendeurId;
    }
}

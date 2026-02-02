package ca.ulaval.glo2003.domain;

import java.time.LocalDateTime;
import java.util.UUID;

public class Product {
    private final String id;
    private final String title;
    private final String description;
    private final double SuggestPrice;
    private final ProductCategory categorie;
    private final LocalDateTime createAt;
    private final String vendeurId;

    public Product(String title, String description, double SuggestPrice, ProductCategory categorie,
                   String vendeurId){
        this.id = UUID.randomUUID().toString();
        this.title = title;
        this.description = description;
        this.SuggestPrice = SuggestPrice;
        this.categorie = categorie;
        this.createAt = LocalDateTime.now();
        this.vendeurId = vendeurId;
    }

    public String getId(){
        return this.id;
    }

    public String getTitre(){return this.title;}

    public String getDescription(){
        return this.description;
    }

    public double getSuggestPrice(){
        return this.SuggestPrice;
    }

    public ProductCategory getCategorie(){
        return this.categorie;
    }

    public LocalDateTime getCreateAt(){
        return this.createAt;
    }

    public String getVendeurId() {
        return vendeurId;
    }
}

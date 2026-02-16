package ca.ulaval.glo2003.domain;

import java.time.LocalDateTime;
import java.util.UUID;

public class Product {
    private final String id;
    private final String title;
    private final String description;
    private final double suggestPrice;
    private final ProductCategory category;
    private final LocalDateTime createdAt;
    private final String sellerId;

    public Product(String title, String description, double suggestPrice, ProductCategory category,
                   String vendeurId){
        this.id = UUID.randomUUID().toString();
        this.title = title;
        this.description = description;
        this.suggestPrice = suggestPrice;
        this.category = category;
        this.createdAt = LocalDateTime.now();
        this.sellerId = vendeurId;
    }

    public String getId(){
        return this.id;
    }

    public String getTitle(){return this.title;}

    public String getDescription(){
        return this.description;
    }

    public double getSuggestPrice(){
        return this.suggestPrice;
    }

    public ProductCategory getCategory(){
        return this.category;
    }

    public LocalDateTime getCreatedAt(){
        return this.createdAt;
    }

    public String getSellerId() {
        return sellerId;
    }
}

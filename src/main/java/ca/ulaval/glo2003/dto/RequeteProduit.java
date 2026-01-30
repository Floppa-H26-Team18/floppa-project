package ca.ulaval.glo2003.dto;

import ca.ulaval.glo2003.domain.CategorieProduit;

public class RequeteProduit {
    private String title;
    private String description;
    private double suggestedPrice;
    private String category;

    public RequeteProduit(){
    }

    public String getTitle() {
        return title;
    }

    public String getDescription() {
        return description;
    }

    public double getSuggestedPrice() {
        return suggestedPrice;
    }

    public String getCategory() {
        return category;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public void setSuggestedPrice(double suggestedPrice) {
        this.suggestedPrice = suggestedPrice;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    // Méthode utilitaire pour convertir le String en enum
    public CategorieProduit getCategorieEnum() {
        if (category == null) {
            return null;
        }
        try {
            return CategorieProduit.valueOf(category.toUpperCase());
        } catch (IllegalArgumentException e) {
            return null;
        }
    }
}

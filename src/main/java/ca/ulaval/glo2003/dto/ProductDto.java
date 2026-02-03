package ca.ulaval.glo2003.dto;

import ca.ulaval.glo2003.domain.ProductCategory;

public class ProductDto {
    private String title;

    private String id;
    private String description;
    private double suggestedPrice;
    private String category;

    public ProductDto(){
    }

    public String getTitle() {
        return title;
    }

    public String getId() {
        return id;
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

    public ProductCategory getCategoryEnum() {
        if (category == null) {
            return null;
        }
        try {
            return ProductCategory.valueOf(category.toUpperCase());
        } catch (IllegalArgumentException e) {
            return null;
        }
    }
    public void setId(String id) { this.id = id; }

}

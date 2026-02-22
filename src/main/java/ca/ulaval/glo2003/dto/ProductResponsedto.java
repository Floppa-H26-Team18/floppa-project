package ca.ulaval.glo2003.dto;

public class ProductResponsedto {
    private String id;
    private String createdAt;
    private String title;
    private String description;
    private double suggestedPrice;
    private String category;

    public ProductResponsedto(String id, String createdAt, String title, String description,
                              double suggestedPrice, String category) {
        this.id = id;
        this.createdAt = createdAt;
        this.title = title;
        this.description = description;
        this.suggestedPrice = suggestedPrice;
        this.category = category;

    }

    public String getId() { return id; }
    public String getCreatedAt() { return createdAt; }
    public String getTitle() { return title; }
    public String getDescription() { return description; }
    public double getSuggestedPrice() { return suggestedPrice; }
    public String getCategory() { return category; }

}

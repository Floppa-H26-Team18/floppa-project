package ca.ulaval.glo2003.dto;

public class ProductDto {
  private String id;
  private String title;
  private String description;
  private double suggestedPrice;
  private String category;

  public ProductDto() {}

  public String getId() {
    return id;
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

  public void setId(String id) {
    this.id = id;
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
}

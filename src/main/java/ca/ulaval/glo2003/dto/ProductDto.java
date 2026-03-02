package ca.ulaval.glo2003.dto;

import java.util.ArrayList;
import java.util.List;

import ca.ulaval.glo2003.domain.ProductCategory;

public class ProductDto {
  private String title;

  private String id;
  private String description;
  private double suggestedPrice;
  private String category;

  public ProductDto() {}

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

  public void setId(String id) {
    this.id = id;
  }

  private List<OfferDto> offres = new ArrayList<>();

  public List<OfferDto> getOffres() {
    return offres;
  }

  public void setOffres(List<OfferDto> offres) {
    this.offres = offres;
  }
}

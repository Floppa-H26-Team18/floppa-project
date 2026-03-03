package ca.ulaval.glo2003.dto;

import ca.ulaval.glo2003.domain.Offer;import java.util.ArrayList;import java.util.List;public class ProductDto {
  private String id;
  private String title;
  private String description;
  private double suggestedPrice;
  private String category;
  private double avgAmount;
  private double minAmount;
  private double maxAmount;
  private List<OfferDto> offers = new ArrayList<>();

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

  public double getAvgAmount() {
    return avgAmount;
  }

  public double getMinAmount() {
    return minAmount;
  }

  public double getMaxAmount() {
    return maxAmount;
  }

  public List<OfferDto> getOffers() {
    return offers;
  }

  public void setOffers(List<OfferDto> offers) {
    this.offers = offers;
  }
  public void setAvgAmount(double averageOfferAmount) {
    this.avgAmount = averageOfferAmount;
  }

  public void setMinAmount(double minAmount) {
    this.minAmount = minAmount;
  }

  public void setMaxAmount(double maxAmount) {
    this.maxAmount = maxAmount;
  }
}

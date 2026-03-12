package ca.ulaval.glo2003.dto;

import java.time.LocalDateTime;

import jakarta.json.bind.annotation.JsonbNillable;

@JsonbNillable
public class ProductDto {
  private String id;
  private String title;
  private String description;
  private double suggestedPrice;
  private String category;
  private LocalDateTime created_at;
  private OfferStatDto offers;
  private SelectedOfferDto selectedOffer;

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

  public LocalDateTime getCreated_at() {
    return this.created_at;
  }

  public void setCreated_at(LocalDateTime createdAt) {
    this.created_at = createdAt;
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

  public OfferStatDto getOffers() {
    return this.offers;
  }

  public void setOffers(OfferStatDto offers) {
    this.offers = offers;
  }

  public SelectedOfferDto getSelectedOffer() {
    return selectedOffer;
  }

  public void setSelectedOffer(SelectedOfferDto selectedOffer) {
    this.selectedOffer = selectedOffer;
  }
}

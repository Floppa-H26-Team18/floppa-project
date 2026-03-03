package ca.ulaval.glo2003.dto;
import java.util.List;
import java.util.ArrayList;

import ca.ulaval.glo2003.domain.ProductCategory;

public class ProductDto {
  private String title;
  private SellerIdNameDto seller;
  private OfferStatisticsDto offers;
  private String id;
  private String createdAt;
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

  public String getCreatedAt() {
    return createdAt;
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

  public void setCreatedAt(String createdAt) {
    this.createdAt = createdAt;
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

    public SellerIdNameDto getSeller() { return seller; }

    public void setSeller(SellerIdNameDto seller) { this.seller = seller; }

  public OfferStatisticsDto getOffers() {
    return offers;
  }

  public void setOffers(OfferStatisticsDto offers) {
    this.offers = offers;
  }
}

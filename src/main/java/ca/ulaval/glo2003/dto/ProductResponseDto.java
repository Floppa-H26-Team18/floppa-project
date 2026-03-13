package ca.ulaval.glo2003.dto;

public class ProductResponseDto {
  private String id;
  private String createdAt;
  private String title;
  private String description;
  private double suggestedPrice;
  private String category;
  private SellerIdNameDto seller;
  private OfferStatisticsDto offers;
  private String saleStatus;
  private SelectedOfferDto selectedOffer;

  public ProductResponseDto() {}

  public ProductResponseDto(
      String id,
      String createdAt,
      String title,
      String description,
      double suggestedPrice,
      String category,
      SellerIdNameDto seller,
      OfferStatisticsDto offers,
      String saleStatus,
      SelectedOfferDto selectedOffer) {
    this.id = id;
    this.createdAt = createdAt;
    this.title = title;
    this.description = description;
    this.suggestedPrice = suggestedPrice;
    this.category = category;
    this.seller = seller;
    this.offers = offers;
    this.saleStatus = saleStatus;
    this.selectedOffer = selectedOffer;
  }

  public String getId() {
    return id;
  }

  public void setId(String id) {
    this.id = id;
  }

  public String getCreatedAt() {
    return createdAt;
  }

  public void setCreatedAt(String createdAt) {
    this.createdAt = createdAt;
  }

  public String getTitle() {
    return title;
  }

  public void setTitle(String title) {
    this.title = title;
  }

  public String getDescription() {
    return description;
  }

  public void setDescription(String description) {
    this.description = description;
  }

  public double getSuggestedPrice() {
    return suggestedPrice;
  }

  public void setSuggestedPrice(double suggestedPrice) {
    this.suggestedPrice = suggestedPrice;
  }

  public String getCategory() {
    return category;
  }

  public void setCategory(String category) {
    this.category = category;
  }

  public SellerIdNameDto getSeller() {
    return seller;
  }

  public void setSeller(SellerIdNameDto seller) {
    this.seller = seller;
  }

  public OfferStatisticsDto getOffers() {
    return offers;
  }

  public void setOffers(OfferStatisticsDto offers) {
    this.offers = offers;
  }

  public String getSaleStatus() {
    return saleStatus;
  }

  public void setSaleStatus(String saleStatus) {
    this.saleStatus = saleStatus;
  }

  public SelectedOfferDto getSelectedOffer() {
    return selectedOffer;
  }

  public void setSelectedOffer(SelectedOfferDto selectedOffer) {
    this.selectedOffer = selectedOffer;
  }
}

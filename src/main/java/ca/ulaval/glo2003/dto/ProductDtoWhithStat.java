package ca.ulaval.glo2003.dto;

public class ProductDtoWhithStat {

  private String id;
  private String createdAt;
  private String title;
  private String description;
  private double suggestedPrice;
  private String category;

  private SellerIdNameDto seller;
  private OfferStatisticsDto offers;

  public ProductDtoWhithStat() {}

  public String getId() {
    return this.id;
  }

  public OfferStatisticsDto getOffers() {
    return offers;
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

  public SellerIdNameDto getSeller() {
    return seller;
  }

  public void setOffers(OfferStatisticsDto offers) {
    this.offers = offers;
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

  public void setId(String id) {
    this.id = id;
  }

  public void setSeller(SellerIdNameDto sellerIdNameDto) {
    this.seller = sellerIdNameDto;
  }

  public String getTitle() {
    return this.title;
  }
}

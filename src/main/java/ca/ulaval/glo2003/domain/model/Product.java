package ca.ulaval.glo2003.domain.model;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

import ca.ulaval.glo2003.domain.exception.InvalidParameterException;
import ca.ulaval.glo2003.domain.exception.ItemNotFoundException;
import ca.ulaval.glo2003.domain.exception.MissingParameterException;
import ca.ulaval.glo2003.domain.exception.NotPermittedException;

public class Product {
  private static final double MINIMUM_PRICE = 1.0;

  private final String id;
  private final String title;
  private final String description;
  private final Double suggestedPrice;
  private final ProductCategory category;
  private final LocalDateTime createdAt;
  private final String sellerId;
  private List<Offer> offers = new ArrayList<>();
  private List<ReviewerProduct> reviewers = new ArrayList<>();
  private SaleStatus saleStatus;
  private Offer selectedOffer;

  public Product(
      String title,
      String description,
      Double suggestedPrice,
      ProductCategory category,
      String sellerId) {
    validateTitle(title);
    validateDescription(description);
    validatePrice(suggestedPrice);
    validateCategory(category);

    this.id = UUID.randomUUID().toString();
    this.title = title;
    this.description = description;
    this.suggestedPrice = suggestedPrice;
    this.category = category;
    this.createdAt = LocalDateTime.now();
    this.sellerId = sellerId;
    this.saleStatus = SaleStatus.ONGOING;
    this.selectedOffer = null;
  }

  public Product(
      String id,
      String title,
      String description,
      Double suggestedPrice,
      ProductCategory category,
      String sellerId,
      LocalDateTime createdAt,
      SaleStatus saleStatus) {
    this.id = id;
    this.title = title;
    this.description = description;
    this.suggestedPrice = suggestedPrice;
    this.category = category;
    this.sellerId = sellerId;
    this.createdAt = createdAt;
    this.saleStatus = saleStatus;
    this.offers = new ArrayList<>();
    this.reviewers = new ArrayList<>();
    this.selectedOffer = null;
  }

  public void setSelectedOffer(Offer offer) {
    this.selectedOffer = offer;
  }

  private void validateTitle(String title) {
    if (title == null) {
      throw new MissingParameterException("Le titre est requis.");
    }
    if (title.trim().isEmpty()) {
      throw new InvalidParameterException("Le titre ne peut pas etre vide.");
    }
  }

  private void validateDescription(String description) {
    if (description == null) {
      throw new MissingParameterException("La description est requise.");
    }
    if (description.trim().isEmpty()) {
      throw new InvalidParameterException("La description est requise.");
    }
  }

  private void validatePrice(Double price) {
    if (price == null) {
      throw new MissingParameterException("Le prix suggéré est requis.");
    }
    if (price < MINIMUM_PRICE) {
      throw new InvalidParameterException(
              "Le prix suggéré doit être d'au moins " + MINIMUM_PRICE + "$");
    }
  }

  private void validateCategory(ProductCategory category) {
    if (category == null) {
      throw new MissingParameterException("La catégorie est requise.");
    }
    if (category.toString().isEmpty()) {
      throw new MissingParameterException("La catégorie est requise.");
    }
  }

  public void sell(Offer offer) {
    if (isSold()) {
      throw new NotPermittedException("Ce produit est deja vendu.");
    }
    if (!hasOfferFromBuyer(offer.getBuyerUsername())) {
      throw new ItemNotFoundException("Aucune offre de ce vendeur.");
    }

    this.selectedOffer = offer;
    this.saleStatus = SaleStatus.SOLD;
  }

  public boolean isSold() {
    return saleStatus == SaleStatus.SOLD;
  }

  public Offer getSelectedOffer() {
    return selectedOffer;
  }

  public SaleStatus getSaleStatus() {
    return saleStatus;
  }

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

  public ProductCategory getCategory() {
    return category;
  }

  public LocalDateTime getCreatedAt() {
    return createdAt;
  }

  public String getSellerId() {
    return sellerId;
  }

  public List<Offer> getOffers() {
    return offers;
  }

  public List<ReviewerProduct> getReviewers() {
    return reviewers;
  }

  public Double getAverageOfferAmount() {
    if (offers == null || offers.isEmpty()) return null;
    return offers.stream().mapToDouble(Offer::getAmount).average().orElse(0.0);
  }

  public Double getMinAmount() {
    if (offers == null || offers.isEmpty()) return null;
    return offers.stream().mapToDouble(Offer::getAmount).min().orElse(0.0);
  }

  public Double getMaxAmount() {
    if (offers == null || offers.isEmpty()) return null;
    return offers.stream().mapToDouble(Offer::getAmount).max().orElse(0.0);
  }

  public boolean hasOfferFromBuyer(String buyerUsername) {
    return this.offers.stream().anyMatch(offer -> offer.getBuyerUsername().equals(buyerUsername));
  }

  public void addOffer(Offer offer) {
    this.offers.add(offer);
  }

  public void addReviewer(ReviewerProduct reviewer) {
    this.reviewers.add(reviewer);
  }
}

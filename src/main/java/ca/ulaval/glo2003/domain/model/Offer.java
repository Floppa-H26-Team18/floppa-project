package ca.ulaval.glo2003.domain.model;

import java.time.LocalDateTime;
import java.util.UUID;

public class Offer {
  private final String id;
  private final String productId;
  private final String buyerUsername;
  private final Double amount;
  private final String message;
  private final LocalDateTime createdAt;

  public Offer(String productId, String buyerUsername, Double amount, String message) {
    this.id = UUID.randomUUID().toString();
    this.productId = productId;
    this.buyerUsername = buyerUsername;
    this.amount = amount;
    this.message = message;
    this.createdAt = LocalDateTime.now();
  }

  public Offer(
      String id,
      String productId,
      String buyerUsername,
      Double amount,
      String message,
      LocalDateTime createdAt) {
    this.id = id;
    this.productId = productId;
    this.buyerUsername = buyerUsername;
    this.amount = amount;
    this.message = message;
    this.createdAt = createdAt;
  }

  public String getId() {
    return this.id;
  }

  public String getProductId() {
    return this.productId;
  }

  public String getBuyerUsername() {
    return this.buyerUsername;
  }

  public Double getAmount() {
    return this.amount;
  }

  public String getMessage() {
    return this.message;
  }

  public LocalDateTime getCreatedAt() {
    return this.createdAt;
  }
}

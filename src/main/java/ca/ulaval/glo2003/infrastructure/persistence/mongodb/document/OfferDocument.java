package ca.ulaval.glo2003.infrastructure.persistence.mongodb.document;

import java.time.LocalDateTime;

import dev.morphia.annotations.Entity;

@Entity
public class OfferDocument {
  public String id;
  public String productId;
  public String buyerUsername;
  public double amount;
  public String message;
  public LocalDateTime createdAt;

  public OfferDocument() {}
}

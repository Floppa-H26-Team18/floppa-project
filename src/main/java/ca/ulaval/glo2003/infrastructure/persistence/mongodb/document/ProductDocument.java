package ca.ulaval.glo2003.infrastructure.persistence.mongodb.document;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import dev.morphia.annotations.Entity;
import dev.morphia.annotations.Id;

@Entity("products")
public class ProductDocument {
  @Id public String id;
  public String title;
  public String description;
  public double suggestedPrice;
  public String category;
  public LocalDateTime createdAt;
  public String sellerId;
  public String saleStatus;
  public List<OfferDocument> offers = new ArrayList<>();
  public List<ReviewerProductDocument> reviewers = new ArrayList<>();
  public OfferDocument selectedOffer;

  public ProductDocument() {}
}

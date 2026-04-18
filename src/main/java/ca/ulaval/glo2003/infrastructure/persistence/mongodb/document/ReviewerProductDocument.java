package ca.ulaval.glo2003.infrastructure.persistence.mongodb.document;

import dev.morphia.annotations.Entity;
import dev.morphia.annotations.Id;

@Entity("Reviewer")
public class ReviewerProductDocument {
  @Id
  public String id;
  public int rating;
  public String comment;
  public String reviewer;
  public String productId;


  public ReviewerProductDocument(
          String id, int rating, String comment, String reviewer, String productid) {
    this.id = id;
    this.productId = productid;
    this.rating = rating;
    this.comment = comment;
    this.reviewer = reviewer;
  }

  public ReviewerProductDocument(){}

}

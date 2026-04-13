package ca.ulaval.glo2003.infrastructure.persistence.mongodb.document;

import dev.morphia.annotations.Entity;
import dev.morphia.annotations.Id;

@Entity("sellerReviews")
public class ReviewerSellerDocument {

    @Id
    private String id;

    private String sellerId;
    private int rating;
    private String comment;
    private String reviewer;

    public ReviewerSellerDocument() {}

    public ReviewerSellerDocument(String id, String sellerId, int rating, String comment, String reviewer) {
        this.id = id;
        this.sellerId = sellerId;
        this.rating = rating;
        this.comment = comment;
        this.reviewer = reviewer;
    }

    public String getId() { return id; }
    public String getSellerId() { return sellerId; }
    public int getRating() { return rating; }
    public String getComment() { return comment; }
    public String getReviewer() { return reviewer; }
}
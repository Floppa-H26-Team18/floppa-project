package ca.ulaval.glo2003.domain.model;

import java.util.UUID;

public class ReviewerSeller {
    private String id;
    private int rating;
    private String comment;
    private String reviewer;
    private String sellerId;

    public ReviewerSeller(int rating, String comment, String reviewer, String sellerId) {
        if (rating < 1 || rating > 5)
            throw new IllegalArgumentException("la note doit être compris entre 1 et 5");

        this.rating = rating;
        this.comment = comment;
        this.reviewer = reviewer;
        this.sellerId = sellerId;
        this.id = UUID.randomUUID().toString();
    }

    public String getReviewer() { return reviewer; }
    public String getId() { return id; }
    public int getRating() { return rating; }
    public String getComment() { return comment; }
    public String getSellerId() { return sellerId; }
    private final java.util.List<ReviewerSeller> sellerReviews = new java.util.ArrayList<>();
}

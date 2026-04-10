package ca.ulaval.glo2003.domain.model;

import java.util.UUID;

public class ReviewerProduct {
    private String id;
    private int rating;
    private String comment;
    private String reviewer;
    private String productid;

    public ReviewerProduct(int rating, String comment, String reviewer, String productId) {
        if (rating < 1 || rating > 5)
            throw new IllegalArgumentException("la note doit être compris entre 1 et 5");

        this.rating = rating;
        this.comment = comment;
        this.reviewer = reviewer;
        this.productid = productId;
        this.id = UUID.randomUUID().toString();
    }

    public String getReviewer() {
        return this.reviewer;
    }
    public String getId() {return this.id;}
    public int getRating(){return this.rating;}
    public String getComment(){return this.comment;}
    public String getProductid(){return this.productid;}

    public void setRating(int rating){this.rating = rating;}
    public void setComment(String comment){this.comment = comment;}
}

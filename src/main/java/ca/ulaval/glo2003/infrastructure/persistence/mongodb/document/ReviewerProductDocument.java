package ca.ulaval.glo2003.infrastructure.persistence.mongodb.document;

import dev.morphia.annotations.Entity;

import java.time.LocalDateTime;

@Entity("Reviewer")
public class ReviewerProductDocument {
    public String id;
    public int rating;
    public String comment;
    public String reviewer;
    public String productid;

}

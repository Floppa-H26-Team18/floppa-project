package ca.ulaval.glo2003.infrastructure.persistence.mongodb.mapper;

import ca.ulaval.glo2003.domain.model.ReviewerSeller;
import ca.ulaval.glo2003.infrastructure.persistence.mongodb.document.ReviewerSellerDocument;

public class ReviewerSellerDocumentMapper {

    public static ReviewerSellerDocument toDocument(ReviewerSeller reviewer) {
        return new ReviewerSellerDocument(
                reviewer.getId(),
                reviewer.getSellerId(),
                reviewer.getRating(),
                reviewer.getComment(),
                reviewer.getReviewer()
        );
    }

    public static ReviewerSeller toDomain(ReviewerSellerDocument doc) {
        return new ReviewerSeller(
                doc.getRating(),
                doc.getComment(),
                doc.getReviewer(),
                doc.getSellerId()
        );
    }
}
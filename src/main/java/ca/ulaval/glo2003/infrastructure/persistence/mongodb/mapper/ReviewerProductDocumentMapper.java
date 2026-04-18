package ca.ulaval.glo2003.infrastructure.persistence.mongodb.mapper;

import ca.ulaval.glo2003.domain.model.ReviewerProduct;
import ca.ulaval.glo2003.domain.model.ReviewerSeller;
import ca.ulaval.glo2003.infrastructure.persistence.mongodb.document.ReviewerProductDocument;
import ca.ulaval.glo2003.infrastructure.persistence.mongodb.document.ReviewerSellerDocument;

public class ReviewerProductDocumentMapper {

    public static ReviewerProductDocument toDocument(ReviewerProduct reviewer) {
        return new ReviewerProductDocument(
                reviewer.getId(),
                reviewer.getRating(),
                reviewer.getComment(),
                reviewer.getReviewer(),
                reviewer.getProductid()
                );
    }

    public static ReviewerProduct toDomain(ReviewerProductDocument document) {
        return new ReviewerProduct(
                document.rating, document.comment, document.reviewer, document.productId);
    }
}

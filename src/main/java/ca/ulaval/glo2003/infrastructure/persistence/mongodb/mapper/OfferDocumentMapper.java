package ca.ulaval.glo2003.infrastructure.persistence.mongodb.mapper;

import ca.ulaval.glo2003.domain.model.Offer;
import ca.ulaval.glo2003.infrastructure.persistence.mongodb.document.OfferDocument;

public class OfferDocumentMapper {

    public static OfferDocument toDocument(Offer offer) {
        OfferDocument doc = new OfferDocument();
        doc.id = offer.getId();
        doc.productId = offer.getProductId();
        doc.buyerUsername = offer.getBuyerUsername();
        doc.amount = offer.getAmount();
        doc.message = offer.getMessage();
        doc.createdAt = offer.getCreatedAt();
        return doc;
    }

    public static Offer toDomain(OfferDocument doc) {
        return new Offer(doc.id, doc.productId, doc.buyerUsername, doc.amount, doc.message, doc.createdAt);
    }
}
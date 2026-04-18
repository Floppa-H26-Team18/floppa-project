package ca.ulaval.glo2003.infrastructure.persistence.mongodb.mapper;

import java.util.ArrayList;

import ca.ulaval.glo2003.domain.model.*;
import ca.ulaval.glo2003.infrastructure.persistence.mongodb.document.OfferDocument;
import ca.ulaval.glo2003.infrastructure.persistence.mongodb.document.ProductDocument;
import ca.ulaval.glo2003.infrastructure.persistence.mongodb.document.ReviewerProductDocument;

public class ProductDocumentMapper {

  public static ProductDocument toDocument(Product product) {
    ProductDocument doc = new ProductDocument();
    doc.id = product.getId();
    doc.title = product.getTitle();
    doc.description = product.getDescription();
    doc.suggestedPrice = product.getSuggestedPrice();
    doc.category = product.getCategory().name();
    doc.createdAt = product.getCreatedAt();
    doc.sellerId = product.getSellerId();
    doc.saleStatus = product.getSaleStatus().name();
    doc.offers = new ArrayList<>();
    for (Offer offer : product.getOffers()) {
      doc.offers.add(OfferDocumentMapper.toDocument(offer));
    }
    for (ReviewerProduct ReviewerProduct : product.getReviewers()) {
      doc.reviewers.add(ReviewerProductDocumentMapper.toDocument(ReviewerProduct));
    }

    if (product.getSelectedOffer() != null) {
      doc.selectedOffer = OfferDocumentMapper.toDocument(product.getSelectedOffer());
    }
    return doc;
  }

  public static Product toDomain(ProductDocument doc) {
    Product product =
        new Product(
            doc.id,
            doc.title,
            doc.description,
            doc.suggestedPrice,
            ProductCategory.valueOf(doc.category),
            doc.sellerId,
            doc.createdAt,
            SaleStatus.valueOf(doc.saleStatus));
    for (OfferDocument offerDoc : doc.offers) {
      product.addOffer(OfferDocumentMapper.toDomain(offerDoc));
    }

    for (ReviewerProductDocument reviewerProductDocument : doc.reviewers) {
      product.addReviewer(ReviewerProductDocumentMapper.toDomain(reviewerProductDocument));
    }

    if (doc.selectedOffer != null) {
      product.setSelectedOffer(OfferDocumentMapper.toDomain(doc.selectedOffer));
    }
    return product;
  }
}

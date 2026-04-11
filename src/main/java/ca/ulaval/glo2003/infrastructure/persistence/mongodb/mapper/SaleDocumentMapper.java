package ca.ulaval.glo2003.infrastructure.persistence.mongodb.mapper;

import ca.ulaval.glo2003.domain.model.Sale;
import ca.ulaval.glo2003.infrastructure.persistence.mongodb.document.SaleDocument;

public final class SaleDocumentMapper {

    private SaleDocumentMapper() {}

    public static SaleDocument toDocument(Sale sale) {
        SaleDocument doc = new SaleDocument();
        doc.id = sale.getId();
        doc.productId = sale.getProductId();
        doc.price = sale.getPrice();
        doc.date = sale.getDate();
        doc.sellerId = sale.getSellerId();
        return doc;
    }

    public static Sale toDomain(SaleDocument doc) {
        Sale sale = new Sale(doc.productId, doc.price, doc.date, doc.sellerId);
        sale.setId(doc.id);
        return sale;
    }
}
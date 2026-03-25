package ca.ulaval.glo2003.infrastructure.persistence.mongodb.mapper;

import ca.ulaval.glo2003.domain.model.Product;
import ca.ulaval.glo2003.domain.model.Seller;
import ca.ulaval.glo2003.infrastructure.persistence.mongodb.document.ProductDocument;
import ca.ulaval.glo2003.infrastructure.persistence.mongodb.document.SellerDocument;
import java.util.ArrayList;
import java.util.List;

public class SellerDocumentMapper {

    public static SellerDocument toDocument(Seller seller) {
        SellerDocument doc = new SellerDocument();
        doc.id = seller.getId();
        doc.name = seller.getName();
        doc.birthdate = seller.getBirthdate();
        doc.email = seller.getEmail();
        doc.phoneNumber = seller.getPhoneNumber();
        doc.bio = seller.getBio();
        doc.createdAt = seller.getCreatedAt();
        doc.products = new ArrayList<>();
        for (Product product : seller.getProducts()) {
            doc.products.add(ProductDocumentMapper.toDocument(product));
        }
        return doc;
    }

    public static Seller toDomain(SellerDocument doc) {
        Seller seller = new Seller(doc.id, doc.createdAt);
        seller.setName(doc.name);
        seller.setBirthdate(doc.birthdate);
        seller.setEmail(doc.email);
        seller.setPhoneNumber(doc.phoneNumber);
        seller.setBio(doc.bio);
        for (ProductDocument productDoc : doc.products) {
            seller.addProduct(ProductDocumentMapper.toDomain(productDoc));
        }
        return seller;
    }
}
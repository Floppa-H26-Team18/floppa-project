package ca.ulaval.glo2003.infrastructure.persistence.mongodb;

import ca.ulaval.glo2003.domain.model.Seller;
import ca.ulaval.glo2003.domain.repository.SellerRepository;
import ca.ulaval.glo2003.infrastructure.config.MongoConfig;
import ca.ulaval.glo2003.infrastructure.persistence.mongodb.document.SellerDocument;
import ca.ulaval.glo2003.infrastructure.persistence.mongodb.mapper.SellerDocumentMapper;
import dev.morphia.Datastore;
import dev.morphia.query.filters.Filters;

public class MongoSellerRepository implements SellerRepository {

    private final Datastore datastore;

    public MongoSellerRepository() {
        this.datastore = MongoConfig.getDatastore();
    }

    public MongoSellerRepository(String connectionString, String databaseName) {
        this.datastore = MongoConfig.createDatastore(connectionString, databaseName);
    }

    public MongoSellerRepository(Datastore datastore) {
        this.datastore = datastore;
    }

    @Override
    public void save(Seller seller) {
        datastore.save(SellerDocumentMapper.toDocument(seller));
    }

    @Override
    public Seller findSellerById(String id) {
        SellerDocument doc = datastore.find(SellerDocument.class)
                .filter(Filters.eq("_id", id))
                .first();
        if (doc == null) {
            throw new ca.ulaval.glo2003.domain.exception.ItemNotFoundException(
                    String.format("Le vendeur avec l'ID '%s' n'existe pas", id));
        }
        return SellerDocumentMapper.toDomain(doc);
    }

    @Override
    public boolean existSeller(String id) {
        return datastore.find(SellerDocument.class)
                .filter(Filters.eq("_id", id))
                .first() != null;
    }

    @Override
    public void clear() {
        datastore.find(SellerDocument.class).delete();
    }
}
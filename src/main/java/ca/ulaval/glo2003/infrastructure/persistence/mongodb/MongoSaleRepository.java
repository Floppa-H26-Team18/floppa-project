package ca.ulaval.glo2003.infrastructure.persistence.mongodb;

import java.util.List;
import java.util.stream.Collectors;

import ca.ulaval.glo2003.domain.model.Sale;
import ca.ulaval.glo2003.domain.repository.SaleRepository;
import ca.ulaval.glo2003.infrastructure.config.MongoConfig;
import ca.ulaval.glo2003.infrastructure.persistence.mongodb.document.SaleDocument;
import ca.ulaval.glo2003.infrastructure.persistence.mongodb.mapper.SaleDocumentMapper;

import dev.morphia.Datastore;
import dev.morphia.query.filters.Filters;

public class MongoSaleRepository implements SaleRepository {

    private final Datastore datastore;

    public MongoSaleRepository() {
        this.datastore = MongoConfig.getDatastore();
    }

    public MongoSaleRepository(String connectionString, String databaseName) {
        this.datastore = MongoConfig.createDatastore(connectionString, databaseName);
    }

    public MongoSaleRepository(Datastore datastore) {
        this.datastore = datastore;
    }

    @Override
    public void save(Sale sale) {
        datastore.save(SaleDocumentMapper.toDocument(sale));
    }

    @Override
    public List<Sale> findBySellerId(String sellerId) {
        return datastore.find(SaleDocument.class)
                .filter(Filters.eq("sellerId", sellerId))
                .stream()
                .map(SaleDocumentMapper::toDomain)
                .collect(Collectors.toList());
    }

    @Override
    public void clear() {
        datastore.find(SaleDocument.class).delete(new dev.morphia.DeleteOptions().multi(true));
    }
}
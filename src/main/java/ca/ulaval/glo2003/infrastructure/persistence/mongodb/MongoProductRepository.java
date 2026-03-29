package ca.ulaval.glo2003.infrastructure.persistence.mongodb;

import ca.ulaval.glo2003.domain.model.Product;
import ca.ulaval.glo2003.domain.model.ProductFilters;
import ca.ulaval.glo2003.domain.repository.ProductRepository;
import ca.ulaval.glo2003.infrastructure.config.MongoConfig;
import ca.ulaval.glo2003.infrastructure.persistence.mongodb.document.ProductDocument;
import ca.ulaval.glo2003.infrastructure.persistence.mongodb.mapper.ProductDocumentMapper;
import dev.morphia.Datastore;
import dev.morphia.query.Query;
import dev.morphia.query.filters.Filters;
import java.util.List;
import java.util.stream.Collectors;

public class MongoProductRepository implements ProductRepository {

    private final Datastore datastore;

    public MongoProductRepository() {
        this.datastore = MongoConfig.getDatastore();
    }

    public MongoProductRepository(String connectionString, String databaseName) {
        this.datastore = MongoConfig.createDatastore(connectionString, databaseName);
    }

    public MongoProductRepository(Datastore datastore) {
        this.datastore = datastore;
    }

    @Override
    public void save(Product product) {
        datastore.save(ProductDocumentMapper.toDocument(product));
    }

    @Override
    public Product findById(String id) {
        ProductDocument doc = datastore.find(ProductDocument.class)
                .filter(Filters.eq("_id", id))
                .first();
        if (doc == null) {
            throw new ca.ulaval.glo2003.domain.exception.ItemNotFoundException(
                    String.format("Le produit avec l'ID '%s' n'existe pas", id));
        }
        return ProductDocumentMapper.toDomain(doc);
    }

    @Override
    public List<Product> findAll(ProductFilters filters) {
        Query<ProductDocument> query = datastore.find(ProductDocument.class);

        if (filters.getSellerId() != null) {
            query = query.filter(Filters.eq("sellerId", filters.getSellerId()));
        }
        if (filters.getTitle() != null) {
            query = query.filter(Filters.regex("title").pattern(filters.getTitle()).caseInsensitive());
        }
        if (filters.getCategory() != null) {
            query = query.filter(Filters.eq("category", filters.getCategory().name()));
        }
        if (filters.getMinPrice() != null) {
            query = query.filter(Filters.gte("suggestedPrice", filters.getMinPrice()));
        }
        if (filters.getMaxPrice() != null) {
            query = query.filter(Filters.lte("suggestedPrice", filters.getMaxPrice()));
        }

        return query.stream()
                .map(ProductDocumentMapper::toDomain)
                .collect(Collectors.toList());
    }

    @Override
    public void clear() {
        datastore.find(ProductDocument.class).delete();
    }
}
package ca.ulaval.glo2003.infrastructure.config;

import com.mongodb.client.MongoClients;
import dev.morphia.Datastore;
import dev.morphia.Morphia;
import ca.ulaval.glo2003.infrastructure.persistence.mongodb.document.ProductDocument;
import ca.ulaval.glo2003.infrastructure.persistence.mongodb.document.SellerDocument;

public class MongoConfig {

    private static Datastore datastore;

    public static Datastore getDatastore() {
        if (datastore == null) {
            String clusterUrl = System.getenv("MONGO_CLUSTER_URL");
            String databaseName = System.getenv("MONGO_DATABASE");

            if (clusterUrl == null || clusterUrl.isBlank()) {
                throw new IllegalStateException(
                        "La variable d'environnement MONGO_CLUSTER_URL est requise en mode mongo");
            }
            if (databaseName == null || databaseName.isBlank()) {
                throw new IllegalStateException(
                        "La variable d'environnement MONGO_DATABASE est requise en mode mongo");
            }

            datastore = Morphia.createDatastore(MongoClients.create(clusterUrl), databaseName);
            datastore.getMapper().mapPackage(
                    "ca.ulaval.glo2003.infrastructure.persistence.mongodb.document");
            datastore.ensureIndexes();
        }
        return datastore;
    }
}
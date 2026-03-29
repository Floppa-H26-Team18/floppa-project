package ca.ulaval.glo2003.infrastructure.config;

import com.mongodb.client.MongoClient;
import com.mongodb.client.MongoClients;
import dev.morphia.Datastore;
import dev.morphia.Morphia;

public class MongoConfig {

    private static MongoClient mongoClient;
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

            datastore = createDatastore(clusterUrl, databaseName);
        }
        return datastore;
    }

    public static Datastore createDatastore(String connectionString, String databaseName) {
        mongoClient = MongoClients.create(connectionString);
        datastore = Morphia.createDatastore(mongoClient, databaseName);
        datastore.getMapper().mapPackage(
                "ca.ulaval.glo2003.infrastructure.persistence.mongodb.document");
        datastore.ensureIndexes();
        return datastore;
    }

    public static void reset() {
        if (mongoClient != null) {
            mongoClient.close();
        }
        mongoClient = null;
        datastore = null;
    }

    public static void close() {
        if (mongoClient != null) {
            mongoClient.close();
        }
    }
}
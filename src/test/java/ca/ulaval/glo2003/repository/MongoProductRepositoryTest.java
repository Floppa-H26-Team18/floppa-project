package ca.ulaval.glo2003.repository;

import org.testcontainers.containers.MongoDBContainer;
import org.testcontainers.junit.jupiter.Container;
import org.testcontainers.junit.jupiter.Testcontainers;

import com.mongodb.client.MongoClients;

import ca.ulaval.glo2003.domain.repository.ProductRepository;
import ca.ulaval.glo2003.infrastructure.persistence.mongodb.MongoProductRepository;

import dev.morphia.Datastore;
import dev.morphia.Morphia;

@Testcontainers
public class MongoProductRepositoryTest extends AbstractProductRepositoryTest {

  @Container
  private static final MongoDBContainer mongoDBContainer = new MongoDBContainer("mongo:8");

  @Override
  protected ProductRepository createRepository() {
    System.out.println(mongoDBContainer.getConnectionString());
    Datastore datastore =
        Morphia.createDatastore(
            MongoClients.create(mongoDBContainer.getConnectionString()), "floppa-test");
    datastore
        .getMapper()
        .mapPackage("ca.ulaval.glo2003.infrastructure.persistence.mongodb.document");
    datastore.ensureIndexes();
    return new MongoProductRepository(datastore);
  }
}

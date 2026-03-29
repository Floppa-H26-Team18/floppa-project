package ca.ulaval.glo2003.repository;

import ca.ulaval.glo2003.domain.repository.ProductRepository;
import ca.ulaval.glo2003.infrastructure.persistence.memory.InMemoryProductRepository;

public class InMemoryProductRepositoryTest extends AbstractProductRepositoryTest {

    @Override
    protected ProductRepository createRepository() {
        return new InMemoryProductRepository();
    }
}
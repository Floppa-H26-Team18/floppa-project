package ca.ulaval.glo2003.repository;

import ca.ulaval.glo2003.domain.repository.SellerRepository;
import ca.ulaval.glo2003.infrastructure.persistence.memory.InMemorySellerRepository;

public class InMemorySellerRepositoryTest extends AbstractSellerRepositoryTest {

    @Override
    protected SellerRepository createRepository() {
        return new InMemorySellerRepository();
    }
}
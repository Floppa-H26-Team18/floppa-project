package ca.ulaval.glo2003.repository;

import static org.junit.jupiter.api.Assertions.*;

import java.util.List;
import java.util.Optional;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import ca.ulaval.glo2003.domain.Offer;

class OfferRepositoryTest {

    private OfferRepository repository;
    private Offer offer1;
    private Offer offer2;

    @BeforeEach
    void setUp() {
        repository = OfferRepository.getInstance();
        repository.clear();

        offer1 = new Offer("product1", "buyer1", 50.0, "Great product! ".repeat(10));
        offer2 = new Offer("product1", "buyer2", 60.0, "Interested! ".repeat(10));
    }

    @Test
    void whenSaveOffer_thenOfferIsSaved() {
        Offer saved = repository.save(offer1);

        assertNotNull(saved);
        assertEquals(offer1.getId(), saved.getId());
    }

    @Test
    void whenFindById_thenReturnsOffer() {
        repository.save(offer1);

        Optional<Offer> found = repository.findById(offer1.getId());

        assertTrue(found.isPresent());
        assertEquals(offer1.getId(), found.get().getId());
        assertEquals("buyer1", found.get().getBuyerUsername());
    }

    @Test
    void whenFindByIdNotExists_thenReturnsEmpty() {
        Optional<Offer> found = repository.findById("nonexistent");

        assertFalse(found.isPresent());
    }

    @Test
    void whenExistsByProductIdAndBuyerUsername_thenReturnsTrue() {
        repository.save(offer1);

        boolean exists = repository.existsByProductIdAndBuyerUsername("product1", "buyer1");

        assertTrue(exists);
    }

    @Test
    void whenNotExistsByProductIdAndBuyerUsername_thenReturnsFalse() {
        repository.save(offer1);

        boolean exists = repository.existsByProductIdAndBuyerUsername("product1", "buyer999");

        assertFalse(exists);
    }

    @Test
    void whenFindByProductIdAndBuyerUsername_thenReturnsOffer() {
        repository.save(offer1);
        repository.save(offer2);

        Optional<Offer> found = repository.findByProductIdAndBuyerUsername("product1", "buyer1");

        assertTrue(found.isPresent());
        assertEquals("buyer1", found.get().getBuyerUsername());
        assertEquals(50.0, found.get().getAmount());
    }

    @Test
    void whenFindByProductId_thenReturnsAllOffersForProduct() {
        repository.save(offer1);
        repository.save(offer2);

        Offer offer3 = new Offer("product2", "buyer3", 70.0, "Another offer! ".repeat(10));
        repository.save(offer3);

        List<Offer> offers = repository.findByProductId("product1");

        assertEquals(2, offers.size());
        assertTrue(offers.stream().anyMatch(o -> o.getBuyerUsername().equals("buyer1")));
        assertTrue(offers.stream().anyMatch(o -> o.getBuyerUsername().equals("buyer2")));
    }

    @Test
    void whenFindByProductIdNoOffers_thenReturnsEmptyList() {
        List<Offer> offers = repository.findByProductId("product999");

        assertTrue(offers.isEmpty());
    }

    @Test
    void whenClear_thenAllOffersRemoved() {
        repository.save(offer1);
        repository.save(offer2);

        repository.clear();

        assertTrue(repository.findByProductId("product1").isEmpty());
        assertFalse(repository.findById(offer1.getId()).isPresent());
    }
}
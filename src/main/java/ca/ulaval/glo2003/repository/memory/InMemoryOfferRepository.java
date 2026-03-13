package ca.ulaval.glo2003.repository.memory;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;

import ca.ulaval.glo2003.domain.Offer;
import ca.ulaval.glo2003.repository.OfferRepository;

public class InMemoryOfferRepository implements OfferRepository {
  private static final InMemoryOfferRepository INSTANCE = new InMemoryOfferRepository();

  private final Map<String, Offer> offers = new HashMap<>();

  public InMemoryOfferRepository() {}

  public static InMemoryOfferRepository getInstance() {
    return INSTANCE;
  }

  public void clear() {
    offers.clear();
  }

  public Offer save(Offer offer) {
    offers.put(offer.getId(), offer);
    return offer;
  }

  public Optional<Offer> findById(String id) {
    return Optional.ofNullable(offers.get(id));
  }

  public boolean existsByProductIdAndBuyerUsername(String productId, String buyerUsername) {
    return offers.values().stream()
        .anyMatch(
            offer ->
                offer.getProductId().equals(productId)
                    && offer.getBuyerUsername().equals(buyerUsername));
  }

  public Optional<Offer> findByProductIdAndBuyerUsername(String productId, String buyerUsername) {
    return offers.values().stream()
        .filter(
            offer ->
                offer.getProductId().equals(productId)
                    && offer.getBuyerUsername().equals(buyerUsername))
        .findFirst();
  }

  public List<Offer> findByProductId(String productId) {
    return offers.values().stream()
        .filter(offer -> offer.getProductId().equals(productId))
        .collect(Collectors.toList());
  }
}

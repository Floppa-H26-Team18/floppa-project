package ca.ulaval.glo2003.repository;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;

import ca.ulaval.glo2003.domain.Offer;

public class OfferRepository {
  private static final OfferRepository INSTANCE = new OfferRepository();

  private final Map<String, Offer> offers = new HashMap<>();

  private OfferRepository() {}

  public static OfferRepository getInstance() {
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

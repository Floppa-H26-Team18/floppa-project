package ca.ulaval.glo2003.repository;
import ca.ulaval.glo2003.domain.Offer;

import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

public class OfferRepository {
    private final Map<String, Offer> offers;

    public OfferRepository() {
        this.offers = new HashMap<>();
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
                .anyMatch(offer -> offer.getProductId().equals(productId)
                        && offer.getBuyerUsername().equals(buyerUsername));
    }
    public Optional<Offer> findByProductIdAndBuyerUsername(String productId, String buyerUsername) {
        return offers.values().stream()
                .filter(offer -> offer.getProductId().equals(productId)
                        && offer.getBuyerUsername().equals(buyerUsername))
                .findFirst();
    }
    public void clear() {
        offers.clear();
    }
}
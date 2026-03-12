package ca.ulaval.glo2003.repository;

import ca.ulaval.glo2003.domain.Offer;

import java.util.List;
import java.util.Optional;

public interface OfferRepository {

    Offer save(Offer offer);

    void clear();

    Optional<Offer> findById(String id);

    boolean existsByProductIdAndBuyerUsername(String productId, String buyerUsername);

    Optional<Offer> findByProductIdAndBuyerUsername(String productId, String buyerUsername);

    List<Offer> findByProductId(String productId);
}

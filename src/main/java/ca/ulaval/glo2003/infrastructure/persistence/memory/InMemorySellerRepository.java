package ca.ulaval.glo2003.infrastructure.persistence.memory;

import java.util.HashMap;
import java.util.Map;
import java.util.List;
import java.util.ArrayList;
import java.util.stream.Collectors;

import ca.ulaval.glo2003.domain.model.ReviewerSeller;
import ca.ulaval.glo2003.domain.exception.ItemNotFoundException;
import ca.ulaval.glo2003.domain.model.Seller;
import ca.ulaval.glo2003.domain.repository.SellerRepository;

public class InMemorySellerRepository implements SellerRepository {

  private final Map<String, Seller> sellers = new HashMap<>();

  // 🔥 stockage des avis vendeur
  private final List<ReviewerSeller> reviews = new ArrayList<>();

  public InMemorySellerRepository() {}

  @Override
  public void clear() {
    sellers.clear();
    reviews.clear(); // bonus propre
  }

  @Override
  public void save(Seller seller) {
    sellers.put(seller.getId(), seller);
  }

  @Override
  public boolean existSeller(String idSeller) {
    return sellers.containsKey(idSeller);
  }

  @Override
  public Seller findSellerById(String idSeller) {
    Seller seller = sellers.get(idSeller);
    if (seller == null) {
      throw new ItemNotFoundException(
              String.format("Le vendeur avec l'ID '%s' n'existe pas", idSeller));
    }
    return seller;
  }

  @Override
  public void saveReviewerSeller(ReviewerSeller reviewer) {
    reviews.add(reviewer);
  }

  @Override
  public List<ReviewerSeller> findReviewsBySellerId(String sellerId) {
    return reviews.stream()
            .filter(r -> r.getSellerId().equals(sellerId))
            .collect(Collectors.toList());
  }
}
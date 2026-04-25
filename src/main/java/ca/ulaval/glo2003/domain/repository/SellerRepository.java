package ca.ulaval.glo2003.domain.repository;

import java.util.List;

import ca.ulaval.glo2003.domain.model.ReviewerSeller;
import ca.ulaval.glo2003.domain.model.Seller;

public interface SellerRepository {

  void clear();

  void save(Seller seller);

  boolean existSeller(String idSeller);

  Seller findSellerById(String idSeller);

  void saveReviewerSeller(ReviewerSeller reviewer);

  List<ReviewerSeller> findReviewsBySellerId(String sellerId);
}

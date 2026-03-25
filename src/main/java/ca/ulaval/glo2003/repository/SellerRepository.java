package ca.ulaval.glo2003.repository;

import ca.ulaval.glo2003.domain.Seller;

public interface SellerRepository {
  void clear();

  void save(Seller seller);

  boolean existSeller(String idSeller);

  Seller findSellerById(String idSeller);
}

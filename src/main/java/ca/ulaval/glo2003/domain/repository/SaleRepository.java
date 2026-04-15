package ca.ulaval.glo2003.domain.repository;

import java.util.List;

import ca.ulaval.glo2003.domain.model.Sale;

public interface SaleRepository {
  void save(Sale sale);

  List<Sale> findBySellerId(String sellerId);

  void clear();
}

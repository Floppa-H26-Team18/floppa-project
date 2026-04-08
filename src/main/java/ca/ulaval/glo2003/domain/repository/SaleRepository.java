package ca.ulaval.glo2003.domain.repository;

import ca.ulaval.glo2003.domain.model.Sale;
import java.util.List;

public interface SaleRepository {
    void save(Sale sale);
    List<Sale> findBySellerId(String sellerId);
    void clear();
}

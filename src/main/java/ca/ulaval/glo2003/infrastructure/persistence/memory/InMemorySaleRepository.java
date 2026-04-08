package ca.ulaval.glo2003.infrastructure.persistence.memory;

import ca.ulaval.glo2003.domain.model.Sale;
import ca.ulaval.glo2003.domain.repository.SaleRepository;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class InMemorySaleRepository implements SaleRepository {

    private final Map<String, Sale> sales = new HashMap<>();

    @Override
    public void save(Sale sale) {
        sales.put(sale.getId(), sale);
    }

    @Override
    public List<Sale> findBySellerId(String sellerId) {
        return sales.values().stream()
                .filter(sale -> sale.getSellerId().equals(sellerId))
                .collect(Collectors.toList());
    }

    @Override
    public void clear() {
        sales.clear();
    }
}
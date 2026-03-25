package ca.ulaval.glo2003.infrastructure.persistence.memory;

import java.util.HashMap;
import java.util.Map;

import ca.ulaval.glo2003.domain.model.Seller;
import ca.ulaval.glo2003.domain.exception.ItemNotFoundException;
import ca.ulaval.glo2003.domain.repository.SellerRepository;

public class InMemorySellerRepository implements SellerRepository {

    private final Map<String, Seller> sellers = new HashMap<>();

    public InMemorySellerRepository() {}

    @Override
    public void clear() {
        sellers.clear();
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
}
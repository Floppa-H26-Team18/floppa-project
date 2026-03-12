package ca.ulaval.glo2003.repository.memory;

import java.util.HashMap;
import java.util.Map;

import ca.ulaval.glo2003.domain.Product;
import ca.ulaval.glo2003.domain.Seller;
import ca.ulaval.glo2003.exceptions.ItemNotFoundException;
import ca.ulaval.glo2003.repository.SellerRepository;

public class InMemorySellerRepository implements SellerRepository {

    private static final InMemorySellerRepository INSTANCE = new InMemorySellerRepository();
    private final Map<String, Seller> sellers = new HashMap<>();

    public InMemorySellerRepository() {
    }

    @Override
    public void clear() {
        sellers.clear();
    }

    public void save(Seller seller) {
        sellers.put(seller.getId(), seller);
    }

    public boolean existSeller(String idSeller) {
        return sellers.containsKey(idSeller);
    }

    public void addProductSeller(Product newProduct, String idSeller) {
        Seller seller = findSellerById(idSeller);
        seller.addProduct(newProduct);
    }

    public Seller findSellerById(String idSeller) {
        Seller seller = sellers.get(idSeller);
        if (seller == null) {
            throw new ItemNotFoundException(
                    String.format("Le vendeur avec l'ID '%s' n'existe pas", idSeller));
        }
        return seller;
    }
}

package ca.ulaval.glo2003.repository;

import java.util.ArrayList;
import java.util.List;

import ca.ulaval.glo2003.domain.Product;
import ca.ulaval.glo2003.domain.Seller;

public class SellerRepository {

  private static final List<Seller> sellers = new ArrayList<>();

  public void save(Seller seller) {
    sellers.add(seller);
  }

  public boolean existSeller(String idSeller) {
    return sellers.stream().anyMatch(seller -> seller.getId().equals(idSeller));
  }

  public void addProductSeller(Product newProduct, String idSeller) {
    Seller seller = findSellerById(idSeller);

    seller.addProduct(newProduct);
  }

  public Seller findSellerById(String idSeller) {
    if (!existSeller(idSeller)) return null;

    return sellers.stream()
        .filter(seller -> seller.getId().equals(idSeller))
        .findFirst()
        .orElseThrow(() -> new IllegalStateException("Vendeur introuvable"));
  }
}

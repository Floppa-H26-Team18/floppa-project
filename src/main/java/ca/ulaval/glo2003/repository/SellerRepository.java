package ca.ulaval.glo2003.repository;

import ca.ulaval.glo2003.domain.Seller;

import java.util.ArrayList;
import java.util.List;

public class SellerRepository {

    private final List<Seller> sellers = new ArrayList<>();

    public void save(Seller seller) {
        sellers.add(seller);
    }
}
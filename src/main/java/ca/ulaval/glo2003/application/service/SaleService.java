package ca.ulaval.glo2003.application.service;

import ca.ulaval.glo2003.domain.exception.ItemNotFoundException;
import ca.ulaval.glo2003.domain.model.Sale;
import ca.ulaval.glo2003.domain.repository.SaleRepository;
import ca.ulaval.glo2003.domain.repository.SellerRepository;
import java.time.LocalDate;
import java.util.List;

public class SaleService {

    private final SaleRepository saleRepository;
    private final SellerRepository sellerRepository;

    public SaleService(SaleRepository saleRepository, SellerRepository sellerRepository) {
        this.saleRepository = saleRepository;
        this.sellerRepository = sellerRepository;
    }

    public List<Sale> getSalesBySellerId(String sellerId) {
        if (!sellerRepository.existSeller(sellerId)) {
            throw new ItemNotFoundException("Vendeur non trouvé: " + sellerId);
        }
        return saleRepository.findBySellerId(sellerId);
    }

    public void addSale(String sellerId, String productId, Double price) {
        if (!sellerRepository.existSeller(sellerId)) {
            throw new ItemNotFoundException("Vendeur non trouvé: " + sellerId);
        }

        Sale sale = new Sale(productId, price, LocalDate.now(), sellerId);
        saleRepository.save(sale);
    }
}
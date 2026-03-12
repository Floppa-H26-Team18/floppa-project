package ca.ulaval.glo2003;

import ca.ulaval.glo2003.repository.memory.InMemoryOfferRepository;
import ca.ulaval.glo2003.repository.memory.InMemoryProductRepository;
import ca.ulaval.glo2003.repository.memory.InMemorySellerRepository;
import ca.ulaval.glo2003.service.OfferService;
import ca.ulaval.glo2003.service.ProductService;
import ca.ulaval.glo2003.service.SellerService;

public class AppContext {
    public static final InMemorySellerRepository SELLER_REPOSITORY = new InMemorySellerRepository();
    public static final InMemoryProductRepository PRODUCT_REPOSITORY = new InMemoryProductRepository();
    public static final InMemoryOfferRepository OFFER_REPOSITORY = new InMemoryOfferRepository();

    public static final SellerService SELLER_SERVICE = new SellerService(SELLER_REPOSITORY);
    public static final ProductService PRODUCT_SERVICE = new ProductService(
            PRODUCT_REPOSITORY, SELLER_REPOSITORY, OFFER_REPOSITORY);
    public static final OfferService OFFER_SERVICE = new OfferService(PRODUCT_REPOSITORY);
}

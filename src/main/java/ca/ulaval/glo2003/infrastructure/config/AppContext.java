package ca.ulaval.glo2003.infrastructure.config;

import ca.ulaval.glo2003.infrastructure.persistence.memory.InMemoryProductRepository;
import ca.ulaval.glo2003.infrastructure.persistence.memory.InMemorySellerRepository;
import ca.ulaval.glo2003.application.service.OfferService;
import ca.ulaval.glo2003.application.service.ProductService;
import ca.ulaval.glo2003.application.service.SellerService;

public class AppContext {
  public static final InMemorySellerRepository SELLER_REPOSITORY = new InMemorySellerRepository();
  public static final InMemoryProductRepository PRODUCT_REPOSITORY =
      new InMemoryProductRepository();


  public static final SellerService SELLER_SERVICE = new SellerService(SELLER_REPOSITORY);
  public static final ProductService PRODUCT_SERVICE =
      new ProductService(PRODUCT_REPOSITORY, SELLER_REPOSITORY);
  public static final OfferService OFFER_SERVICE = new OfferService(PRODUCT_REPOSITORY);
}

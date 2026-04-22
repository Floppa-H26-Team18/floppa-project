package ca.ulaval.glo2003.infrastructure.config;

import ca.ulaval.glo2003.application.service.OfferService;
import ca.ulaval.glo2003.application.service.ProductService;
import ca.ulaval.glo2003.application.service.ReviewerService;
import ca.ulaval.glo2003.application.service.SaleService;
import ca.ulaval.glo2003.application.service.SellerService;
import ca.ulaval.glo2003.domain.repository.ProductRepository;
import ca.ulaval.glo2003.domain.repository.SaleRepository;
import ca.ulaval.glo2003.domain.repository.SellerRepository;
import ca.ulaval.glo2003.infrastructure.persistence.memory.InMemoryProductRepository;
import ca.ulaval.glo2003.infrastructure.persistence.memory.InMemorySaleRepository;
import ca.ulaval.glo2003.infrastructure.persistence.memory.InMemorySellerRepository;
import ca.ulaval.glo2003.infrastructure.persistence.mongodb.MongoProductRepository;
import ca.ulaval.glo2003.infrastructure.persistence.mongodb.MongoSellerRepository;

public class AppContext {

    private static AppContext instance;

    public final SellerRepository sellerRepository;
    public final ProductRepository productRepository;
    public final SellerService sellerService;
    public final ProductService productService;
    public final OfferService offerService;
    public final ReviewerService reviewerService;
    public final SaleRepository saleRepository;
    public final SaleService saleService;

    public static void initialize() {
        instance = new AppContext();
    }

    public static AppContext getInstance() {
        return instance;
    }

    private AppContext() {
        String persistence = System.getProperty("persistence", "inmemory");
        if (persistence.equals("mongo")) {
            this.sellerRepository = new MongoSellerRepository();
            this.productRepository = new MongoProductRepository();
            this.saleRepository = new InMemorySaleRepository();
        } else {
            this.sellerRepository = new InMemorySellerRepository();
            this.productRepository = new InMemoryProductRepository();
            this.saleRepository = new InMemorySaleRepository();
        }

        this.sellerService = new SellerService(sellerRepository);
        this.productService = new ProductService(productRepository, sellerRepository);
        this.offerService = new OfferService(productRepository);
        this.reviewerService = new ReviewerService(productRepository, sellerRepository);
        this.saleService = new SaleService(saleRepository, sellerRepository);
    }
}

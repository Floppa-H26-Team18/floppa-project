package ca.ulaval.glo2003.service;

import java.util.List;
import java.util.stream.Collectors;

import ca.ulaval.glo2003.domain.Product;
import ca.ulaval.glo2003.domain.ProductCategory;
import ca.ulaval.glo2003.domain.ProductFilters;
import ca.ulaval.glo2003.dto.ProductDto;
import ca.ulaval.glo2003.dto.ProductResponsedto;
import ca.ulaval.glo2003.domain.Seller;
import ca.ulaval.glo2003.exceptions.InvalidParameterException;
import ca.ulaval.glo2003.exceptions.ItemNotFoundException;
import ca.ulaval.glo2003.exceptions.MissingParameterException;
import ca.ulaval.glo2003.mappers.ProductMapper;
import ca.ulaval.glo2003.dto.OfferStatistics;
import ca.ulaval.glo2003.dto.ProductDto;
import ca.ulaval.glo2003.mappers.ProductMapper;
import ca.ulaval.glo2003.repository.ProductRepository;
import ca.ulaval.glo2003.repository.SellerRepository;
import ca.ulaval.glo2003.repository.OfferRepository;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.List;

public class ProductService {
  private final ProductRepository productRepository;
  private final SellerRepository sellerRepository;
    private static final double PRIX_MINIMUM =1.0;

  public ProductService(ProductRepository productRepository, SellerRepository sellerRepository) {
    this.productRepository = productRepository;
    this.sellerRepository = sellerRepository;

  }

  public ProductService() {
    this(ProductRepository.getInstance(), new SellerRepository());
  }

  public String createProduct(ProductDto requete, String vendeurId) {

    if (vendeurId == null || vendeurId.trim().isEmpty()) {
      throw new MissingParameterException("L'identifiant du vendeur (X-Seller-Id) est requis");
    }

    validateSellerExists(vendeurId);

    ProductCategory categorie = requete.getCategoryEnum();
    if (categorie == null) {
      throw new InvalidParameterException(
          "La catégorie '"
              + requete.getCategory()
              + "' est invalide. "
              + "Valeurs acceptées : BEAUTY, SPORTS, ELECTRONICS, HOME, CLOTHING");
    }

    Product product =
        new Product(
            requete.getTitle(),
            requete.getDescription(),
            requete.getSuggestedPrice(),
            categorie,
            vendeurId);

    productRepository.save(product);
    sellerRepository.addProductSeller(product, vendeurId);
    return product.getId();
  }

  public List<ProductResponsedto> getFilteredProducts(ProductFilters filters) {
    List<Product> filteredProducts = productRepository.findAll(filters);

    return filteredProducts.stream().map(ProductMapper::toResponseDto).collect(Collectors.toList());
  }
    public ProductDto getProduct(String productId) {
        Product product = productRepository.findById(productId);
        Seller seller = sellerRepository.findSellerById(product.getSellerId());
        OfferStatistics offersStats = calculateOfferStatistics(productId);
        return ProductMapper.toDto(product, seller, offersStats);
    }

  private void validateSellerExists(String vendeurId) {
    if (!sellerRepository.existSeller(vendeurId)) {
      throw new ItemNotFoundException(
          String.format("Le vendeur avec l'ID '%s' n'existe pas", vendeurId));
    }
  }
    private OfferStatistics calculateOfferStatistics(String productId) {
        List<ca.ulaval.glo2003.domain.Offer> offers = offerRepository.findByProductId(productId);
        int count = offers.size();
        if (count == 0) {
            return new OfferStatistics(0, null);
        }
        BigDecimal sum = offers.stream()
                .map(ca.ulaval.glo2003.domain.Offer::getAmount)
                .reduce(BigDecimal.ZERO, BigDecimal::add);
        double avgAmount = sum.divide(
                BigDecimal.valueOf(count),
                2,
                RoundingMode.HALF_UP
        ).doubleValue();

        return new OfferStatistics(count, avgAmount);
    }

}

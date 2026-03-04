package ca.ulaval.glo2003.service;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.List;
import java.util.stream.Collectors;

import ca.ulaval.glo2003.domain.Offer;
import ca.ulaval.glo2003.domain.Product;
import ca.ulaval.glo2003.domain.ProductCategory;
import ca.ulaval.glo2003.domain.ProductFilters;
import ca.ulaval.glo2003.domain.Seller;
import ca.ulaval.glo2003.dto.OfferStatisticsDto;
import ca.ulaval.glo2003.dto.ProductDto;
import ca.ulaval.glo2003.dto.ProductResponseDto;
import ca.ulaval.glo2003.exceptions.InvalidParameterException;
import ca.ulaval.glo2003.exceptions.ItemNotFoundException;
import ca.ulaval.glo2003.exceptions.MissingParameterException;
import ca.ulaval.glo2003.mappers.ProductMapper;
import ca.ulaval.glo2003.repository.OfferRepository;
import ca.ulaval.glo2003.repository.ProductRepository;
import ca.ulaval.glo2003.repository.SellerRepository;

public class ProductService {
  private final ProductRepository productRepository;
  private final SellerRepository sellerRepository;
  private final OfferRepository offerRepository;

  public ProductService(
      ProductRepository productRepository,
      SellerRepository sellerRepository,
      OfferRepository offerRepository) {
    this.productRepository = productRepository;
    this.sellerRepository = sellerRepository;
    this.offerRepository = offerRepository;
  }

  public ProductService() {
    this(
        ProductRepository.getInstance(),
        SellerRepository.getInstance(),
        OfferRepository.getInstance());
  }

  public String createProduct(ProductDto requete, String vendeurId) {

    if (vendeurId == null || vendeurId.trim().isEmpty()) {
      throw new MissingParameterException("L'identifiant du vendeur (X-Seller-Id) est requis");
    }

    validateSellerExists(vendeurId);

    ProductCategory categorie = parseCategory(requete.getCategory());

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

  public List<ProductResponseDto> getFilteredProducts(ProductFilters filters) {
    List<Product> filteredProducts = productRepository.findAll(filters);

    return filteredProducts.stream()
        .map(
            product -> {
              Seller seller = sellerRepository.findSellerById(product.getSellerId());
              OfferStatisticsDto offerStats = calculateOfferStatistics(product);
              return ProductMapper.toResponseDto(product, seller, offerStats);
            })
        .collect(Collectors.toList());
  }

  private void validateSellerExists(String vendeurId) {
    if (!sellerRepository.existSeller(vendeurId)) {
      throw new ItemNotFoundException(
          String.format("Le vendeur avec l'ID '%s' n'existe pas", vendeurId));
    }
  }

  private ProductCategory parseCategory(String category) {
    if (category == null || category.trim().isEmpty()) {
      throw new MissingParameterException("La catégorie est requise");
    }

    try {
      return ProductCategory.valueOf(category.toUpperCase());
    } catch (IllegalArgumentException e) {
      throw new InvalidParameterException(
          "La catégorie '"
              + category
              + "' est invalide. "
              + "Valeurs acceptées : BEAUTY, SPORTS, ELECTRONICS, HOME, CLOTHING, APPAREL, HOUSING");
    }
  }

  public Product getProductById(String idProduc) {
    return productRepository.findById(idProduc);
  }

  public Seller getSeller(String isSeller) {
    return sellerRepository.findSellerById(isSeller);
  }

  private OfferStatisticsDto calculateOfferStatistics(Product product) {
    List<Offer> offers = product.getOffers();
    int count = offers.size();

    if (count == 0) {
      return new OfferStatisticsDto(0, null);
    }

    double sum = offers.stream().mapToDouble(Offer::getAmount).sum();
    double avgAmount =
        BigDecimal.valueOf(sum)
            .divide(BigDecimal.valueOf(count), 2, RoundingMode.HALF_UP)
            .doubleValue();

    return new OfferStatisticsDto(count, avgAmount);
  }
}

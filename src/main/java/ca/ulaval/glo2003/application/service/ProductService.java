package ca.ulaval.glo2003.application.service;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.List;

import ca.ulaval.glo2003.api.dto.OfferStatFullDto;
import ca.ulaval.glo2003.api.dto.OffersStatDto;
import ca.ulaval.glo2003.domain.exception.InvalidParameterException;
import ca.ulaval.glo2003.domain.exception.ItemNotFoundException;
import ca.ulaval.glo2003.domain.exception.NotPermittedException;
import ca.ulaval.glo2003.domain.model.*;
import ca.ulaval.glo2003.domain.repository.ProductRepository;
import ca.ulaval.glo2003.domain.repository.SellerRepository;

public class ProductService {
  private final ProductRepository productRepository;
  private final SellerRepository sellerRepository;

  public ProductService(ProductRepository productRepository, SellerRepository sellerRepository) {
    this.productRepository = productRepository;
    this.sellerRepository = sellerRepository;
  }

  public String createProduct(
      String title, String description, Double suggestedPrice, String category, String sellerId) {

    if (sellerId == null || sellerId.trim().isEmpty()) {
      throw new InvalidParameterException("L'identifiant du vendeur (X-Seller-Id) est requis");
    }

    validateSellerExists(sellerId);

    ProductCategory categorie = parseCategory(category);
    Product product = new Product(title, description, suggestedPrice, categorie, sellerId);

    productRepository.save(product);

    Seller seller = sellerRepository.findSellerById(sellerId);
    seller.addProduct(product);
    sellerRepository.save(seller);

    return product.getId();
  }

  public void sellProduct(String productId, String sellerId, String buyerUsername) {
    sellerRepository.findSellerById(sellerId);

    Product product = productRepository.findById(productId);

    if (product == null) {
      throw new ItemNotFoundException(
          "Le produit avec l'identifiant '" + productId + "' n'existe pas");
    }

    if (!product.getSellerId().equals(sellerId)) {
      throw new NotPermittedException("Vous n'etes pas le proprietaire de ce produit");
    }

    Offer offer =
        product.getOffers().stream()
            .filter(o -> o.getBuyerUsername().equals(buyerUsername))
            .findFirst()
            .orElseThrow(
                () ->
                    new ItemNotFoundException(
                        "Aucune offre de '" + buyerUsername + "' sur ce produit"));

    product.sell(offer);
    productRepository.save(product);
  }

  public List<Product> getFilteredProducts(ProductFilters filters) {
    return productRepository.findAll(filters);
  }

  public Product getProductById(String productId) {
    return productRepository.findById(productId);
  }

  public Seller getSellerById(String sellerId) {
    return sellerRepository.findSellerById(sellerId);
  }

  private void validateSellerExists(String sellerId) {
    if (!sellerRepository.existSeller(sellerId)) {
      throw new ItemNotFoundException(
          String.format("Le vendeur avec l'ID '%s' n'existe pas", sellerId));
    }
  }

  private ProductCategory parseCategory(String category) {
    if (category == null || category.trim().isEmpty()) {
      throw new InvalidParameterException("La catégorie est requise");
    }
    try {
      return ProductCategory.valueOf(category.toUpperCase());
    } catch (IllegalArgumentException e) {
      throw new InvalidParameterException(
          "La catégorie '"
              + category
              + "' est invalide. "
              + "Valeurs acceptées : BEAUTY, SPORTS, ELECTRONICS, HOME, APPAREL");
    }
  }

  public OffersStatDto calculateOfferStatistics(Product product) {
    List<Offer> offers = product.getOffers();
    if (offers.isEmpty()) {
      return new OffersStatDto(null, null, null, null, 0);
    }
    int count = offers.size();
    double sum = offers.stream().mapToDouble(Offer::getAmount).sum();
    double avgAmount =
            BigDecimal.valueOf(sum)
                    .divide(BigDecimal.valueOf(count), 2, RoundingMode.HALF_UP)
                    .doubleValue();
    return new OffersStatDto(avgAmount, null, null, null, count);
  }

}

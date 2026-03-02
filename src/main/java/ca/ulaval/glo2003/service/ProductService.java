package ca.ulaval.glo2003.service;

import java.util.List;
import java.util.stream.Collectors;

import ca.ulaval.glo2003.domain.Product;
import ca.ulaval.glo2003.domain.ProductCategory;
import ca.ulaval.glo2003.domain.ProductFilters;
import ca.ulaval.glo2003.dto.ProductDto;
import ca.ulaval.glo2003.dto.ProductResponsedto;
import ca.ulaval.glo2003.exceptions.InvalidParameterException;
import ca.ulaval.glo2003.exceptions.MissingParameterException;
import ca.ulaval.glo2003.exceptions.ItemNotFoundException;
import ca.ulaval.glo2003.exceptions.MissingParameterException;
import ca.ulaval.glo2003.mappers.ProductMapper;
import ca.ulaval.glo2003.repository.ProductRepository;
import ca.ulaval.glo2003.repository.SellerRepository;

public class ProductService {
  private final ProductRepository productRepository;
  private final SellerRepository sellerRepository;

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

  private void validateSellerExists(String vendeurId) {
    if (!sellerRepository.existSeller(vendeurId)) {
      throw new ItemNotFoundException(
          String.format("Le vendeur avec l'ID '%s' n'existe pas", vendeurId));
    }
  }
}

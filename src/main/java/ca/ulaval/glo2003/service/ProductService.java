package ca.ulaval.glo2003.service;

import ca.ulaval.glo2003.domain.Product;
import ca.ulaval.glo2003.domain.ProductCategory;
import ca.ulaval.glo2003.domain.ProductFilters;import ca.ulaval.glo2003.domain.Seller;
import ca.ulaval.glo2003.exceptions.InvalidParameterException;
import ca.ulaval.glo2003.exceptions.MissingParameterException;
import ca.ulaval.glo2003.exceptions.ItemNotFoundException;
import ca.ulaval.glo2003.dto.ProductDto;
import ca.ulaval.glo2003.dto.ProductResponsedto;
import ca.ulaval.glo2003.mappers.ProductMapper;
import ca.ulaval.glo2003.repository.ProductRepository;
import ca.ulaval.glo2003.repository.SellerRepository;

import java.util.List;import java.util.stream.Collectors;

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

        if (requete.getTitle() == null || requete.getTitle().trim().isEmpty()) {
            throw new MissingParameterException("Le titre est requis");
        }

        if (requete.getDescription() == null || requete.getDescription().trim().isEmpty()) {
            throw new MissingParameterException("La description est requise");
        }

        if (requete.getSuggestedPrice() < PRIX_MINIMUM) {
            throw new InvalidParameterException("Le prix suggéré doit être d'au moins 1$");
        }

        if (requete.getCategory() == null || requete.getCategory().trim().isEmpty()) {
            throw new MissingParameterException("La catégorie est requise");
        }

        ProductCategory categorie = requete.getCategoryEnum();
        if (categorie == null) {
            throw new InvalidParameterException("La catégorie '" + requete.getCategory() + "' est invalide. " +
                    "Valeurs acceptées : BEAUTY, SPORTS, ELECTRONICS, HOME, CLOTHING"
            );
        }

        Product product = new Product(
                requete.getTitle(),
                requete.getDescription(),
                requete.getSuggestedPrice(),
                categorie,
                vendeurId
        );

        productRepository.save(product);
        sellerRepository.addProductSeller(product, vendeurId);
        return product.getId();
    }

    public List<ProductResponsedto> getFilteredProducts(ProductFilters filters) {
        List<Product> filteredProducts = productRepository.findAll(filters);

        return filteredProducts.stream()
                .map(ProductMapper::toResponseDto)
                .collect(Collectors.toList());
    }

    private void validateSellerExists(String vendeurId) {
        if (!sellerRepository.existSeller(vendeurId)) {
            throw new ItemNotFoundException(String.format("Le vendeur avec l'ID '%s' n'existe pas", vendeurId));
        }
    }
}

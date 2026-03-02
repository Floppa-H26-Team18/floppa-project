package ca.ulaval.glo2003.service;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

import java.util.Collections;
import java.util.List;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import ca.ulaval.glo2003.domain.Offer;
import ca.ulaval.glo2003.domain.Product;
import ca.ulaval.glo2003.domain.ProductCategory;
import ca.ulaval.glo2003.domain.Seller;
import ca.ulaval.glo2003.dto.ProductDto;
import ca.ulaval.glo2003.exceptions.ItemNotFoundException;
import ca.ulaval.glo2003.repository.OfferRepository;
import ca.ulaval.glo2003.repository.ProductRepository;
import ca.ulaval.glo2003.repository.SellerRepository;

public class ProductServiceGetProductTest {

  @Mock private ProductRepository productRepository;
  @Mock private SellerRepository sellerRepository;
  @Mock private OfferRepository offerRepository;

  private ProductService productService;

  private static final String PRODUCT_ID = "product-123";
  private static final String SELLER_ID = "seller-abc";
  private static final String SELLER_NAME = "John Doe";
  private static final String UNKNOWN_PRODUCT_ID = "unknown-id";

  @BeforeEach
  void setUp() {
    MockitoAnnotations.openMocks(this);
    productService = new ProductService(productRepository, sellerRepository, offerRepository);
  }

  @Test
  void givenExistingProduct_whenGetProduct_thenReturnsProductDto() {
    Product product = createValidProduct();
    Seller seller = createValidSeller();
    when(productRepository.findById(PRODUCT_ID)).thenReturn(product);
    when(sellerRepository.findSellerById(SELLER_ID)).thenReturn(seller);
    when(offerRepository.findByProductId(PRODUCT_ID)).thenReturn(Collections.emptyList());

    ProductDto result = productService.getProduct(PRODUCT_ID);

    assertNotNull(result);
    assertEquals(PRODUCT_ID, result.getId());
    assertEquals("Nice hairbrush", result.getTitle());
  }

  @Test
  void givenExistingProduct_whenGetProduct_thenSellerIdAndNameAreReturned() {
    Product product = createValidProduct();
    Seller seller = createValidSeller();
    when(productRepository.findById(PRODUCT_ID)).thenReturn(product);
    when(sellerRepository.findSellerById(SELLER_ID)).thenReturn(seller);
    when(offerRepository.findByProductId(PRODUCT_ID)).thenReturn(Collections.emptyList());

    ProductDto result = productService.getProduct(PRODUCT_ID);

    assertNotNull(result.getSeller());
    assertEquals(SELLER_ID, result.getSeller().getId());
    assertEquals(SELLER_NAME, result.getSeller().getName());
  }

  @Test
  void givenProductWithNoOffers_whenGetProduct_thenOffersCountIsZeroAndAvgAmountIsNull() {
    Product product = createValidProduct();
    Seller seller = createValidSeller();
    when(productRepository.findById(PRODUCT_ID)).thenReturn(product);
    when(sellerRepository.findSellerById(SELLER_ID)).thenReturn(seller);
    when(offerRepository.findByProductId(PRODUCT_ID)).thenReturn(Collections.emptyList());

    ProductDto result = productService.getProduct(PRODUCT_ID);

    assertEquals(0, result.getOffers().getCount());
    assertNull(result.getOffers().getAvgAmount());
  }

  @Test
  void givenProductWithOffers_whenGetProduct_thenOffersCountAndAvgAmountAreCorrect() {
    Product product = createValidProduct();
    Seller seller = createValidSeller();
    List<Offer> offers =
        List.of(
            new Offer(PRODUCT_ID, "buyer1", 40.0, "A".repeat(50)),
            new Offer(PRODUCT_ID, "buyer2", 60.0, "B".repeat(50)));
    when(productRepository.findById(PRODUCT_ID)).thenReturn(product);
    when(sellerRepository.findSellerById(SELLER_ID)).thenReturn(seller);
    when(offerRepository.findByProductId(PRODUCT_ID)).thenReturn(offers);

    ProductDto result = productService.getProduct(PRODUCT_ID);
    assertEquals(2, result.getOffers().getCount());
    assertEquals(50.0, result.getOffers().getAvgAmount());
  }

  @Test
  void givenNonExistingProduct_whenGetProduct_thenThrowsItemNotFoundException() {
    when(productRepository.findById(UNKNOWN_PRODUCT_ID))
        .thenThrow(new ItemNotFoundException("Ce produit n'existe pas."));

    assertThrows(ItemNotFoundException.class, () -> productService.getProduct(UNKNOWN_PRODUCT_ID));
  }

  private Product createValidProduct() {
    return new Product(
        "Nice hairbrush", "Pink and all.", 34.21, ProductCategory.BEAUTY, SELLER_ID) {
      @Override
      public String getId() {
        return PRODUCT_ID;
      }
    };
  }

  private Seller createValidSeller() {
    Seller seller =
        new Seller() {
          @Override
          public String getId() {
            return SELLER_ID;
          }
        };
    seller.setName(SELLER_NAME);
    return seller;
  }
}

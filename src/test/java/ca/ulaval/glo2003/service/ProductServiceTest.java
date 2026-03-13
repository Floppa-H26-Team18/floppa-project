package ca.ulaval.glo2003.service;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

import ca.ulaval.glo2003.repository.OfferRepository;
import ca.ulaval.glo2003.repository.ProductRepository;
import ca.ulaval.glo2003.repository.SellerRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import ca.ulaval.glo2003.domain.*;
import ca.ulaval.glo2003.dto.ProductResponseDto;
import ca.ulaval.glo2003.exceptions.ItemNotFoundException;
import ca.ulaval.glo2003.exceptions.NotPermittedException;

public class ProductServiceTest {

  @Mock private ProductRepository productRepository;
  @Mock private SellerRepository sellerRepository;
  @Mock private OfferRepository offerRepository;

  private ProductService productService;
  private static final String PRODUCT_ID = "product-456";
  private static final String SELLER_ID = "seller-123";
  private static final String BUYER_USERNAME = "buyer-456";
  private static final String WRONG_SELLER_ID = "wrong-seller-789";
  private static final String NON_EXISTING_BUYER = "unknown-buyer";

  private static final double SUGGESTED_PRICE = 100.0;
  private static final double OFFER_AMOUNT = 150.0;
  private static final String OFFER_MESSAGE = "Great product! ".repeat(10);

  private static final String PRODUCT_TITLE = "Test Product";
  private static final String PRODUCT_DESCRIPTION = "Test Description";
  private static final ProductCategory PRODUCT_CATEGORY = ProductCategory.BEAUTY;

  private static final String SELLER_NAME = "John Doe";
  private static final String SELLER_EMAIL = "john.doe@gmail.com";
  private static final String SELLER_PHONE = "14181234567";

  @BeforeEach
  void setUp() {
    MockitoAnnotations.openMocks(this);
    productService = new ProductService(productRepository, sellerRepository, offerRepository);
  }

  @Test
  void whenGetFilteredProducts_thenReturnsProducts() {
    Product product1 =
        new Product("Pink Brush", "Nice brush", 30.0, ProductCategory.BEAUTY, SELLER_ID);
    Product product2 =
        new Product("Running Shoes", "Great shoes", 80.0, ProductCategory.SPORTS, SELLER_ID);

    Seller seller = new Seller();
    seller.setName("John Doe");

    ProductFilters filters = new ProductFilters(null, null, null, null, null);

    when(sellerRepository.findSellerById(SELLER_ID)).thenReturn(seller);
    when(offerRepository.findByProductId(anyString())).thenReturn(Collections.emptyList());

    when(productRepository.findAll(any(ProductFilters.class)))
        .thenReturn(Arrays.asList(product1, product2));

    List<ProductResponseDto> results = productService.getFilteredProducts(filters);

    assertNotNull(results);
    assertEquals(2, results.size());
    assertEquals("Pink Brush", results.get(0).getTitle());
    assertEquals("Running Shoes", results.get(1).getTitle());

    verify(productRepository).findAll(filters);
  }

  @Test
  void whenGetFilteredProductsWithTitleFilter_thenReturnsMatchingProducts() {
    Product product =
        new Product("Pink Brush", "Nice brush", 30.0, ProductCategory.BEAUTY, SELLER_ID);

    Seller seller = new Seller();
    seller.setName("John Doe");

    ProductFilters filters = new ProductFilters(null, "brush", null, null, null);

    when(productRepository.findAll(any(ProductFilters.class))).thenReturn(Arrays.asList(product));

    when(sellerRepository.findSellerById(SELLER_ID)).thenReturn(seller);
    when(offerRepository.findByProductId(anyString())).thenReturn(Collections.emptyList());

    List<ProductResponseDto> results = productService.getFilteredProducts(filters);

    assertEquals(1, results.size());
    assertEquals("Pink Brush", results.get(0).getTitle());
  }


  @Test
  void givenNewProduct_whenGetProductDtoById_thenSaleStatusIsOngoing() {
    Product product = new Product(
            PRODUCT_TITLE, PRODUCT_DESCRIPTION, SUGGESTED_PRICE, PRODUCT_CATEGORY, SELLER_ID);
    Seller seller = createValidSeller();

    when(productRepository.findById(product.getId())).thenReturn(product);
    when(sellerRepository.findSellerById(SELLER_ID)).thenReturn(seller);

    ProductResponseDto result = productService.getProductDtoById(product.getId());

    assertEquals("ongoing", result.getSaleStatus());
  }
  @Test
  void givenInvalidProductId_whenGetProductDtoById_thenThrowsItemNotFoundException() {
    when(productRepository.findById("invalid")).thenReturn(null);

    assertThrows(ItemNotFoundException.class,
            () -> productService.getProductDtoById("invalid"));
  }
  @Test
  void givenSoldProduct_whenGetProductDtoById_thenSaleStatusIsSold() {
    Product product = createProductWithOffer();
    Seller seller = createValidSeller();

    when(productRepository.findById(product.getId())).thenReturn(product);
    when(sellerRepository.findSellerById(SELLER_ID)).thenReturn(seller);

    productService.sellProduct(product.getId(), SELLER_ID, BUYER_USERNAME);

    ProductResponseDto result = productService.getProductDtoById(product.getId());

    assertEquals("sold", result.getSaleStatus());
  }





  @Test
  void whenGetFilteredProductsWithNoMatch_thenReturnsEmptyList() {
    ProductFilters filters = new ProductFilters(null, "nonexistent", null, null, null);

    when(productRepository.findAll(any(ProductFilters.class))).thenReturn(Collections.emptyList());

    List<ProductResponseDto> results = productService.getFilteredProducts(filters);

    assertNotNull(results);
    assertTrue(results.isEmpty());
  }

  @Test
  void whenSellProductWithWrongSeller_thenThrowsNotPermittedException() {
    Product product = createProductWithOffer();
    Seller seller = createValidSeller();

    when(productRepository.findById(PRODUCT_ID)).thenReturn(product);
    when(sellerRepository.findSellerById(WRONG_SELLER_ID)).thenReturn(seller);

    NotPermittedException exception =
        assertThrows(
            NotPermittedException.class,
            () -> productService.sellProduct(PRODUCT_ID, WRONG_SELLER_ID, BUYER_USERNAME));
    assertTrue(exception.getMessage().contains("proprietaire"));
    verify(productRepository, never()).save(any());
  }

  @Test
  void whenSellProductWithNonExistingBuyer_thenThrowsItemNotFoundException() {
    Product product = createProductWithOffer();
    Seller seller = createValidSeller();

    when(productRepository.findById(PRODUCT_ID)).thenReturn(product);
    when(sellerRepository.findSellerById(SELLER_ID)).thenReturn(seller);

    ItemNotFoundException exception =
        assertThrows(
            ItemNotFoundException.class,
            () -> productService.sellProduct(PRODUCT_ID, SELLER_ID, NON_EXISTING_BUYER));
    assertTrue(exception.getMessage().contains("Aucune offre"));
    verify(productRepository, never()).save(any());
  }

  @Test
  void whenSellProductWithNonExistingProduct_thenThrowsItemNotFoundException() {
    String nonExistingId = "non-existing";
    Seller seller = createValidSeller();

    when(productRepository.findById(nonExistingId)).thenReturn(null);
    when(sellerRepository.findSellerById(SELLER_ID)).thenReturn(seller);

    ItemNotFoundException exception =
        assertThrows(
            ItemNotFoundException.class,
            () -> productService.sellProduct(nonExistingId, SELLER_ID, BUYER_USERNAME));
    assertTrue(exception.getMessage().contains("n'existe pas"));
    verify(productRepository, never()).save(any());
  }

  @Test
  void whenSellProductWithValidData_thenProductIsSold() {
    Product product = createProductWithOffer();
    Seller seller = createValidSeller();

    when(productRepository.findById(PRODUCT_ID)).thenReturn(product);
    when(sellerRepository.findSellerById(SELLER_ID)).thenReturn(seller);

    productService.sellProduct(PRODUCT_ID, SELLER_ID, BUYER_USERNAME);

    verify(productRepository).save(product);
    assertTrue(product.isSold());
    assertNotNull(product.getSelectedOffer());
    assertEquals(BUYER_USERNAME, product.getSelectedOffer().getBuyerUsername());
  }

  @Test
  void whenSellProductWithNonExistingSeller_thenThrowsItemNotFoundException() {
    Product product = createProductWithOffer();
    String nonExistingSeller = "non-existing";

    when(productRepository.findById(PRODUCT_ID)).thenReturn(product);
    when(sellerRepository.findSellerById(nonExistingSeller))
        .thenThrow(new ItemNotFoundException("Vendeur non trouvé"));

    assertThrows(
        ItemNotFoundException.class,
        () -> productService.sellProduct(PRODUCT_ID, nonExistingSeller, BUYER_USERNAME));
    verify(productRepository, never()).save(any());
  }

  private Product createProduct(String title, double price, ProductCategory category) {
    return new Product(title, "Description", price, category, SELLER_ID);
  }

  private Product createProductWithOffer() {
    Product product =
        new Product(
            PRODUCT_TITLE, PRODUCT_DESCRIPTION, SUGGESTED_PRICE, PRODUCT_CATEGORY, SELLER_ID);

    Offer offer = new Offer(PRODUCT_ID, BUYER_USERNAME, OFFER_AMOUNT, OFFER_MESSAGE);

    product.addOffer(offer);
    return product;
  }

  private Seller createValidSeller() {
    Seller seller = new Seller();
    seller.setName(SELLER_NAME);
    seller.setEmail(SELLER_EMAIL);
    seller.setPhoneNumber(SELLER_PHONE);
    return seller;
  }
}

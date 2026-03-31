package ca.ulaval.glo2003.domain;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

import ca.ulaval.glo2003.domain.exception.ItemNotFoundException;
import ca.ulaval.glo2003.domain.exception.NotPermittedException;
import ca.ulaval.glo2003.domain.model.Offer;
import ca.ulaval.glo2003.domain.model.Product;
import ca.ulaval.glo2003.domain.model.ProductCategory;
import ca.ulaval.glo2003.domain.model.SaleStatus;

public class ProductTest {

  private static final String SELLER_ID = "seller-123";
  private static final String BUYER_USERNAME = "buyer-456";
  private static final double SUGGESTED_PRICE = 100.0;
  private static final double OFFER_AMOUNT = 120.0;
  private static final String OFFER_MESSAGE = "I want to buy this! ".repeat(10);

  @Test
  void givenNewProduct_whenCreated_thenStatusIsOngoing() {
    Product product = createValidProduct();

    assertEquals(SaleStatus.ONGOING, product.getSaleStatus());
    assertFalse(product.isSold());
    assertNull(product.getSelectedOffer());
  }

  @Test
  void givenValidOffer_whenSell_thenProductBecomesSold() {
    Offer offer = createValidOffer();
    Product product = createValidProduct();
    product.addOffer(offer);

    product.sell(offer);

    assertTrue(product.isSold());
    assertEquals(SaleStatus.SOLD, product.getSaleStatus());
    assertEquals(offer, product.getSelectedOffer());
  }

  @Test
  void givenAlreadySoldProduct_whenSell_thenThrowsNotPermittedException() {
    Product product = createValidProduct();
    Offer offer = createValidOffer();
    product.addOffer(offer);
    product.sell(offer);

    NotPermittedException exception =
        assertThrows(NotPermittedException.class, () -> product.sell(offer));
    assertTrue(exception.getMessage().contains("deja vendu"));
  }

  @Test
  void givenNoOfferFromBuyer_whenSell_thenThrowsItemNotFoundException() {
    Product product = createValidProduct();
    Offer offer = createValidOffer();

    ItemNotFoundException exception =
        assertThrows(ItemNotFoundException.class, () -> product.sell(offer));
    assertTrue(exception.getMessage().contains("Aucune offre"));
  }

  public Product createValidProduct() {
    return new Product(
        "Test Product", "Test Description", SUGGESTED_PRICE, ProductCategory.BEAUTY, SELLER_ID);
  }

  public Offer createValidOffer() {
    return new Offer("product-id", BUYER_USERNAME, OFFER_AMOUNT, OFFER_MESSAGE);
  }
}

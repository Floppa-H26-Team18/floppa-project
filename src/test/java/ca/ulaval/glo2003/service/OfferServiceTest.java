package ca.ulaval.glo2003.service;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import ca.ulaval.glo2003.domain.Offer;
import ca.ulaval.glo2003.domain.Product;
import ca.ulaval.glo2003.domain.ProductCategory;
import ca.ulaval.glo2003.dto.OfferDto;
import ca.ulaval.glo2003.exceptions.AlreadyExistsException;
import ca.ulaval.glo2003.exceptions.InvalidParameterException;
import ca.ulaval.glo2003.exceptions.ItemNotFoundException;
import ca.ulaval.glo2003.exceptions.MissingParameterException;
import ca.ulaval.glo2003.repository.ProductRepository;

class OfferServiceTest {

    @Mock private ProductRepository productRepository;

    private OfferService offerService;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
        offerService = new OfferService(productRepository);
    }

    @Test
    void whenCreateOfferWithValidData_thenOfferCreated() {
        String productId = "product1";
        String buyerUsername = "buyer1";
        String message = "I am very interested in this product! ".repeat(3);

        OfferDto request = new OfferDto();
        request.setBuyerUsername(buyerUsername);
        request.setAmount(50.0);
        request.setMessage(message);

        Product product =
                new Product("Test Product", "Description", 30.0, ProductCategory.BEAUTY, "seller1");

        when(productRepository.findById(productId)).thenReturn(product);

        OfferDto result = offerService.createOffer(request, productId, buyerUsername);

        assertNotNull(result);
        assertEquals(buyerUsername, result.getBuyerUsername());
        assertEquals(50.0, result.getAmount());
        assertEquals(message, result.getMessage());
        assertNotNull(result.getCreatedAt());

        verify(productRepository).findById(productId);
        verify(productRepository).save(product);
    }

    @Test
    void whenProductIdIsNull_thenThrowsMissingParameterException() {
        OfferDto request = new OfferDto();
        request.setAmount(50.0);
        request.setMessage("Message ".repeat(10));

        assertThrows(
                MissingParameterException.class,
                () -> offerService.createOffer(request, null, "buyer1"));
    }

    @Test
    void whenBuyerUsernameIsNull_thenThrowsMissingParameterException() {
        OfferDto request = new OfferDto();
        request.setAmount(50.0);
        request.setMessage("Message ".repeat(10));

        assertThrows(
                MissingParameterException.class,
                () -> offerService.createOffer(request, "product1", null));
    }

    @Test
    void whenMessageIsNull_thenThrowsMissingParameterException() {
        OfferDto request = new OfferDto();
        request.setAmount(50.0);
        request.setMessage(null);

        assertThrows(
                MissingParameterException.class,
                () -> offerService.createOffer(request, "product1", "buyer1"));
    }

    @Test
    void whenMessageTooShort_thenThrowsInvalidParameterException() {
        OfferDto request = new OfferDto();
        request.setAmount(50.0);
        request.setMessage("Short");

        Product product =
                new Product("Test Product", "Description", 30.0, ProductCategory.BEAUTY, "seller1");

        when(productRepository.findById("product1")).thenReturn(product);

        assertThrows(
                InvalidParameterException.class,
                () -> offerService.createOffer(request, "product1", "buyer1"));
    }

    @Test
    void whenProductNotFound_thenThrowsItemNotFoundException() {
        OfferDto request = new OfferDto();
        request.setAmount(50.0);
        request.setMessage("Message ".repeat(10));

        when(productRepository.findById("nonexistent")).thenReturn(null);

        assertThrows(
                ItemNotFoundException.class,
                () -> offerService.createOffer(request, "nonexistent", "buyer1"));
    }

    @Test
    void whenAmountBelowSuggestedPrice_thenThrowsInvalidParameterException() {
        OfferDto request = new OfferDto();
        request.setAmount(20.0);
        request.setMessage("Message ".repeat(10));

        Product product =
                new Product("Test Product", "Description", 30.0, ProductCategory.BEAUTY, "seller1");

        when(productRepository.findById("product1")).thenReturn(product);

        assertThrows(
                InvalidParameterException.class,
                () -> offerService.createOffer(request, "product1", "buyer1"));
    }

    @Test
    void whenBuyerAlreadyHasOffer_thenThrowsAlreadyExistsException() {
        String productId = "product1";
        String buyerUsername = "buyer1";

        OfferDto request = new OfferDto();
        request.setAmount(50.0);
        request.setMessage("Message ".repeat(10));

        Product product =
                new Product("Test Product", "Description", 30.0, ProductCategory.BEAUTY, "seller1");

        Offer existingOffer = new Offer(productId, buyerUsername, 40.0, "Existing ".repeat(10));
        product.addOffer(existingOffer);

        when(productRepository.findById(productId)).thenReturn(product);

        assertThrows(
                AlreadyExistsException.class,
                () -> offerService.createOffer(request, productId, buyerUsername));
    }
}
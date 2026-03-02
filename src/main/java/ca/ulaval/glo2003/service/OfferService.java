package ca.ulaval.glo2003.service;

import ca.ulaval.glo2003.domain.Offer;
import ca.ulaval.glo2003.domain.Product;
import ca.ulaval.glo2003.dto.OfferDto;
import ca.ulaval.glo2003.exceptions.AlreadyExistsException;
import ca.ulaval.glo2003.exceptions.InvalidParameterException;
import ca.ulaval.glo2003.exceptions.ItemNotFoundException;
import ca.ulaval.glo2003.exceptions.MissingParameterException;
import ca.ulaval.glo2003.mappers.OfferMapper;
import ca.ulaval.glo2003.repository.ProductRepository;

public class OfferService {

    private final ProductRepository productRepository;
    private static final int MIN_MESSAGE_LENGTH = 50;

    public OfferService() {
        this.productRepository = ProductRepository.getInstance();
    }

    public OfferDto createOffer(OfferDto offerDto, String productId, String buyerUsername) {

        validateRequiredParameters(offerDto, productId, buyerUsername);

        productId = productId.trim();
        buyerUsername = buyerUsername.trim();
        String message = offerDto.getMessage().trim();

        validateMessage(message);

        Product product = getExistingProduct(productId);

        validateOfferUniqueness(product, buyerUsername);

        validateAmount(offerDto.getAmount(), product);

        Offer offer = OfferMapper.toDomain(offerDto, productId, buyerUsername);

        product.addOffer(offer);
        productRepository.save(product);

        return OfferMapper.toDto(offer);
    }

    private void validateOfferUniqueness(Product product, String buyerUsername) {
        if (product.hasOfferFromBuyer(buyerUsername)) {
            throw new AlreadyExistsException(
                    "Une offre existe déjà pour l'utilisateur '" + buyerUsername + "' sur ce produit"
            );
        }
    }

    private Product getExistingProduct(String productId) {
        Product product = productRepository.findById(productId);

        if (product == null) {
            throw new ItemNotFoundException(
                    "Le produit avec l'identifiant '" + productId + "' n'existe pas"
            );
        }

        return product;
    }

    private void validateRequiredParameters(OfferDto offerDto, String productId, String buyerUsername) {

        if (productId == null || productId.isBlank()) {
            throw new MissingParameterException("Le paramètre productId est requis");
        }

        if (buyerUsername == null || buyerUsername.isBlank()) {
            throw new MissingParameterException("L'en-tête X-Buyer-Username est requis");
        }

        if (offerDto == null) {
            throw new MissingParameterException("Le corps de la requête est requis");
        }

        if (offerDto.getMessage() == null || offerDto.getMessage().isBlank()) {
            throw new MissingParameterException("Le message est requis");
        }
    }

    private void validateMessage(String message) {
        if (message.length() < MIN_MESSAGE_LENGTH) {
            throw new InvalidParameterException(
                    "Le message doit contenir au minimum " + MIN_MESSAGE_LENGTH + " caractères"
            );
        }
    }
    private void validateAmount(double amount, Product product) {
        if (amount < product.getSuggestedPrice()) {
            throw new InvalidParameterException(
                    "Le montant minimal doit être de " + product.getSuggestedPrice()
            );
        }
    }
}
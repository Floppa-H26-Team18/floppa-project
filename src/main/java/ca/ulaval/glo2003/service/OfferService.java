package ca.ulaval.glo2003.service;

import ca.ulaval.glo2003.domain.Offer;
import ca.ulaval.glo2003.domain.Product;
import ca.ulaval.glo2003.dto.OfferDto;
import ca.ulaval.glo2003.exceptions.AlreadyExistsException;
import ca.ulaval.glo2003.exceptions.InvalidParameterException;
import ca.ulaval.glo2003.exceptions.ItemNotFoundException;
import ca.ulaval.glo2003.exceptions.MissingParameterException;
import ca.ulaval.glo2003.mappers.OfferMapper;
import ca.ulaval.glo2003.repository.OfferRepository;
import ca.ulaval.glo2003.repository.ProductRepository;

public class OfferService {

    private final ProductRepository productRepository;
    private final OfferRepository offerRepository;
    private static final int CARACTERE_MINIMUM_MESSAGE =50;

    public OfferService() {
        this.productRepository = new ProductRepository();
        this.offerRepository = new OfferRepository();
    }

    public OfferDto createOffer(OfferDto offerDto, String productId, String buyerUsername) {

        validateRequiredParameters(offerDto, productId, buyerUsername);

        productId = productId.trim();
        buyerUsername = buyerUsername.trim();
        String message = offerDto.getMessage().trim();

        validateMessage(message);

        Product product = validateProductExists(productId);

        validateOfferUniqueness(productId, buyerUsername);

        validateAmount(offerDto.getAmount(), product);

        Offer offer = OfferMapper.toDomain(offerDto, productId, buyerUsername);

        return OfferMapper.toDto(offerRepository.save(offer));
    }

    private void validateOfferUniqueness(String productId, String buyerUsername) {

        if (offerRepository.findByProductIdAndBuyerUsername(productId, buyerUsername) != null) {
            throw new AlreadyExistsException(
                    "Une offre existe déjà pour l'utilisateur '" + buyerUsername + "' sur ce produit");
        }
    }


    private Product validateProductExists(String productId) {

        Product product = productRepository.getProductById(productId);

        if (product == null) {
            throw new ItemNotFoundException(
                    "Le produit avec l'ID '" + productId + "' n'existe pas");
        }

        return product;
    }


    private void validateRequiredParameters(OfferDto offerDto, String productId, String buyerUsername) {

        if (productId == null || productId.isBlank()) {
            throw new MissingParameterException("Le paramètre productId est requis");
        }

        if (buyerUsername == null || buyerUsername.isBlank()) {
            throw new MissingParameterException("Le header X-Buyer-Username est requis");
        }

        if (offerDto == null) {
            throw new MissingParameterException("Le body est requis");
        }

        if (offerDto.getMessage() == null || offerDto.getMessage().isBlank()) {
            throw new MissingParameterException("Le message est requis");
        }
    }

    private void validateMessage(String message) {
        if (message.length() < CARACTERE_MINIMUM_MESSAGE) {
            throw new InvalidParameterException(
                    "Le message doit contenir au minimum " + CARACTERE_MINIMUM_MESSAGE + " caractères");
        }
    }

    private void validateAmount(double amount, Product product) {

        if (amount < product.getSuggestPrice()) {
            throw new InvalidParameterException(
                    "Le montant minimum doit être : " + product.getSuggestPrice());
        }
    }


}

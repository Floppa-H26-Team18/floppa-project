package ca.ulaval.glo2003.application.service;

import java.time.LocalDate;
import java.time.Period;
import java.util.regex.Pattern;

import ca.ulaval.glo2003.infrastructure.config.AppContext;
import ca.ulaval.glo2003.domain.model.Seller;
import ca.ulaval.glo2003.domain.exception.InvalidParameterException;
import ca.ulaval.glo2003.domain.exception.MissingParameterException;
import ca.ulaval.glo2003.domain.repository.SellerRepository;

public class SellerService {

    private final SellerRepository sellerRepository;
    private static final int MINIMUM_AGE = 18;
    private static final Pattern EMAIL_PATTERN =
            Pattern.compile("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$");
    private static final int MIN_SIZE_NUMBER = 11;

    public SellerService(SellerRepository sellerRepository) {
        this.sellerRepository = sellerRepository;
    }

    public SellerService() {
        this.sellerRepository = AppContext.SELLER_REPOSITORY;
    }

    public String createSeller(Seller seller) {
        validateSeller(seller);
        sellerRepository.save(seller);
        return seller.getId();
    }

    public Seller getSeller(String sellerId) {
        return sellerRepository.findSellerById(sellerId);
    }

    private void validateSeller(Seller seller) {
        validateRequiredField("name", seller.getName());
        validateRequiredField("email", seller.getEmail());
        validateRequiredField("phoneNumber", seller.getPhoneNumber());
        validateRequiredField("bio", seller.getBio());

        if (seller.getBirthdate() == null) {
            throw new MissingParameterException("Le paramètre 'birthdate' est obligatoire.");
        }

        validateEmail(seller.getEmail());
        validatePhoneNumber(seller.getPhoneNumber());
        validateAge(seller.getBirthdate());
    }

    private void validateRequiredField(String fieldName, String value) {
        if (value == null) {
            throw new MissingParameterException("Le paramètre '" + fieldName + "' est obligatoire.");
        }
        if (value.trim().isEmpty()) {
            throw new InvalidParameterException("Le paramètre '" + fieldName + "' est obligatoire.");
        }
    }

    private void validateEmail(String email) {
        if (!EMAIL_PATTERN.matcher(email).matches()) {
            throw new InvalidParameterException(
                    "Le paramètre 'email' doit être une adresse courriel valide.");
        }
    }

    private void validatePhoneNumber(String phoneNumber) {
        if (phoneNumber.length() < MIN_SIZE_NUMBER) {
            throw new InvalidParameterException(
                    "Le paramètre 'phoneNumber' doit contenir au moins " + MIN_SIZE_NUMBER + " caracteres.");
        }
        if (phoneNumber.matches(".*[a-zA-Z].*")) {
            throw new InvalidParameterException(
                    "Le numero de telephone ne doit pas contenir des lettres");
        }
    }

    private void validateAge(LocalDate birthdate) {
        if (birthdate.isAfter(LocalDate.now())) {
            throw new InvalidParameterException(
                    "Le paramètre 'birthdate' ne peut pas être une date dans le futur.");
        }
        int age = Period.between(birthdate, LocalDate.now()).getYears();
        if (age < MINIMUM_AGE) {
            throw new InvalidParameterException(
                    "Le paramètre 'birthdate' indique que le vendeur doit avoir au moins "
                            + MINIMUM_AGE + " ans.");
        }
    }
}
package ca.ulaval.glo2003.service;

import java.time.LocalDate;
import java.time.Period;
import java.util.regex.Pattern;

import ca.ulaval.glo2003.AppContext;
import ca.ulaval.glo2003.domain.Seller;
import ca.ulaval.glo2003.dto.SellerDto;
import ca.ulaval.glo2003.exceptions.InvalidParameterException;
import ca.ulaval.glo2003.exceptions.MissingParameterException;
import ca.ulaval.glo2003.mappers.SellerMapper;
import ca.ulaval.glo2003.repository.SellerRepository;
import ca.ulaval.glo2003.repository.memory.InMemorySellerRepository;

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

    public String createSeller(SellerDto request) {
        validateSellerRequest(request);
        Seller seller = SellerMapper.toDomain(request);
        sellerRepository.save(seller);

        return seller.getId();
    }

    public SellerDto getSellerResponse(String sellerId) {
        Seller seller = sellerRepository.findSellerById(sellerId);
        return SellerMapper.toDto(seller);
    }

    public Seller getSeller(String sellerId) {
        return sellerRepository.findSellerById(sellerId);
    }


    private void validateSellerRequest(SellerDto request) {
        validateRequiredField("name", request.getName());
        validateRequiredField("email", request.getEmail());
        validateRequiredField("phoneNumber", request.getPhoneNumber());
        validateRequiredField("bio", request.getBio());

        if (request.getBirthdate() == null || request.getBirthdate().toString().isEmpty()) {
            throw new MissingParameterException("Le paramètre 'birthdate' est obligatoire.");
        }

        validateEmail(request.getEmail());
        validatePhoneNumber(request.getPhoneNumber());
        validateAge(request.getBirthdate());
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
        if (email.trim().isEmpty()) {
            throw new InvalidParameterException(
                    "Le paramètre 'email' doit être une adresse courriel valide.");
        }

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
                    "Le paramètre 'birthdate' indique que le vendeur doit avoir au moins \" + MINIMUM_AGE + \" ans\".");
        }
    }
}

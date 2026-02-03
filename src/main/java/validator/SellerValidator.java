package validator;

import ca.ulaval.glo2003.dto.SellerDto;
import ca.ulaval.glo2003.exceptions.InvalidParameterException;
import ca.ulaval.glo2003.exceptions.MissingParameterException;

import java.time.LocalDate;
import java.time.Period;
import java.util.regex.Pattern;

public class SellerValidator {

    private static final int MINIMUM_AGE = 18;
    private static final Pattern EMAIL_PATTERN = Pattern.compile(
            "^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$"
    );
    private static final Pattern PHONE_PATTERN = Pattern.compile("^\\d{11}$");

    public void validateSellerRequest(SellerDto request) {
        validateRequiredField("name", request.getName());
        validateRequiredField("email", request.getEmail());
        validateRequiredField("phoneNumber", request.getPhoneNumber().toString());
        validateRequiredField("bio", request.getBio());

        if (request.getBirthdate() == null) {
            throw new MissingParameterException("Paramètre manquant : birthdate");
        }

        validateEmail(request.getEmail());
        validatePhoneNumber(request.getPhoneNumber().toString());
        validateAge(request.getBirthdate());
    }

    private void validateRequiredField(String fieldName, String value) {
        if (value == null || value.trim().isEmpty()) {
            throw new MissingParameterException("Paramètre manquant : " + fieldName);
        }
    }

    private void validateEmail(String email) {
        if (!EMAIL_PATTERN.matcher(email).matches()) {
            throw new InvalidParameterException("Paramètre invalide 'email' : doit être une adresse email valide");
        }
    }

    private void validatePhoneNumber(String phoneNumber) {
        if (!PHONE_PATTERN.matcher(phoneNumber).matches()) {
            throw new InvalidParameterException("Paramètre invalide 'phoneNumber' : doit être composé de 11 chiffres");
        }
    }

    private void validateAge(LocalDate birthdate) {
        if (birthdate.isAfter(LocalDate.now())) {
            throw new InvalidParameterException("Paramètre invalide 'birthdate' : ne peut pas être dans le futur");
        }

        int age = Period.between(birthdate, LocalDate.now()).getYears();
        if (age < MINIMUM_AGE) {
            throw new InvalidParameterException("Paramètre invalide 'birthdate' : le vendeur doit avoir au moins " + MINIMUM_AGE + " ans");
        }
    }
}
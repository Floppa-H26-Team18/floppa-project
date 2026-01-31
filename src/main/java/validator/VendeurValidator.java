package validator;

import ca.ulaval.glo2003.dto.RequeteVendeur;
import exception.InvalidParameterException;
import exception.MissingParameterException;

import java.time.LocalDate;
import java.time.Period;
import java.util.regex.Pattern;

public class VendeurValidator {

    private static final int AGE_MINIMUM = 18;
    private static final Pattern EMAIL_PATTERN = Pattern.compile(
            "^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$"
    );
    private static final Pattern PHONE_PATTERN = Pattern.compile("^\\d{11}$");

    public void validerRequeteVendeur(RequeteVendeur requete) {
        validerChampObligatoire("name", requete.getName());
        validerChampObligatoire("email", requete.getEmail());
        validerChampObligatoire("phoneNumber", requete.getPhoneNumber());
        validerChampObligatoire("bio", requete.getBio());

        if (requete.getBirthdate() == null) {
            throw new MissingParameterException("birthdate");
        }

        validerEmail(requete.getEmail());
        validerTelephone(requete.getPhoneNumber());
        validerAge(requete.getBirthdate());
    }

    private void validerChampObligatoire(String nomChamp, String valeur) {
        if (valeur == null || valeur.trim().isEmpty()) {
            throw new MissingParameterException(nomChamp);
        }
    }

    private void validerEmail(String email) {
        if (!EMAIL_PATTERN.matcher(email).matches()) {
            throw new InvalidParameterException("email", "doit etre un email valide");
        }
    }

    private void validerTelephone(String phoneNumber) {
        if (!PHONE_PATTERN.matcher(phoneNumber).matches()) {
            throw new InvalidParameterException("phoneNumber", "doit etre un numéro de 11 chiffre");
        }
    }

    private void validerAge(LocalDate birthdate) {
        if (birthdate.isAfter(LocalDate.now())) {
            throw new InvalidParameterException("birthdate", "ne doit pas etre une date dans le future");
        }

        int age = Period.between(birthdate, LocalDate.now()).getYears();
        if (age < AGE_MINIMUM) {
            throw new InvalidParameterException("birthdate",
                    "le vendeur doit etre agé de " + AGE_MINIMUM + " ans ou plus");
        }
    }
}
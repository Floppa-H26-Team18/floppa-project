package ca.ulaval.glo2003.domain;

public class PhoneNumber {
    private final String countryCode;
    private final String number;

    public PhoneNumber(String countryCode, String number) {
        if (countryCode == null || number == null) {
            throw new IllegalArgumentException("Numéro de téléphone invalide");
        }
        this.countryCode = countryCode;
        this.number = number;
    }

    public PhoneNumber(String fullNumber) {
        if (fullNumber == null || fullNumber.length() < 2) {
            throw new IllegalArgumentException("Numéro de téléphone invalide");
        }
        this.countryCode = fullNumber.substring(0, 1);
        this.number = fullNumber.substring(1);
    }

    public String getCountryCode() {
        return countryCode;
    }

    public String getNumber() {
        return number;
    }

    @Override
    public String toString() {
        return countryCode + " " + number;
    }
}

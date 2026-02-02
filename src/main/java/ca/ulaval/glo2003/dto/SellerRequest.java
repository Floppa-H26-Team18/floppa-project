package ca.ulaval.glo2003.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;

import java.time.LocalDate;

public class SellerRequest {

    @NotBlank(message = "Paramètre manquant : name")
    private String name;

    @NotNull(message = "Paramètre manquant : birthdate")
    private LocalDate birthdate;

    @NotBlank(message = "Paramètre manquant : email")
    @Email(message = "Paramètre invalide 'email' : doit être une adresse email valide")
    private String email;

    @NotBlank(message = "Paramètre manquant : phoneNumber")
    @Pattern(regexp = "^\\d{11}$", message = "Paramètre invalide 'phoneNumber' : doit être composé de 11 chiffres")
    private String phoneNumber;

    @NotBlank(message = "Paramètre manquant : bio")
    private String bio;


    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public LocalDate getBirthdate() { return birthdate; }
    public void setBirthdate(LocalDate birthdate) { this.birthdate = birthdate; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getPhoneNumber() { return phoneNumber; }
    public void setPhoneNumber(String phoneNumber) { this.phoneNumber = phoneNumber; }

    public String getBio() { return bio; }
    public void setBio(String bio) { this.bio = bio; }
}
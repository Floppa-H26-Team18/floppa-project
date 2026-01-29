package ca.ulaval.glo2003.dto;

import java.time.LocalDate;

public class RequeteVendeur {
    private String name;
    private LocalDate birthdate;
    private String email;
    private String phoneNumber;
    private String bio;

    // Getters et Setters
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


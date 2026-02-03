package ca.ulaval.glo2003.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

public class SellerDto {

    private String id;

    private  LocalDateTime createdAt;
    @NotBlank(message = "Paramètre manquant : name")
    private String name;

    @NotNull(message = "Paramètre manquant : birthdate")
    private LocalDate birthdate;

    @NotBlank(message = "Paramètre manquant : email")
    private String email;

    @NotBlank(message = "Paramètre manquant : phoneNumber")
    private String phoneNumber;

    @NotBlank(message = "Paramètre manquant : bio")
    private String bio;

    private List<ProductDto> products;


    public String getName() { return name; }

    public String getId() {return id;}
    public void setName(String name) { this.name = name; }

    public LocalDate getBirthdate() { return birthdate; }
    public void setBirthdate(LocalDate birthdate) { this.birthdate = birthdate; }

    public LocalDateTime getCreatedAt() { return this.createdAt; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getPhoneNumber() { return phoneNumber; }
    public void setPhoneNumber(String phoneNumber) { this.phoneNumber = phoneNumber; }

    public String getBio() { return bio; }
    public void setBio(String bio) { this.bio = bio; }

    public void setProduct(List<ProductDto> products) {
        this.products = products;
    }

    public List<ProductDto> getProducts() {
        return products;
    }

    public void setId(String id) {
        this.id = id;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }


}
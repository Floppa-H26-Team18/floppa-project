package ca.ulaval.glo2003.dto;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

public class SellerDto {

  private String id;
  private LocalDateTime createdAt;
  private String name;
  private LocalDate birthdate;
  private String email;
  private String phoneNumber;
  private String bio;
  private List<ProductDto> products;

  public String getId() {
    return id;
  }

  public void setId(String id) {
    this.id = id;
  }

  public LocalDateTime getCreatedAt() {
    return createdAt;
  }

  public void setCreatedAt(LocalDateTime createdAt) {
    this.createdAt = createdAt;
  }

  public void setProducts(List<ProductDto> products) {
    this.products = products;
  }

  public String getName() {
    return name;
  }

  public void setName(String name) {
    this.name = name;
  }

  public LocalDate getBirthdate() {
    return birthdate;
  }

  public void setBirthdate(LocalDate birthdate) {
    this.birthdate = birthdate;
  }

  public String getEmail() {
    return email;
  }

  public void setEmail(String email) {
    this.email = email;
  }

  public String getPhoneNumber() {
    return phoneNumber;
  }

  public void setPhoneNumber(String phoneNumber) {
    this.phoneNumber = phoneNumber;
  }

  public String getBio() {
    return bio;
  }

  public void setBio(String bio) {
    this.bio = bio;
  }

  public List<ProductDto> getProducts() {
    return products;
  }

  public void setProduct(List<ProductDto> products) {
    this.products = products;
  }
}

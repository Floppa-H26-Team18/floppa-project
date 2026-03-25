package ca.ulaval.glo2003.domain.model;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

public class Seller {
  private final String id;
  private String name;
  private LocalDate birthdate;
  private String email;
  private String phoneNumber;
  private String bio;
  private final LocalDateTime createdAt;
  private final List<Product> products;

  public Seller() {
    this.id = UUID.randomUUID().toString();
    this.createdAt = LocalDateTime.now();
    products = new ArrayList<>();
  }

  public Seller(String id, LocalDateTime createdAt) {
      this.id = id;
      this.createdAt = createdAt;
      this.products = new ArrayList<>();
  }

  public String getId() {
    return id;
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

  public LocalDateTime getCreatedAt() {
    return createdAt;
  }

  public void addProduct(Product product) {
    products.add(product);
  }

  public List<Product> getProducts() {
    return products;
  }
}

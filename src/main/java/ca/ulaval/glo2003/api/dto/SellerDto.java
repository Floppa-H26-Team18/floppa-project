package ca.ulaval.glo2003.api.dto;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

import jakarta.json.bind.annotation.JsonbCreator;
import jakarta.json.bind.annotation.JsonbProperty;

public record SellerDto(
    String id,
    String name,
    String email,
    String bio,
    String phoneNumber,
    LocalDate birthdate,
    List<ProductDto> products,
    LocalDateTime createdAt) {

  @JsonbCreator
  public SellerDto(
      @JsonbProperty("name") String name,
      @JsonbProperty("email") String email,
      @JsonbProperty("phoneNumber") String phoneNumber,
      @JsonbProperty("bio") String bio,
      @JsonbProperty("birthdate") LocalDate birthdate) {
    this(null, name, email, bio, phoneNumber, birthdate, null, null);
  }
}

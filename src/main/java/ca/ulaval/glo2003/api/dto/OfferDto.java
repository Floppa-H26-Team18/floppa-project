package ca.ulaval.glo2003.api.dto;

import java.time.LocalDateTime;

import jakarta.json.bind.annotation.JsonbNillable;

@JsonbNillable(true)
public record OfferDto(
    String buyerUsername, Double amount, String message, LocalDateTime createdAt) {
  public OfferDto(String buyerUsername, Double amount, String message, LocalDateTime createdAt) {
    this.buyerUsername = buyerUsername;
    this.amount = amount;
    this.message = message;
    this.createdAt = createdAt;
  }
}

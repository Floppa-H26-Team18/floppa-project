package ca.ulaval.glo2003.dto;

import jakarta.json.bind.annotation.JsonbNillable;

import java.time.LocalDateTime;

@JsonbNillable(true)
public record OfferDto (String buyerUsername, double amount,
                        String message, LocalDateTime createdAt){
  public OfferDto(String buyerUsername, double amount, String message, LocalDateTime createdAt) {
    this.buyerUsername = buyerUsername;
    this.amount = amount;
    this.message = message;
    this.createdAt = createdAt;
  }

}

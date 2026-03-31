package ca.ulaval.glo2003.api.dto;

import jakarta.json.bind.annotation.JsonbNillable;

@JsonbNillable(true)
public record SelectedOfferDto(String username, double amount) {}

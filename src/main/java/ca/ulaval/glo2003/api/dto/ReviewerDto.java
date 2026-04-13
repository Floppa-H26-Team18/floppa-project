package ca.ulaval.glo2003.api.dto;

import jakarta.json.bind.annotation.JsonbNillable;

@JsonbNillable(false)
public record ReviewerDto(int rating, String comment) {
}

package ca.ulaval.glo2003.api.dto;

import java.util.List;

public record ReviewersDto(List<ReviewerDto> reviews, Double averageRating) {
}

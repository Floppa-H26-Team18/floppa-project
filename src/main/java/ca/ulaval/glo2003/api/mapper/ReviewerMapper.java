package ca.ulaval.glo2003.api.mapper;

import ca.ulaval.glo2003.api.dto.ReviewerDto;
import ca.ulaval.glo2003.api.dto.ReviewersDto;
import ca.ulaval.glo2003.domain.model.ReviewerProduct;
import ca.ulaval.glo2003.domain.model.ReviewerSeller;

import java.util.List;

public class ReviewerMapper {
    public ReviewerMapper() {
    }

    public static ReviewerDto toDto(ReviewerProduct reviewerProduct) {
        return new ReviewerDto(reviewerProduct.getRating(), reviewerProduct.getComment());
    }

    public static ReviewersDto toDtos(List<ReviewerProduct> reviewersProduct) {
        List<ReviewerDto> reviewerDtos = reviewersProduct.stream()
                .map(ReviewerMapper::toDto)
                .toList();
        return new ReviewersDto(reviewerDtos, reviewersProduct.stream().mapToDouble(ReviewerProduct::getRating).average().orElse(0.0));
    }

    public static ReviewerDto toDto(ReviewerSeller reviewerSeller) {
        return new ReviewerDto(reviewerSeller.getRating(), reviewerSeller.getComment());
    }
}

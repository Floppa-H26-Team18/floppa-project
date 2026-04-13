package ca.ulaval.glo2003.api.mapper;

import ca.ulaval.glo2003.api.dto.ReviewerDto;
import ca.ulaval.glo2003.domain.model.ReviewerProduct;
import ca.ulaval.glo2003.domain.model.ReviewerSeller;

public class ReviewerMapper {
    public ReviewerMapper(){}

    public static ReviewerDto toDto(ReviewerProduct reviewerProduct){
        return new ReviewerDto(reviewerProduct.getRating(),reviewerProduct.getComment());
    }
    public static ReviewerDto toDto(ReviewerSeller reviewerSeller){
        return new ReviewerDto(
                reviewerSeller.getRating(),
                reviewerSeller.getComment()
        );
    }
}

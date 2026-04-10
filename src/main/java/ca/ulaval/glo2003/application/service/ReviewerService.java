package ca.ulaval.glo2003.application.service;

import ca.ulaval.glo2003.domain.model.ReviewerProduct;
import ca.ulaval.glo2003.domain.repository.ProductRepository;
import ca.ulaval.glo2003.domain.repository.SellerRepository;

public class ReviewerService {
    private final ProductRepository productRepository;
    private final SellerRepository sellerRepository;

    public ReviewerService(ProductRepository productRepository, SellerRepository sellerRepository) {
        this.productRepository = productRepository;
        this.sellerRepository = sellerRepository;
    }

    public ReviewerProduct createReviewer(int rating, String comment, String reviewerName, String productId) {

        ReviewerProduct reviewer = new ReviewerProduct(rating, comment, reviewerName,productId);
        productRepository.saveReviewerProduct(reviewer);

        return reviewer;
    }
}

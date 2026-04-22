package ca.ulaval.glo2003.application.service;

import java.util.List;

import ca.ulaval.glo2003.api.dto.ReviewerDto;
import ca.ulaval.glo2003.api.dto.ReviewersDto;
import ca.ulaval.glo2003.api.mapper.ReviewerMapper;
import ca.ulaval.glo2003.domain.model.Product;
import ca.ulaval.glo2003.domain.model.ReviewerProduct;
import ca.ulaval.glo2003.domain.model.ReviewerSeller;
import ca.ulaval.glo2003.domain.repository.ProductRepository;
import ca.ulaval.glo2003.domain.repository.SellerRepository;

public class ReviewerService {

  private final ProductRepository productRepository;
  private final SellerRepository sellerRepository;

  public ReviewerService(ProductRepository productRepository, SellerRepository sellerRepository) {
    this.productRepository = productRepository;
    this.sellerRepository = sellerRepository;
  }

  public ReviewerProduct createReviewer(
      int rating, String comment, String reviewerName, String productId) {

    ReviewerProduct reviewer = new ReviewerProduct(rating, comment, reviewerName, productId);
    productRepository.saveReviewerProduct(reviewer);

    return reviewer;
  }

  public ReviewerSeller createSellerReviewer(
      int rating, String comment, String reviewerName, String sellerId) {

    if (!sellerRepository.existSeller(sellerId)) {
      throw new IllegalArgumentException("Seller not found");
    }

    if (rating < 1 || rating > 5) {
      throw new IllegalArgumentException("Rating invalide");
    }

    if (comment == null || comment.isBlank()) {
      throw new IllegalArgumentException("Commentaire requis");
    }

    if (reviewerName == null || reviewerName.isBlank()) {
      throw new IllegalArgumentException("Utilisateur invalide");
    }

    ReviewerSeller reviewer = new ReviewerSeller(rating, comment, reviewerName, sellerId);

    sellerRepository.saveReviewerSeller(reviewer);

    return reviewer;
  }

  public ReviewersDto getSellerReviews(String sellerId) {

    List<ReviewerSeller> reviews = sellerRepository.findReviewsBySellerId(sellerId);

    List<ReviewerDto> dtos =
        reviews.stream().map(r -> new ReviewerDto(r.getRating(), r.getComment())).toList();

    double average = reviews.stream().mapToInt(ReviewerSeller::getRating).average().orElse(0.0);

    return new ReviewersDto(dtos, average);
  }

  public ReviewersDto getProductReviews(String productId) {
    Product product = productRepository.findById(productId);
    return ReviewerMapper.toDtos(product.getReviewers());
  }
}

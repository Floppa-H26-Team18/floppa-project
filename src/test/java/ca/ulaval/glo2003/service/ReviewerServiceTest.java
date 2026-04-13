package ca.ulaval.glo2003.service;

import ca.ulaval.glo2003.application.service.ReviewerService;
import ca.ulaval.glo2003.domain.repository.SellerRepository;
import ca.ulaval.glo2003.infrastructure.persistence.memory.InMemorySellerRepository;
import ca.ulaval.glo2003.domain.model.Seller;
import ca.ulaval.glo2003.api.dto.ReviewersDto;
import java.time.LocalDateTime;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class ReviewerServiceTest {

    private ReviewerService reviewerService;
    private SellerRepository sellerRepository;

    @BeforeEach
    void setup() {
        sellerRepository = new InMemorySellerRepository();
        reviewerService = new ReviewerService(null, sellerRepository);

        Seller seller = new Seller("seller1", LocalDateTime.now());
        sellerRepository.save(seller);
    }

    @Test
    void givenValidReview_whenCreateSellerReview_thenReviewIsSavedAndAverageIsCorrect() {
        reviewerService.createSellerReviewer(5, "Excellent", "alice", "seller1");

        ReviewersDto result = reviewerService.getSellerReviews("seller1");

        assertEquals(1, result.reviews().size());
        assertEquals(5.0, result.averageRating());
    }

    @Test
    void givenInvalidRating_whenCreateSellerReview_thenThrowsException() {
        assertThrows(IllegalArgumentException.class, () -> {
            reviewerService.createSellerReviewer(6, "Bad", "alice", "seller1");
        });
    }

    @Test
    void givenNonExistingSeller_whenCreateSellerReview_thenThrowsException() {
        assertThrows(IllegalArgumentException.class, () -> {
            reviewerService.createSellerReviewer(5, "Ok", "alice", "unknown");
        });
    }

    @Test
    void givenEmptyComment_whenCreateSellerReview_thenThrowsException() {
        assertThrows(IllegalArgumentException.class, () -> {
            reviewerService.createSellerReviewer(5, "", "alice", "seller1");
        });
    }

    @Test
    void givenNoReviews_whenGetSellerReviews_thenReturnsEmptyListAndZeroAverage() {
        ReviewersDto result = reviewerService.getSellerReviews("seller1");

        assertEquals(0, result.reviews().size());
        assertEquals(0.0, result.averageRating());
    }
}
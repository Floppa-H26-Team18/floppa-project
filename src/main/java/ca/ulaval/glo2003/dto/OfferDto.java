package ca.ulaval.glo2003.dto;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public class OfferDto {
    private final String id;
    private final String productId;
    private final String buyerUsername;
    private final BigDecimal amount;
    private final String message;
    private final LocalDateTime createdAt;

    public OfferDto(String id, String productId, String buyerUsername,
                    BigDecimal amount, String message, LocalDateTime createdAt) {
        this.id = id;
        this.productId = productId;
        this.buyerUsername = buyerUsername;
        this.amount = amount;
        this.message = message;
        this.createdAt = createdAt;
    }

    public String getId() {
        return this.id;
    }

    public String getProductId() {
        return this.productId;
    }

    public String getBuyerUsername() {
        return this.buyerUsername;
    }

    public BigDecimal getAmount() {
        return this.amount;
    }

    public String getMessage() {
        return this.message;
    }

    public LocalDateTime getCreatedAt() {
        return this.createdAt;
    }
}
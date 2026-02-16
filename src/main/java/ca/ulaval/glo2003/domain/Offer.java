package ca.ulaval.glo2003.domain;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.UUID;

public class Offer {
    private final String id;
    private final String productId;
    private final String buyerUsername;
    private final BigDecimal amount;
    private final String message;
    private final LocalDateTime createdAt;

    public Offer(String productId, String buyerUsername, BigDecimal amount, String message) {
        this.id = UUID.randomUUID().toString();
        this.productId = productId;
        this.buyerUsername = buyerUsername;
        this.amount = amount;
        this.message = message;
        this.createdAt = LocalDateTime.now();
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
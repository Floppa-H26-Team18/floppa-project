package ca.ulaval.glo2003.dto;
import java.math.BigDecimal;
import java.time.LocalDateTime;

public class OfferDto {
    private  String id;
    private  String productId;
    private  String buyerUsername;
    private  double amount;
    private  String message;
    private  LocalDateTime createdAt;

    public OfferDto(){

    }

    public OfferDto(String id, String productId, String buyerUsername,
                    double amount, String message, LocalDateTime createdAt) {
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

    public double getAmount() {
        return this.amount;
    }

    public String getMessage() {
        return this.message;
    }

    public LocalDateTime getCreatedAt() {
        return this.createdAt;
    }

    public void setBuyerUsername(String buyerUsername) {
        this.buyerUsername = buyerUsername;
    }

    public void setAmount(double amount) {
        this.amount = amount;
    }

    public void setMessage(String message) {
        this.message = message;
    }


}
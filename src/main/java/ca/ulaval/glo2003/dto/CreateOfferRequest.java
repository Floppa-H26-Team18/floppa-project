package ca.ulaval.glo2003.dto;

import java.math.BigDecimal;

public class CreateOfferRequest {
    private BigDecimal amount;
    private String message;

    public CreateOfferRequest() {
    }

    public CreateOfferRequest(BigDecimal amount, String message) {
        this.amount = amount;
        this.message = message;
    }

    public BigDecimal getAmount() {
        return this.amount;
    }

    public void setAmount(BigDecimal amount) {
        this.amount = amount;
    }

    public String getMessage() {
        return this.message;
    }

    public void setMessage(String message) {
        this.message = message;
    }
}
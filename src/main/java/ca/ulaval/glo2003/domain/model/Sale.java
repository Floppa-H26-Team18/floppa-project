package ca.ulaval.glo2003.domain.model;

import java.time.LocalDate;
import java.util.UUID;

public class Sale {
    private String id;
    private String productId;
    private Double price;
    private LocalDate date;
    private String sellerId;

    public Sale(String productId, Double price, LocalDate date, String sellerId) {
        this.id = UUID.randomUUID().toString();
        this.productId = productId;
        this.price = price;
        this.date = date;
        this.sellerId = sellerId;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getId() { return id; }
    public String getProductId() { return productId; }
    public Double getPrice() { return price; }
    public LocalDate getDate() { return date; }
    public String getSellerId() { return sellerId; }
}

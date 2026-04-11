package ca.ulaval.glo2003.infrastructure.persistence.mongodb.document;

import java.time.LocalDate;

import dev.morphia.annotations.Entity;
import dev.morphia.annotations.Id;

@Entity("sales")
public class SaleDocument {
    @Id
    public String id;
    public String productId;
    public double price;
    public LocalDate date;
    public String sellerId;

    public SaleDocument() {}
}
package ca.ulaval.glo2003.infrastructure.persistence.mongodb.document;

import dev.morphia.annotations.Entity;
import dev.morphia.annotations.Id;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Entity("sellers")
public class SellerDocument {
    @Id
    public String id;
    public String name;
    public LocalDate birthdate;
    public String email;
    public String phoneNumber;
    public String bio;
    public LocalDateTime createdAt;
    public List<ProductDocument> products = new ArrayList<>();

    public SellerDocument() {}
}
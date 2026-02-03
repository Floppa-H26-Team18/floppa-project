package ca.ulaval.glo2003.mappers;

import ca.ulaval.glo2003.domain.Seller;
import ca.ulaval.glo2003.dto.SellerDto;

public final class SellerMapper {

    public static Seller toDomain(SellerDto dto) {
        Seller seller = new Seller();
        seller.setName(dto.getName());
        seller.setBirthdate(dto.getBirthdate());
        seller.setEmail(dto.getEmail());
        seller.setPhoneNumber(dto.getPhoneNumber());
        seller.setBio(dto.getBio());
        return seller;
    }

    // Transforme Seller → SellerDto (pour GET)
    public static SellerDto toDto(Seller seller) {
        SellerDto dto = new SellerDto();
        dto.setName(seller.getName());
        dto.setBirthdate(seller.getBirthdate());
        dto.setEmail(seller.getEmail());
        dto.setPhoneNumber(seller.getPhoneNumber());
        dto.setBio(seller.getBio());
        dto.setProduct(
                seller.getProducts()
                        .stream()
                        .map(ProductMapper::toDto)
                        .toList()
        );


        return dto;
    }
}

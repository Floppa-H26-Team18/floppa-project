package ca.ulaval.glo2003.infrastructure.mapper;

import ca.ulaval.glo2003.domain.model.Seller;
import ca.ulaval.glo2003.api.dto.SellerDto;

public final class SellerMapper {

  public static Seller toDomain(SellerDto dto) {
    Seller seller = new Seller();
    seller.setName(dto.name());
    seller.setBirthdate(dto.birthdate());
    seller.setEmail(dto.email());
    seller.setPhoneNumber(dto.phoneNumber());
    seller.setBio(dto.bio());
    return seller;
  }

  public static SellerDto toDto(Seller seller) {
    SellerDto dto =
        new SellerDto(
            seller.getId(),
            seller.getName(),
            seller.getEmail(),
            seller.getBio(),
            seller.getPhoneNumber(),
            seller.getBirthdate(),
            seller.getProducts().stream().map(ProductMapper::toDto).toList(),
            seller.getCreatedAt());

    return dto;
  }
}

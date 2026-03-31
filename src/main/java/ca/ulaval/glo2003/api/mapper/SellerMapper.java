package ca.ulaval.glo2003.api.mapper;

import java.util.List;
import java.util.stream.Collectors;

import ca.ulaval.glo2003.api.dto.ProductDto;
import ca.ulaval.glo2003.api.dto.SellerDto;
import ca.ulaval.glo2003.domain.model.Seller;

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

    List<ProductDto> productDtos =
        seller.getProducts().stream()
            .map(product -> ProductMapper.toDto(product, seller)) // ← ICI : avec seller
            .collect(Collectors.toList());
    SellerDto dto =
        new SellerDto(
            seller.getId(),
            seller.getName(),
            seller.getEmail(),
            seller.getBio(),
            seller.getPhoneNumber(),
            seller.getBirthdate(),
            productDtos,
            seller.getCreatedAt());

    return dto;
  }
}

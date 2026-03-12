package ca.ulaval.glo2003.mappers;

import ca.ulaval.glo2003.domain.Seller;
import ca.ulaval.glo2003.dto.SellerDto;
import ca.ulaval.glo2003.dto.ProductDto;
import ca.ulaval.glo2003.dto.OfferStatisticsDto;
import ca.ulaval.glo2003.dto.SelectedOfferDto;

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

  public static SellerDto toDto(Seller seller) {
    SellerDto dto = new SellerDto();
    dto.setId(seller.getId());
    dto.setCreatedAt(seller.getCreatedAt());
    dto.setName(seller.getName());
    dto.setBirthdate(seller.getBirthdate());
    dto.setEmail(seller.getEmail());
    dto.setPhoneNumber(seller.getPhoneNumber());
    dto.setBio(seller.getBio());
    dto.setProduct(
            seller.getProducts().stream()
                    .map(product -> {
                      ProductDto productDto = ProductMapper.toDto(product);

                      if (product.getSelectedOffer() != null) {
                        productDto.setSelectedOffer(
                                new SelectedOfferDto(
                                        product.getSelectedOffer().getBuyerUsername(),
                                        product.getSelectedOffer().getAmount()
                                )
                        );
                      }

                      return productDto;
                    })
                    .toList());
    return dto;
  }
}

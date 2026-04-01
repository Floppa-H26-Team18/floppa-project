package ca.ulaval.glo2003.api.mapper;

import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.stream.Collectors;

import ca.ulaval.glo2003.api.dto.*;
import ca.ulaval.glo2003.domain.model.Offer;
import ca.ulaval.glo2003.domain.model.Product;
import ca.ulaval.glo2003.domain.model.Seller;

public final class ProductMapper {

    private static final DateTimeFormatter ISO_FORMATTER = DateTimeFormatter.ISO_DATE_TIME;

    private ProductMapper() {
    }

    public static ProductDto toResponseDto(Product product, Seller seller, OfferStatDto offerStats) {
        String createdAtISO = product.getCreatedAt().format(ISO_FORMATTER);
        String categoryLower = product.getCategory().name().toLowerCase();

        SellerIdNameDto sellerDto = new SellerIdNameDto(seller.getId(), seller.getName());
        String saleStatusLower = product.getSaleStatus().name().toLowerCase();

        SelectedOfferDto selectedOfferDto = null;
        if (product.getSelectedOffer() != null) {
            Offer selectedOffer = product.getSelectedOffer();
            selectedOfferDto =
                    new SelectedOfferDto(selectedOffer.getBuyerUsername(), selectedOffer.getAmount());
        }

        return new ProductDto(
                product.getId(),
                createdAtISO,
                product.getTitle(),
                product.getDescription(),
                product.getSuggestedPrice(),
                categoryLower,
                saleStatusLower,
                sellerDto,
                offerStats,
                selectedOfferDto);
    }

    public static ProductDto toDto(Product product) {
        ProductDto dto =
                new ProductDto(
                        product.getId(),
                        String.valueOf(product.getCreatedAt()),
                        product.getTitle(),
                        product.getDescription(),
                        product.getSuggestedPrice(),
                        product.getCategory().name().toLowerCase(),
                        null,
                        null,
                        new OffersStatDto(
                                product.getAverageOfferAmount(),
                                product.getMinAmount(),
                                product.getMaxAmount(),
                                product.getOffer().stream().map(OfferMapper::toDto).collect(Collectors.toList()),
                                product.getOffer().size()),
                        null);
        return dto;
    }


    public static ProductDto toDto(Product product, Seller seller) {
        OfferStatFullDto offers = null;
        if (product.getOffer() != null && !product.getOffer().isEmpty()) {
            offers =
                    new OfferStatFullDto(
                            product.getAverageOfferAmount(),
                            product.getMinAmount(),
                            product.getMaxAmount(),
                            product.getOffer().stream().map(OfferMapper::toDto).collect(Collectors.toList()),
                            product.getOffer().size());
        } else {
            offers = new OfferStatFullDto(
                    null,
                    null,
                    null,
                    new ArrayList<>(),
                    0
            );
        }

        SelectedOfferDto selectedOfferDto = null;
        if (product.isSold() && product.getSelectedOffer() != null) {
            selectedOfferDto =
                    new SelectedOfferDto(
                            product.getSelectedOffer().getBuyerUsername(),
                            product.getSelectedOffer().getAmount());
        }

        String saleStatus = product.getSaleStatus().name().toLowerCase();

        ProductDto dto =
                new ProductDto(
                        product.getId(),
                        product.getCreatedAt().format(ISO_FORMATTER),
                        product.getTitle(),
                        product.getDescription(),
                        product.getSuggestedPrice(),
                        product.getCategory().name().toLowerCase(),
                        saleStatus,
                        new SellerIdNameDto(seller.getId(), seller.getName()),
                        offers,
                        selectedOfferDto);
        return dto;
    }
    public static ProductDto toDto1(Product product, Seller seller) {
        OffersStatDto offers = null;
        if (product.getOffer() != null && !product.getOffer().isEmpty()) {
            offers =
                    new OffersStatDto(
                            product.getAverageOfferAmount(),
                            null,
                            null,
                            null,
                            product.getOffer().size());
        } else {
            offers = new OffersStatDto(
                    null,
                    null,
                    null,
                    null,
                    0
            );
        }

        SelectedOfferDto selectedOfferDto = null;
        if (product.isSold() && product.getSelectedOffer() != null) {
            selectedOfferDto =
                    new SelectedOfferDto(
                            product.getSelectedOffer().getBuyerUsername(),
                            product.getSelectedOffer().getAmount());
        }

        String saleStatus = product.getSaleStatus().name().toLowerCase();

        ProductDto dto =
                new ProductDto(
                        product.getId(),
                        product.getCreatedAt().format(ISO_FORMATTER),
                        product.getTitle(),
                        product.getDescription(),
                        product.getSuggestedPrice(),
                        product.getCategory().name().toLowerCase(),
                        saleStatus,
                        new SellerIdNameDto(seller.getId(), seller.getName()),
                        offers,
                        selectedOfferDto);
        return dto;
    }
}

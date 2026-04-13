package ca.ulaval.glo2003.api;

import java.net.URI;

import ca.ulaval.glo2003.api.dto.SellerDto;
import ca.ulaval.glo2003.api.dto.ReviewerDto;
import ca.ulaval.glo2003.api.dto.ReviewersDto;
import ca.ulaval.glo2003.api.mapper.SellerMapper;
import ca.ulaval.glo2003.api.mapper.ReviewerMapper;
import ca.ulaval.glo2003.application.service.SellerService;
import ca.ulaval.glo2003.application.service.ReviewerService;
import ca.ulaval.glo2003.domain.model.Seller;
import ca.ulaval.glo2003.infrastructure.config.AppContext;

import jakarta.ws.rs.*;
import jakarta.ws.rs.core.Context;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import jakarta.ws.rs.core.UriInfo;

@Path("sellers")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class SellerResource {

  private final SellerService sellerService;
  private final ReviewerService reviewerService;

  public SellerResource(SellerService sellerService, ReviewerService reviewerService) {
    this.sellerService = sellerService;
    this.reviewerService = reviewerService;
  }

  public SellerResource() {
    this.sellerService = AppContext.getInstance().sellerService;
    this.reviewerService = AppContext.getInstance().reviewerService;
  }

  @POST
  public Response createSeller(SellerDto request, @Context UriInfo uriInfo) {
    Seller seller = SellerMapper.toDomain(request);
    String sellerId = sellerService.createSeller(seller);

    URI location = uriInfo.getAbsolutePathBuilder().path(sellerId).build();
    return Response.created(location).build();
  }

  @GET
  @Path("{idSeller}")
  public Response getSeller(@PathParam("idSeller") String idSeller) {
    Seller seller = sellerService.getSeller(idSeller);
    return Response.ok(SellerMapper.toDto(seller)).build();
  }

  @POST
  @Path("/{sellerId}/reviews")
  public Response createSellerReview(
          @PathParam("sellerId") String sellerId,
          @HeaderParam("X-Buyer-Username") String buyerUsername,
          ReviewerDto request) {

    return Response.ok(
            ReviewerMapper.toDto(
                    reviewerService.createSellerReviewer(
                            request.rating(),
                            request.comment(),
                            buyerUsername,
                            sellerId
                    )
            )
    ).build();
  }

  @GET
  @Path("/{sellerId}/reviews")
  public ReviewersDto getSellerReviews(@PathParam("sellerId") String sellerId) {
    return reviewerService.getSellerReviews(sellerId);
  }
}
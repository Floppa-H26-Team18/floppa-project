package ca.ulaval.glo2003.api;

import java.net.URI;

import ca.ulaval.glo2003.domain.Seller;import ca.ulaval.glo2003.dto.ErrorResponse;import ca.ulaval.glo2003.dto.SellerDto;
import ca.ulaval.glo2003.mappers.SellerMapper;import ca.ulaval.glo2003.repository.SellerRepository;import ca.ulaval.glo2003.service.SellerService;

import jakarta.ws.rs.*;
import jakarta.ws.rs.core.Context;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import jakarta.ws.rs.core.UriInfo;

@Path("sellers")
public class SellerResource {

  private final SellerRepository sellerRepository;
  private final SellerService sellerService;

  public SellerResource(SellerService sellerService) {
    this.sellerService = sellerService;
    this.sellerRepository = SellerRepository.getInstance();
  }

  public SellerResource() {
    this.sellerService = new SellerService();
    this.sellerRepository = SellerRepository.getInstance();
  }

  @POST
  @Consumes(MediaType.APPLICATION_JSON)
  public Response createSeller(SellerDto request, @Context UriInfo uriInfo) {
    String sellerId = sellerService.createSeller(request);

    URI location = uriInfo.getAbsolutePathBuilder().path(sellerId).build();

    return Response.created(location).build();
  }

  @GET
  @Path("{idSeller}")
  @Produces(MediaType.APPLICATION_JSON)
  public Response getSeller(@PathParam("idSeller") String idSeller) {
    if (idSeller == null || idSeller.isBlank()) {
      return Response.status(Response.Status.BAD_REQUEST)
              .entity(new ErrorResponse("MISSING_PARAMETER", "L'ID du vendeur est requis"))
              .build();
    }

    Seller seller = sellerRepository.findSellerById(idSeller);

    return seller != null
            ? Response.ok(SellerMapper.toDto(seller)).build()
            : Response.status(Response.Status.NOT_FOUND)
            .entity(
                    new ErrorResponse(
                            "NOT_FOUND", "Le vendeur avec l'ID '" + idSeller + "' n'existe pas"))
            .build();
  }
}

package ca.ulaval.glo2003.api;

import java.net.URI;

import ca.ulaval.glo2003.dto.SellerDto;
import ca.ulaval.glo2003.service.SellerService;

import jakarta.ws.rs.*;
import jakarta.ws.rs.core.Context;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import jakarta.ws.rs.core.UriInfo;

@Path("sellers")
public class SellerResource {

  private final SellerService sellerService;

  public SellerResource(SellerService sellerService) {
    this.sellerService = sellerService;
  }

  public SellerResource() {
    this.sellerService = new SellerService();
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
    SellerDto seller = sellerService.getSeller(idSeller);
    return Response.ok(seller).build();
  }
}

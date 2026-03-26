package ca.ulaval.glo2003.api;

import ca.ulaval.glo2003.api.dto.OfferDto;
import ca.ulaval.glo2003.application.service.OfferService;
import ca.ulaval.glo2003.infrastructure.config.AppContext;

import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;

@Path("/products/{productId}/offers")
@Consumes(MediaType.APPLICATION_JSON)
@Produces(MediaType.APPLICATION_JSON)
public class offerRessource {

  private final OfferService offerService;

  /*public offerRessource() {
    this.offerService = new OfferService();
  }*/
  public offerRessource() {
      this.offerService = AppContext.getInstance().offerService;
  }

  public offerRessource(OfferService offerService) {
      this.offerService = offerService;
  }

  @POST
  @Path("")
  public Response createOffer(
      @HeaderParam("X-Buyer-Username") String buyerUsername,
      @PathParam("productId") String productId,
      OfferDto request) {

    OfferDto response = offerService.createOffer(request, productId, buyerUsername);

    return Response.status(Response.Status.CREATED).entity(response).build();
  }
}

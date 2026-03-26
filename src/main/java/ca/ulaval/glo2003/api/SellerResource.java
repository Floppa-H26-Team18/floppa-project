package ca.ulaval.glo2003.api;

import java.net.URI;

import ca.ulaval.glo2003.domain.model.Seller;
import ca.ulaval.glo2003.api.dto.SellerDto;
import ca.ulaval.glo2003.infrastructure.mapper.SellerMapper;
import ca.ulaval.glo2003.application.service.SellerService;
import ca.ulaval.glo2003.infrastructure.config.AppContext;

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

    /*public SellerResource() {
        this.sellerService = new SellerService();
    }*/

    public SellerResource() {
        this.sellerService = AppContext.getInstance().sellerService;
    }

    @POST
    @Consumes(MediaType.APPLICATION_JSON)
    public Response createSeller(SellerDto request, @Context UriInfo uriInfo) {
        Seller seller = SellerMapper.toDomain(request);
        String sellerId = sellerService.createSeller(seller);

        URI location = uriInfo.getAbsolutePathBuilder().path(sellerId).build();
        return Response.created(location).build();
    }

    @GET
    @Path("{idSeller}")
    @Produces(MediaType.APPLICATION_JSON)
    public Response getSeller(@PathParam("idSeller") String idSeller) {
        Seller seller = sellerService.getSeller(idSeller);
        return Response.ok(SellerMapper.toDto(seller)).build();
    }
}
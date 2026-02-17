package ca.ulaval.glo2003.api;

import ca.ulaval.glo2003.domain.Seller;
import ca.ulaval.glo2003.dto.SellerDto;
import ca.ulaval.glo2003.mappers.SellerMapper;
import ca.ulaval.glo2003.repository.SellerRepository;

import jakarta.ws.rs.*;
import jakarta.ws.rs.core.Context;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import jakarta.ws.rs.core.UriInfo;

import java.net.URI;

@Path("sellers")
public class SellerResource {

    private final SellerRepository sellerRepository;

    public SellerResource() {
        this.sellerRepository = new SellerRepository();
    }

    @POST
    @Consumes(MediaType.APPLICATION_JSON)
    public Response createSeller(SellerDto request, @Context UriInfo uriInfo) {
        Seller seller = SellerMapper.toDomain(request);
        sellerRepository.save(seller);

        URI location = uriInfo.getAbsolutePathBuilder()
                .path(seller.getId())
                .build();

        return Response.created(location).build();
    }

    @GET
    @Path("{idSeller}")
    @Produces(MediaType.APPLICATION_JSON)
    public Response getSeller(@PathParam("idSeller") String idSeller) {
        Seller seller = sellerRepository.findSellerById(idSeller);
        return Response.ok(SellerMapper.toDto(seller)).build();
    }
}
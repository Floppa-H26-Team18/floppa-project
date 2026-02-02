package ca.ulaval.glo2003.api;

import ca.ulaval.glo2003.domain.Seller;
import ca.ulaval.glo2003.dto.ErrorResponse;
import ca.ulaval.glo2003.dto.SellerRequest;
import ca.ulaval.glo2003.exceptions.InvalidParameterException;
import ca.ulaval.glo2003.exceptions.MissingParameterException;
import ca.ulaval.glo2003.repository.SellerRepository;
import validator.SellerValidator;
import jakarta.ws.rs.Consumes;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.core.Context;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import jakarta.ws.rs.core.UriInfo;

import java.net.URI;

@Path("sellers")
public class SellerResource {

    private final SellerRepository sellerRepository;
    private final SellerValidator sellerValidator;

    public SellerResource() {
        this.sellerRepository = new SellerRepository();
        this.sellerValidator = new SellerValidator();
    }

    @POST
    @Consumes(MediaType.APPLICATION_JSON)
    public Response createSeller(SellerRequest request, @Context UriInfo uriInfo) {
        try {
            sellerValidator.validateSellerRequest(request);
        } catch (MissingParameterException e) {
            ErrorResponse error = new ErrorResponse("MISSING_PARAMETER", e.getMessage());
            return Response.status(Response.Status.BAD_REQUEST).entity(error).build();
        } catch (InvalidParameterException e) {
            ErrorResponse error = new ErrorResponse("INVALID_PARAMETER", e.getMessage());
            return Response.status(Response.Status.BAD_REQUEST).entity(error).build();
        }

        Seller seller = new Seller();
        seller.setName(request.getName());
        seller.setBirthdate(request.getBirthdate());
        seller.setEmail(request.getEmail());
        seller.setPhoneNumber(request.getPhoneNumber());
        seller.setBio(request.getBio());

        sellerRepository.save(seller);

        URI location = uriInfo.getAbsolutePathBuilder()
                .path(seller.getId())
                .build();

        return Response.created(location).build();
    }
}
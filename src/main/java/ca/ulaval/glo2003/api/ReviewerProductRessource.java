package ca.ulaval.glo2003.api;


import ca.ulaval.glo2003.api.dto.ReviewerDto;
import ca.ulaval.glo2003.api.mapper.ReviewerMapper;
import ca.ulaval.glo2003.application.service.ReviewerService;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;

@Path("/products")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class ReviewerProductRessource {
    private static final String BASE_URL_PRODUCTS = "http://localhost:8080/products/";

    private final ReviewerService reviewerService;


    public ReviewerProductRessource(ReviewerService reviewerService) {
        this.reviewerService = reviewerService;
    }


    @POST
    @Path("/{productId}/reviews")
    @Consumes(MediaType.APPLICATION_JSON)
    public Response createReviewer(
            @PathParam("productId") String productId,
            @HeaderParam("X-Buyer-Username") String buyerUsername,
            ReviewerDto request) {

        return Response.ok(ReviewerMapper.
                toDto(reviewerService.
                        createReviewer(request.rating(), request.comment(), buyerUsername, productId))).
                build();
    }
}

package ca.ulaval.glo2003.api;

import ca.ulaval.glo2003.api.dto.ReviewerDto;
import ca.ulaval.glo2003.api.mapper.ReviewerMapper;
import ca.ulaval.glo2003.application.service.ReviewerService;

import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import ca.ulaval.glo2003.api.dto.ReviewersDto;

@Path("/sellers")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class ReviewerSellerRessource {

    private final ReviewerService reviewerService;

    public ReviewerSellerRessource(ReviewerService reviewerService) {
        this.reviewerService = reviewerService;
    }

    @POST
    @Path("/{sellerId}/reviews")
    public Response createReviewer(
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
    public ReviewersDto getReviews(@PathParam("sellerId") String sellerId) {
        return reviewerService.getSellerReviews(sellerId);
    }

}
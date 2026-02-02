package ca.ulaval.glo2003.api;

import ca.ulaval.glo2003.exceptions.InvalidParameterException;
import ca.ulaval.glo2003.exceptions.MissingParameterException;
import ca.ulaval.glo2003.exceptions.ItemNotFoundException;
import ca.ulaval.glo2003.dto.ProductRequest;
import ca.ulaval.glo2003.dto.ErrorResponse;
import ca.ulaval.glo2003.service.ProductService;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;


@Path("/products")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class ProductResource {

    private final ProductService productService;
    private static final String B_URL = "http://localhost:8080/products/";

    public ProductResource() {
        this.productService = new ProductService();
    }

    @POST
    public Response creerProduit(
            @HeaderParam("X-Seller-Id") String sellerIdHeader,
            ProductRequest request) {

        try {
            String produitId = productService.createProduct(request, sellerIdHeader);

            String location = B_URL + produitId;

            return Response
                    .status(Response.Status.CREATED)
                    .header("Location", location)
                    .build();

        } catch (MissingParameterException e) {

            ErrorResponse error = new ErrorResponse("MISSING_PARAMETER", e.getMessage());
            return Response
                    .status(Response.Status.BAD_REQUEST)
                    .entity(error)
                    .build();

        } catch (InvalidParameterException e) {

            ErrorResponse error = new ErrorResponse("INVALID_PARAMETER", e.getMessage());
            return Response
                    .status(Response.Status.BAD_REQUEST)
                    .entity(error)
                    .build();

        } catch (ItemNotFoundException e) {

            ErrorResponse error = new ErrorResponse("NOT_FOUND", e.getMessage());
            return Response
                    .status(Response.Status.NOT_FOUND)
                    .entity(error)
                    .build();

        } catch (Exception e) {

            ErrorResponse erreur = new ErrorResponse("INTERNAL_ERROR", "Une erreur interne s'est produite");
            return Response
                    .status(Response.Status.INTERNAL_SERVER_ERROR)
                    .entity(erreur)
                    .build();
        }
    }
}
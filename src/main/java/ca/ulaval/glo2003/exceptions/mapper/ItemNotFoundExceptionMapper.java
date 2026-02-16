package ca.ulaval.glo2003.exceptions.mapper;

import ca.ulaval.glo2003.dto.ErrorResponse;
import ca.ulaval.glo2003.exceptions.ItemNotFoundException;
import jakarta.ws.rs.core.Response;
import jakarta.ws.rs.ext.ExceptionMapper;
import jakarta.ws.rs.ext.Provider;

@Provider
public class ItemNotFoundExceptionMapper implements ExceptionMapper<ItemNotFoundException>{
    @Override
    public Response toResponse( ItemNotFoundException exception) {
        ErrorResponse error = new ErrorResponse(
                "ITEM_NOT_FOUND",
                exception.getMessage()
        );

        return Response
                .status(Response.Status.BAD_REQUEST)
                .entity(error)
                .build();
    }
}
package ca.ulaval.glo2003.exceptions.mapper;

import ca.ulaval.glo2003.dto.ErrorResponse;
import ca.ulaval.glo2003.exceptions.InvalidParameterException;
import jakarta.ws.rs.core.Response;
import jakarta.ws.rs.ext.ExceptionMapper;
import jakarta.ws.rs.ext.Provider;

@Provider
public class InvalidParameterExceptionMapper implements ExceptionMapper<InvalidParameterException> {
    @Override
    public Response toResponse(InvalidParameterException exception) {
        ErrorResponse error = new ErrorResponse(
                "INVALID_PARAMETER",
                exception.getMessage()
        );

        return Response
                .status(Response.Status.BAD_REQUEST)
                .entity(error)
                .build();
    }
}
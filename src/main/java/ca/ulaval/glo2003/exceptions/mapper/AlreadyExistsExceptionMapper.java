package ca.ulaval.glo2003.exceptions.mapper;

import ca.ulaval.glo2003.dto.ErrorResponse;
import ca.ulaval.glo2003.exceptions.AlreadyExistsException;
import jakarta.ws.rs.core.Response;
import jakarta.ws.rs.ext.ExceptionMapper;
import jakarta.ws.rs.ext.Provider;

@Provider
public class AlreadyExistsExceptionMapper implements ExceptionMapper<AlreadyExistsException> {
    @Override
    public Response toResponse(AlreadyExistsException exception) {
        ErrorResponse error = new ErrorResponse(
                "ALREADY_EXISTS",
                exception.getMessage()
        );

        return Response
                .status(Response.Status.CONFLICT)
                .entity(error)
                .build();
    }
}

package ca.ulaval.glo2003.exceptions.mapper;

import ca.ulaval.glo2003.dto.ErrorResponse;
import ca.ulaval.glo2003.exceptions.NotPermittedException;
import jakarta.ws.rs.NotAllowedException;
import jakarta.ws.rs.core.Response;
import jakarta.ws.rs.ext.ExceptionMapper;
import jakarta.ws.rs.ext.Provider;

@Provider
public class NotPermittedExceptionMapper implements ExceptionMapper<NotPermittedException> {
    @Override
    public Response toResponse(NotPermittedException e) {
        return Response.status(409)
                .entity(new ErrorResponse("NOT_PERMITTED",e.getMessage()))
                .build();
    }
}

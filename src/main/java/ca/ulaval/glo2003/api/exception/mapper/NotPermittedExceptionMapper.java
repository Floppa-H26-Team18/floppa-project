package ca.ulaval.glo2003.api.exception.mapper;

import ca.ulaval.glo2003.api.dto.ErrorResponse;
import ca.ulaval.glo2003.domain.exception.NotPermittedException;

import jakarta.ws.rs.core.Response;
import jakarta.ws.rs.ext.ExceptionMapper;
import jakarta.ws.rs.ext.Provider;

@Provider
public class NotPermittedExceptionMapper implements ExceptionMapper<NotPermittedException> {
  @Override
  public Response toResponse(NotPermittedException e) {
    return Response.status(409).entity(new ErrorResponse("NOT_PERMITTED", e.getMessage())).build();
  }
}

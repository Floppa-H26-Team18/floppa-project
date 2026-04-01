package ca.ulaval.glo2003.api.exception.mapper;

import ca.ulaval.glo2003.api.dto.ErrorResponse;
import ca.ulaval.glo2003.domain.exception.MissingParameterException;

import jakarta.ws.rs.core.Response;
import jakarta.ws.rs.ext.ExceptionMapper;
import jakarta.ws.rs.ext.Provider;

@Provider
public class MissingParameterExceptionMapper implements ExceptionMapper<MissingParameterException> {
  @Override
  public Response toResponse(MissingParameterException exception) {
    ErrorResponse error = new ErrorResponse("MISSING_PARAMETER", exception.getMessage());

    return Response.status(Response.Status.BAD_REQUEST).entity(error).build();
  }
}

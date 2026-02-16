package ca.ulaval.glo2003.exceptions.mapper;

import ca.ulaval.glo2003.exceptions.MissingParameterException;
import ca.ulaval.glo2003.dto.ErrorResponse;
import jakarta.ws.rs.core.Response;
import jakarta.ws.rs.ext.ExceptionMapper;
import jakarta.ws.rs.ext.Provider;

@Provider
public class MissingParameterExceptionMapper implements ExceptionMapper<MissingParameterException> {
    @Override
    public Response toResponse(MissingParameterException exception) {
        ErrorResponse error = new ErrorResponse(
                "MISSING_PARAMETER",
                exception.getMessage()
        );

        return Response
                .status(Response.Status.BAD_REQUEST)
                .entity(error)
                .build();
    }
}
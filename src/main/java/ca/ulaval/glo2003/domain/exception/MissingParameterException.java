package ca.ulaval.glo2003.domain.exception;

public class MissingParameterException extends RuntimeException {

  public MissingParameterException(String message) {
    super(message);
  }
}

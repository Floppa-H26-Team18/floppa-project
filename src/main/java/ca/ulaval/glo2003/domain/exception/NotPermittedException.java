package ca.ulaval.glo2003.domain.exception;

public class NotPermittedException extends RuntimeException {
  public NotPermittedException(String message) {
    super(message);
  }
}

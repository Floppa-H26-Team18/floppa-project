package exception;

public class InvalidParameterException extends RuntimeException {

    public InvalidParameterException(String parameterName, String reason) {
        super("INVALID_PARAMETER" + parameterName + "': " + reason);
    }
}
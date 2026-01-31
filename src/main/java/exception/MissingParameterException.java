package exception;

public class MissingParameterException extends RuntimeException {

    public MissingParameterException(String parameterName) {
        super("MISSING_PARAMETER" + parameterName);
    }
}
package ca.ulaval.glo2003.dto;

public class ReponseError {
    private String error;
    private String description;

    public ReponseError(String error, String description) {
        this.error = error;
        this.description = description;
    }

    public String getError() {
        return error;
    }

    public String getDescription() {
        return description;
    }
}
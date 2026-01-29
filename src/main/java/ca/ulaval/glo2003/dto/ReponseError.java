package ca.ulaval.glo2003.dto;

public class ReponseError {
    private String error;
    private String description;

    public ResponseError (String error, String description) {
        this.error = error;
        this.description = description;
}
    // Getters et Setters
    public String getError() { return error; }
    public void setError(String error) { this.error = error; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
}
package ca.ulaval.glo2003.dto;

public class SelectedOfferDto {
  private String username;
  private double amount;

  public SelectedOfferDto() {}

  public SelectedOfferDto(String username, double amount) {
    this.username = username;
    this.amount = amount;
  }

  public String getUsername() {
    return username;
  }

  public void setUsername(String username) {
    this.username = username;
  }

  public double getAmount() {
    return amount;
  }

  public void setAmount(double amount) {
    this.amount = amount;
  }
}

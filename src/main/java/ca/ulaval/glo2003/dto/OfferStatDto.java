package ca.ulaval.glo2003.dto;

import java.util.ArrayList;
import java.util.List;

public class OfferStatDto {
  private double avgAmount;
  private double minAmount;
  private double maxAmount;

  private List<OfferDto> items = new ArrayList<>();

  public OfferStatDto() {}

  public OfferStatDto(
      double averageOfferAmount, double minAmount, double maxAmount, List<OfferDto> offers) {
    this.avgAmount = averageOfferAmount;
    this.minAmount = minAmount;
    this.maxAmount = maxAmount;
    this.items = offers;
  }

  public Double getAvgAmount() {
    return avgAmount;
  }

  public void setAvgAmount(Double avgAmount) {
    this.avgAmount = avgAmount;
  }

  public Double getMinAmount() {
    return minAmount;
  }

  public void setMinAmount(Double minAmount) {
    this.minAmount = minAmount;
  }

  public Double getMaxAmount() {
    return this.maxAmount;
  }

  public void setMaxAmount(Double maxAmount) {
    this.maxAmount = maxAmount;
  }

  public List<OfferDto> getItems() {
    return this.items;
  }

  public void setItems(List<OfferDto> items) {
    this.items = items;
  }
}

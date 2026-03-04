package ca.ulaval.glo2003.dto;

public class OfferStatisticsDto {
  private int count;
  private Double avgAmount;

  public OfferStatisticsDto() {}

  public OfferStatisticsDto(int count, Double avgAmount) {
    this.count = count;
    this.avgAmount = avgAmount;
  }

  public int getCount() {
    return count;
  }

  public void setCount(int count) {
    this.count = count;
  }

  public Double getAvgAmount() {
    return avgAmount;
  }

  public void setAvgAmount(Double avgAmount) {
    this.avgAmount = avgAmount;
  }
}

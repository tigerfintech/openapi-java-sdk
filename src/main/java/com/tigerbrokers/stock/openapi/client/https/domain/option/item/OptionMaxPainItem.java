package com.tigerbrokers.stock.openapi.client.https.domain.option.item;

import java.io.Serializable;
import java.util.List;

public class OptionMaxPainItem implements Serializable {

  private static final long serialVersionUID = 1L;

  private String symbol;
  private Long expiry;
  private Double stockPrice;
  private List<OptionAnalyticsExpiry> allExpiries;
  private String maxPainStrike;
  private List<Bar> bars;

  public String getSymbol() {
    return symbol;
  }

  public void setSymbol(String symbol) {
    this.symbol = symbol;
  }

  public Long getExpiry() {
    return expiry;
  }

  public void setExpiry(Long expiry) {
    this.expiry = expiry;
  }

  public Double getStockPrice() {
    return stockPrice;
  }

  public void setStockPrice(Double stockPrice) {
    this.stockPrice = stockPrice;
  }

  public List<OptionAnalyticsExpiry> getAllExpiries() {
    return allExpiries;
  }

  public void setAllExpiries(List<OptionAnalyticsExpiry> allExpiries) {
    this.allExpiries = allExpiries;
  }

  public String getMaxPainStrike() {
    return maxPainStrike;
  }

  public void setMaxPainStrike(String maxPainStrike) {
    this.maxPainStrike = maxPainStrike;
  }

  public List<Bar> getBars() {
    return bars;
  }

  public void setBars(List<Bar> bars) {
    this.bars = bars;
  }

  @Override
  public String toString() {
    return "OptionMaxPainItem{symbol=" + symbol
        + ", expiry=" + expiry
        + ", stockPrice=" + stockPrice
        + ", allExpiries=" + allExpiries
        + ", maxPainStrike=" + maxPainStrike
        + ", bars=" + bars
        + '}';
  }

  public static class Bar implements Serializable {

    private static final long serialVersionUID = 1L;

    private String strike;
    private Double callPayout;
    private Double putPayout;
    private Double totalPayout;

    public String getStrike() {
      return strike;
    }

    public void setStrike(String strike) {
      this.strike = strike;
    }

    public Double getCallPayout() {
      return callPayout;
    }

    public void setCallPayout(Double callPayout) {
      this.callPayout = callPayout;
    }

    public Double getPutPayout() {
      return putPayout;
    }

    public void setPutPayout(Double putPayout) {
      this.putPayout = putPayout;
    }

    public Double getTotalPayout() {
      return totalPayout;
    }

    public void setTotalPayout(Double totalPayout) {
      this.totalPayout = totalPayout;
    }

    @Override
    public String toString() {
      return "Bar{strike=" + strike
          + ", callPayout=" + callPayout
          + ", putPayout=" + putPayout
          + ", totalPayout=" + totalPayout
          + '}';
    }
  }
}

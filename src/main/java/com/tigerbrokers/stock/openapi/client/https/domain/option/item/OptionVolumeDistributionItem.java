package com.tigerbrokers.stock.openapi.client.https.domain.option.item;

import java.io.Serializable;
import java.util.List;

public class OptionVolumeDistributionItem implements Serializable {

  private static final long serialVersionUID = 1L;

  private String symbol;
  private Long expiry;
  private String periodTag;
  private Double stockPrice;
  private List<OptionAnalyticsExpiry> allExpiries;
  private List<List<Entry>> items;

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

  public String getPeriodTag() {
    return periodTag;
  }

  public void setPeriodTag(String periodTag) {
    this.periodTag = periodTag;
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

  public List<List<Entry>> getItems() {
    return items;
  }

  public void setItems(List<List<Entry>> items) {
    this.items = items;
  }

  @Override
  public String toString() {
    return "OptionVolumeDistributionItem{symbol=" + symbol
        + ", expiry=" + expiry
        + ", periodTag=" + periodTag
        + ", stockPrice=" + stockPrice
        + ", allExpiries=" + allExpiries
        + ", items=" + items
        + '}';
  }

  public static class Entry implements Serializable {

    private static final long serialVersionUID = 1L;

    private String strike;
    private String right;
    private Integer volume;
    private Integer openInt;

    public String getStrike() {
      return strike;
    }

    public void setStrike(String strike) {
      this.strike = strike;
    }

    public String getRight() {
      return right;
    }

    public void setRight(String right) {
      this.right = right;
    }

    public Integer getVolume() {
      return volume;
    }

    public void setVolume(Integer volume) {
      this.volume = volume;
    }

    public Integer getOpenInt() {
      return openInt;
    }

    public void setOpenInt(Integer openInt) {
      this.openInt = openInt;
    }

    @Override
    public String toString() {
      return "Entry{strike=" + strike
          + ", right=" + right
          + ", volume=" + volume
          + ", openInt=" + openInt
          + '}';
    }
  }
}

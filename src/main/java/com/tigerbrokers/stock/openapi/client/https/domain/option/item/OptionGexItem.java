package com.tigerbrokers.stock.openapi.client.https.domain.option.item;

import java.io.Serializable;
import java.util.List;

public class OptionGexItem implements Serializable {

  private static final long serialVersionUID = 1L;

  private String symbol;
  private List<OptionAnalyticsExpiry> allExpiries;
  private List<Aggregate> items;

  public String getSymbol() {
    return symbol;
  }

  public void setSymbol(String symbol) {
    this.symbol = symbol;
  }

  public List<OptionAnalyticsExpiry> getAllExpiries() {
    return allExpiries;
  }

  public void setAllExpiries(List<OptionAnalyticsExpiry> allExpiries) {
    this.allExpiries = allExpiries;
  }

  public List<Aggregate> getItems() {
    return items;
  }

  public void setItems(List<Aggregate> items) {
    this.items = items;
  }

  @Override
  public String toString() {
    return "OptionGexItem{symbol=" + symbol
        + ", allExpiries=" + allExpiries
        + ", items=" + items
        + '}';
  }

  public static class Aggregate implements Serializable {

    private static final long serialVersionUID = 1L;

    private List<OptionAnalyticsExpiry> selectExpiries;
    private Double stockPrice;
    private Double spotGex;
    private Double gammaFlip;
    private List<Bar> bars;
    private List<CurvePoint> curve;

    public List<OptionAnalyticsExpiry> getSelectExpiries() {
      return selectExpiries;
    }

    public void setSelectExpiries(List<OptionAnalyticsExpiry> selectExpiries) {
      this.selectExpiries = selectExpiries;
    }

    public Double getStockPrice() {
      return stockPrice;
    }

    public void setStockPrice(Double stockPrice) {
      this.stockPrice = stockPrice;
    }

    public Double getSpotGex() {
      return spotGex;
    }

    public void setSpotGex(Double spotGex) {
      this.spotGex = spotGex;
    }

    public Double getGammaFlip() {
      return gammaFlip;
    }

    public void setGammaFlip(Double gammaFlip) {
      this.gammaFlip = gammaFlip;
    }

    public List<Bar> getBars() {
      return bars;
    }

    public void setBars(List<Bar> bars) {
      this.bars = bars;
    }

    public List<CurvePoint> getCurve() {
      return curve;
    }

    public void setCurve(List<CurvePoint> curve) {
      this.curve = curve;
    }

    @Override
    public String toString() {
      return "Aggregate{selectExpiries=" + selectExpiries
          + ", stockPrice=" + stockPrice
          + ", spotGex=" + spotGex
          + ", gammaFlip=" + gammaFlip
          + ", bars=" + bars
          + ", curve=" + curve
          + '}';
    }
  }

  public static class Bar implements Serializable {

    private static final long serialVersionUID = 1L;

    private String strike;
    private Double callGex;
    private Double putGex;

    public String getStrike() {
      return strike;
    }

    public void setStrike(String strike) {
      this.strike = strike;
    }

    public Double getCallGex() {
      return callGex;
    }

    public void setCallGex(Double callGex) {
      this.callGex = callGex;
    }

    public Double getPutGex() {
      return putGex;
    }

    public void setPutGex(Double putGex) {
      this.putGex = putGex;
    }

    @Override
    public String toString() {
      return "Bar{strike=" + strike
          + ", callGex=" + callGex
          + ", putGex=" + putGex
          + '}';
    }
  }

  public static class CurvePoint implements Serializable {

    private static final long serialVersionUID = 1L;

    private String strike;
    private Double totalGex;

    public String getStrike() {
      return strike;
    }

    public void setStrike(String strike) {
      this.strike = strike;
    }

    public Double getTotalGex() {
      return totalGex;
    }

    public void setTotalGex(Double totalGex) {
      this.totalGex = totalGex;
    }

    @Override
    public String toString() {
      return "CurvePoint{strike=" + strike
          + ", totalGex=" + totalGex
          + '}';
    }
  }
}

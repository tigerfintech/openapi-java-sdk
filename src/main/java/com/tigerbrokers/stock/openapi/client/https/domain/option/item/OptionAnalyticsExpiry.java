package com.tigerbrokers.stock.openapi.client.https.domain.option.item;

import java.io.Serializable;

public class OptionAnalyticsExpiry implements Serializable {

  private static final long serialVersionUID = 1L;

  private String symbol;
  private Long expiry;
  private Boolean isMonth;
  private String periodTag;
  private Boolean isAdjustedOption;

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

  public Boolean getIsMonth() {
    return isMonth;
  }

  public void setIsMonth(Boolean isMonth) {
    this.isMonth = isMonth;
  }

  public String getPeriodTag() {
    return periodTag;
  }

  public void setPeriodTag(String periodTag) {
    this.periodTag = periodTag;
  }

  public Boolean getIsAdjustedOption() {
    return isAdjustedOption;
  }

  public void setIsAdjustedOption(Boolean isAdjustedOption) {
    this.isAdjustedOption = isAdjustedOption;
  }

  @Override
  public String toString() {
    return "OptionAnalyticsExpiry{symbol=" + symbol
        + ", expiry=" + expiry
        + ", isMonth=" + isMonth
        + ", periodTag=" + periodTag
        + ", isAdjustedOption=" + isAdjustedOption
        + '}';
  }
}

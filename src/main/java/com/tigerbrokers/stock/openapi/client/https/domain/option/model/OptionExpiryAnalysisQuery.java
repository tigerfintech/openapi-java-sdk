package com.tigerbrokers.stock.openapi.client.https.domain.option.model;

import com.alibaba.fastjson.annotation.JSONField;
import com.tigerbrokers.stock.openapi.client.struct.enums.OptionAnalysisPeriod;
import java.io.Serializable;

/** Volume distribution or Max Pain query for a symbol and optional expiration. */
public class OptionExpiryAnalysisQuery implements Serializable {

  private static final long serialVersionUID = 1L;

  private final String symbol;
  private String period;
  private Long expiry;
  @JSONField(name = "default_expiry_order")
  private Integer defaultExpiryOrder;
  @JSONField(name = "include_expiry_dates")
  private Boolean includeExpiryDates;
  private Boolean delay;

  public OptionExpiryAnalysisQuery(String symbol) {
    this.symbol = symbol;
  }

  public String getSymbol() {
    return symbol;
  }

  public String getPeriod() {
    return period;
  }

  public void setPeriod(OptionAnalysisPeriod period) {
    this.period = period == null ? null : period.getValue();
  }

  public Long getExpiry() {
    return expiry;
  }

  public void setExpiry(Long expiry) {
    this.expiry = expiry;
  }

  public Integer getDefaultExpiryOrder() {
    return defaultExpiryOrder;
  }

  public void setDefaultExpiryOrder(Integer defaultExpiryOrder) {
    this.defaultExpiryOrder = defaultExpiryOrder;
  }

  public Boolean getIncludeExpiryDates() {
    return includeExpiryDates;
  }

  public void setIncludeExpiryDates(Boolean includeExpiryDates) {
    this.includeExpiryDates = includeExpiryDates;
  }

  public Boolean getDelay() {
    return delay;
  }

  public void setDelay(Boolean delay) {
    this.delay = delay;
  }
}

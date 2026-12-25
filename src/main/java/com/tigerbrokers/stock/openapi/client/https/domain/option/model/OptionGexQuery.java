package com.tigerbrokers.stock.openapi.client.https.domain.option.model;

import com.alibaba.fastjson.annotation.JSONField;
import java.io.Serializable;
import java.util.List;

/** GEX query for a root symbol and optional selected expirations. */
public class OptionGexQuery implements Serializable {

  private static final long serialVersionUID = 1L;

  private final String symbol;
  @JSONField(name = "items")
  private List<Expiry> expiries;
  @JSONField(name = "include_expiry_dates")
  private Boolean includeExpiryDates;

  public OptionGexQuery(String symbol) {
    this.symbol = symbol;
  }

  public String getSymbol() {
    return symbol;
  }

  public List<Expiry> getExpiries() {
    return expiries;
  }

  public void setExpiries(List<Expiry> expiries) {
    this.expiries = expiries;
  }

  public Boolean getIncludeExpiryDates() {
    return includeExpiryDates;
  }

  public void setIncludeExpiryDates(Boolean includeExpiryDates) {
    this.includeExpiryDates = includeExpiryDates;
  }

  /** Option series symbol and expiration timestamp in milliseconds. */
  public static class Expiry implements Serializable {

    private static final long serialVersionUID = 1L;

    private final String symbol;
    private final long expiry;

    public Expiry(String symbol, long expiry) {
      this.symbol = symbol;
      this.expiry = expiry;
    }

    public String getSymbol() {
      return symbol;
    }

    public long getExpiry() {
      return expiry;
    }
  }
}

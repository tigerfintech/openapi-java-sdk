package com.tigerbrokers.stock.openapi.client.https.domain.trade.item;

import java.io.Serializable;

/** Condition details returned by the trading API. */
public class ConditionContractInfoItem implements Serializable {
  private static final long serialVersionUID = 1L;

  private String secType;
  private String symbol;
  private String expiry;
  private String strike;
  private String market;
  private String right;
  private String contractMajorDescription;
  private String contractExtraDescription;

  public String getSecType() {
    return secType;
  }

  public void setSecType(String secType) {
    this.secType = secType;
  }

  public String getSymbol() {
    return symbol;
  }

  public void setSymbol(String symbol) {
    this.symbol = symbol;
  }

  public String getExpiry() {
    return expiry;
  }

  public void setExpiry(String expiry) {
    this.expiry = expiry;
  }

  public String getStrike() {
    return strike;
  }

  public void setStrike(String strike) {
    this.strike = strike;
  }

  public String getMarket() {
    return market;
  }

  public void setMarket(String market) {
    this.market = market;
  }

  public String getRight() {
    return right;
  }

  public void setRight(String right) {
    this.right = right;
  }

  public String getContractMajorDescription() {
    return contractMajorDescription;
  }

  public void setContractMajorDescription(String contractMajorDescription) {
    this.contractMajorDescription = contractMajorDescription;
  }

  public String getContractExtraDescription() {
    return contractExtraDescription;
  }

  public void setContractExtraDescription(String contractExtraDescription) {
    this.contractExtraDescription = contractExtraDescription;
  }

  @Override
  public String toString() {
    return "ConditionContractInfoItem{" +
        "secType=" + secType +
        ", symbol=" + symbol +
        ", expiry=" + expiry +
        ", strike=" + strike +
        ", market=" + market +
        ", right=" + right +
        ", contractMajorDescription=" + contractMajorDescription +
        ", contractExtraDescription=" + contractExtraDescription +
        '}';
  }
}

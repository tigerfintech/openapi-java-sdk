package com.tigerbrokers.stock.openapi.client.https.domain.trade.item;

public class OrderTransactionsItem {

  private Long id;
  private Long accountId;
  private Long orderId;
  private String secType;
  private String symbol;
  private String currency;
  private String market;
  private String action;
  private Long filledQuantity;
  private Integer filledQuantityScale;
  private Double filledPrice;
  private Double filledAmount;
  private String transactedAt;
  private Long transactionTime;
  private String expiry;
  private String strike;
  private String right;

  public Long getId() {
    return id;
  }

  public void setId(Long id) {
    this.id = id;
  }

  public Long getAccountId() {
    return accountId;
  }

  public void setAccountId(Long accountId) {
    this.accountId = accountId;
  }

  public Long getOrderId() {
    return orderId;
  }

  public void setOrderId(Long orderId) {
    this.orderId = orderId;
  }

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

  public String getCurrency() {
    return currency;
  }

  public void setCurrency(String currency) {
    this.currency = currency;
  }

  public String getMarket() {
    return market;
  }

  public void setMarket(String market) {
    this.market = market;
  }

  public String getAction() {
    return action;
  }

  public void setAction(String action) {
    this.action = action;
  }

  public Long getFilledQuantity() {
    return filledQuantity;
  }

  public void setFilledQuantity(Long filledQuantity) {
    this.filledQuantity = filledQuantity;
  }

  public Integer getFilledQuantityScale() {
    return filledQuantityScale;
  }

  public void setFilledQuantityScale(Integer filledQuantityScale) {
    this.filledQuantityScale = filledQuantityScale;
  }

  public Double getFilledPrice() {
    return filledPrice;
  }

  public void setFilledPrice(Double filledPrice) {
    this.filledPrice = filledPrice;
  }

  public Double getFilledAmount() {
    return filledAmount;
  }

  public void setFilledAmount(Double filledAmount) {
    this.filledAmount = filledAmount;
  }

  public String getTransactedAt() {
    return transactedAt;
  }

  public void setTransactedAt(String transactedAt) {
    this.transactedAt = transactedAt;
  }

  public Long getTransactionTime() {
    return transactionTime;
  }

  public void setTransactionTime(Long transactionTime) {
    this.transactionTime = transactionTime;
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

  public String getRight() {
    return right;
  }

  public void setRight(String right) {
    this.right = right;
  }
}

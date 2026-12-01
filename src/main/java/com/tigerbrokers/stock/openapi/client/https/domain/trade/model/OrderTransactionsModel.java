package com.tigerbrokers.stock.openapi.client.https.domain.trade.model;

import com.alibaba.fastjson.annotation.JSONField;
import com.tigerbrokers.stock.openapi.client.https.domain.ApiModel;

public class OrderTransactionsModel extends ApiModel {

  private String account;
  @JSONField(name = "secret_key")
  private String secretKey;
  @JSONField(name = "order_id")
  private Long orderId;
  private String symbol;
  @JSONField(name = "sec_type")
  private String secType;
  private String expiry;
  private Double strike;
  private String right;
  @JSONField(name = "since_date")
  private String sinceDate;
  @JSONField(name = "to_date")
  private String toDate;
  private Integer limit;
  @JSONField(name = "page_token")
  private String pageToken;
  /** @deprecated server no longer filters order_transactions by timestamp bounds; use sinceDate/toDate */
  @Deprecated
  @JSONField(name = "start_date")
  private Long startDate;
  /** @deprecated server no longer filters order_transactions by timestamp bounds; use sinceDate/toDate */
  @Deprecated
  @JSONField(name = "end_date")
  private Long endDate;

  public OrderTransactionsModel() {
  }

  public OrderTransactionsModel(String account) {
    this.account = account;
  }

  @Override
  public String getAccount() {
    return account;
  }

  @Override
  public void setAccount(String account) {
    this.account = account;
  }

  public String getSecretKey() {
    return secretKey;
  }

  public void setSecretKey(String secretKey) {
    this.secretKey = secretKey;
  }

  public Long getOrderId() {
    return orderId;
  }

  public void setOrderId(Long orderId) {
    this.orderId = orderId;
  }

  public String getSymbol() {
    return symbol;
  }

  public void setSymbol(String symbol) {
    this.symbol = symbol;
  }

  public String getSecType() {
    return secType;
  }

  public void setSecType(String secType) {
    this.secType = secType;
  }

  public String getExpiry() {
    return expiry;
  }

  public void setExpiry(String expiry) {
    this.expiry = expiry;
  }

  public Double getStrike() {
    return strike;
  }

  public void setStrike(Double strike) {
    this.strike = strike;
  }

  public String getRight() {
    return right;
  }

  public void setRight(String right) {
    this.right = right;
  }

  public String getSinceDate() {
    return sinceDate;
  }

  public void setSinceDate(String sinceDate) {
    this.sinceDate = sinceDate;
  }

  public String getToDate() {
    return toDate;
  }

  public void setToDate(String toDate) {
    this.toDate = toDate;
  }

  public Integer getLimit() {
    return limit;
  }

  public void setLimit(Integer limit) {
    this.limit = limit;
  }

  public String getPageToken() {
    return pageToken;
  }

  public void setPageToken(String pageToken) {
    this.pageToken = pageToken;
  }

  /** @deprecated server no longer filters order_transactions by timestamp bounds; use sinceDate/toDate */
  @Deprecated
  public Long getStartDate() {
    return startDate;
  }

  /** @deprecated server no longer filters order_transactions by timestamp bounds; use sinceDate/toDate */
  @Deprecated
  public void setStartDate(Long startDate) {
    this.startDate = startDate;
  }

  /** @deprecated server no longer filters order_transactions by timestamp bounds; use sinceDate/toDate */
  @Deprecated
  public Long getEndDate() {
    return endDate;
  }

  /** @deprecated server no longer filters order_transactions by timestamp bounds; use sinceDate/toDate */
  @Deprecated
  public void setEndDate(Long endDate) {
    this.endDate = endDate;
  }
}

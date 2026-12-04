package com.tigerbrokers.stock.openapi.client.https.domain.quote.item;

import java.io.Serializable;

public class OvernightTrading implements Serializable {

  private Double latestPrice;

  private Double preClose;

  private Long volume;

  private Double amount;

  private Double change;

  private Double changeRate;

  private Double amplitude;

  private Long timestamp;

  private Integer tradingStatus;

  public Double getLatestPrice() {
    return latestPrice;
  }

  public void setLatestPrice(Double latestPrice) {
    this.latestPrice = latestPrice;
  }

  public Double getPreClose() {
    return preClose;
  }

  public void setPreClose(Double preClose) {
    this.preClose = preClose;
  }

  public Long getVolume() {
    return volume;
  }

  public void setVolume(Long volume) {
    this.volume = volume;
  }

  public Double getAmount() {
    return amount;
  }

  public void setAmount(Double amount) {
    this.amount = amount;
  }

  public Double getChange() {
    return change;
  }

  public void setChange(Double change) {
    this.change = change;
  }

  public Double getChangeRate() {
    return changeRate;
  }

  public void setChangeRate(Double changeRate) {
    this.changeRate = changeRate;
  }

  public Double getAmplitude() {
    return amplitude;
  }

  public void setAmplitude(Double amplitude) {
    this.amplitude = amplitude;
  }

  public Long getTimestamp() {
    return timestamp;
  }

  public void setTimestamp(Long timestamp) {
    this.timestamp = timestamp;
  }

  public Integer getTradingStatus() {
    return tradingStatus;
  }

  public void setTradingStatus(Integer tradingStatus) {
    this.tradingStatus = tradingStatus;
  }

  @Override
  public String toString() {
    return "OvernightTrading{" +
        "latestPrice=" + latestPrice +
        ", preClose=" + preClose +
        ", volume=" + volume +
        ", amount=" + amount +
        ", change=" + change +
        ", changeRate=" + changeRate +
        ", amplitude=" + amplitude +
        ", timestamp=" + timestamp +
        ", tradingStatus=" + tradingStatus +
        '}';
  }
}

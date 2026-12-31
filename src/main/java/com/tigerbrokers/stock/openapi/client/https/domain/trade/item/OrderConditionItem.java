package com.tigerbrokers.stock.openapi.client.https.domain.trade.item;

import java.io.Serializable;

/** Condition details returned by the trading API. */
public class OrderConditionItem implements Serializable {
  private static final long serialVersionUID = 1L;

  private Integer id;
  private String type;
  private String value;
  private String operator;
  private String conjunction;
  private Long contractId;
  private String tradingSessionType;
  private ConditionContractInfoItem contractInfo;

  public Integer getId() {
    return id;
  }

  public void setId(Integer id) {
    this.id = id;
  }

  public String getType() {
    return type;
  }

  public void setType(String type) {
    this.type = type;
  }

  public String getValue() {
    return value;
  }

  public void setValue(String value) {
    this.value = value;
  }

  public String getOperator() {
    return operator;
  }

  public void setOperator(String operator) {
    this.operator = operator;
  }

  public String getConjunction() {
    return conjunction;
  }

  public void setConjunction(String conjunction) {
    this.conjunction = conjunction;
  }

  public Long getContractId() {
    return contractId;
  }

  public void setContractId(Long contractId) {
    this.contractId = contractId;
  }

  public String getTradingSessionType() {
    return tradingSessionType;
  }

  public void setTradingSessionType(String tradingSessionType) {
    this.tradingSessionType = tradingSessionType;
  }

  public ConditionContractInfoItem getContractInfo() {
    return contractInfo;
  }

  public void setContractInfo(ConditionContractInfoItem contractInfo) {
    this.contractInfo = contractInfo;
  }

  @Override
  public String toString() {
    return "OrderConditionItem{" +
        "id=" + id +
        ", type=" + type +
        ", value=" + value +
        ", operator=" + operator +
        ", conjunction=" + conjunction +
        ", contractId=" + contractId +
        ", tradingSessionType=" + tradingSessionType +
        ", contractInfo=" + contractInfo +
        '}';
  }
}

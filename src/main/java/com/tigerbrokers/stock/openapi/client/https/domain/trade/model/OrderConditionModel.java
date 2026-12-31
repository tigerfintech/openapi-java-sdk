package com.tigerbrokers.stock.openapi.client.https.domain.trade.model;

import com.alibaba.fastjson.annotation.JSONField;
import com.tigerbrokers.stock.openapi.client.struct.enums.OrderConditionConjunction;
import com.tigerbrokers.stock.openapi.client.struct.enums.OrderConditionOperator;
import com.tigerbrokers.stock.openapi.client.struct.enums.OrderConditionType;
import com.tigerbrokers.stock.openapi.client.struct.enums.TradingSessionType;

/** Seven request fields for an explicitly supplied order condition. */
public class OrderConditionModel {
  @JSONField(name = "id")
  private Integer id;

  @JSONField(name = "type")
  private OrderConditionType type;

  @JSONField(name = "value")
  private String value;

  @JSONField(name = "operator")
  private OrderConditionOperator operator;

  @JSONField(name = "conjunction")
  private OrderConditionConjunction conjunction;

  @JSONField(name = "contract_id")
  private Long contractId;

  @JSONField(name = "trading_session_type")
  private TradingSessionType tradingSessionType;

  public Integer getId() {
    return id;
  }

  public void setId(Integer id) {
    this.id = id;
  }

  public OrderConditionType getType() {
    return type;
  }

  public void setType(OrderConditionType type) {
    this.type = type;
  }

  public String getValue() {
    return value;
  }

  public void setValue(String value) {
    this.value = value;
  }

  public OrderConditionOperator getOperator() {
    return operator;
  }

  public void setOperator(OrderConditionOperator operator) {
    this.operator = operator;
  }

  public OrderConditionConjunction getConjunction() {
    return conjunction;
  }

  public void setConjunction(OrderConditionConjunction conjunction) {
    this.conjunction = conjunction;
  }

  public Long getContractId() {
    return contractId;
  }

  public void setContractId(Long contractId) {
    this.contractId = contractId;
  }

  public TradingSessionType getTradingSessionType() {
    return tradingSessionType;
  }

  public void setTradingSessionType(TradingSessionType tradingSessionType) {
    this.tradingSessionType = tradingSessionType;
  }

  @Override
  public String toString() {
    return "OrderConditionModel{" +
        "id=" + id +
        ", type=" + type +
        ", value=" + value +
        ", operator=" + operator +
        ", conjunction=" + conjunction +
        ", contractId=" + contractId +
        ", tradingSessionType=" + tradingSessionType +
        '}';
  }
}

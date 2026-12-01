package com.tigerbrokers.stock.openapi.client.https.request.trade;

import com.tigerbrokers.stock.openapi.client.config.ClientConfig;
import com.tigerbrokers.stock.openapi.client.constant.TigerApiConstants;
import com.tigerbrokers.stock.openapi.client.https.domain.trade.model.OrderTransactionsModel;
import com.tigerbrokers.stock.openapi.client.https.request.TigerCommonRequest;
import com.tigerbrokers.stock.openapi.client.https.request.TigerRequest;
import com.tigerbrokers.stock.openapi.client.https.response.trade.OrderTransactionsResponse;
import com.tigerbrokers.stock.openapi.client.struct.enums.Language;
import com.tigerbrokers.stock.openapi.client.struct.enums.MethodName;
import com.tigerbrokers.stock.openapi.client.struct.enums.SecType;

public class OrderTransactionsRequest extends TigerCommonRequest implements
    TigerRequest<OrderTransactionsResponse> {

  private OrderTransactionsRequest() {
    setApiVersion(TigerApiConstants.DEFAULT_VERSION);
    setApiMethodName(MethodName.ORDER_TRANSACTIONS);
  }

  public static OrderTransactionsRequest buildRequest() {
    return buildRequest(ClientConfig.DEFAULT_CONFIG.defaultAccount);
  }

  public static OrderTransactionsRequest buildRequest(String account) {
    return buildRequest(account, ClientConfig.DEFAULT_CONFIG.secretKey);
  }

  public static OrderTransactionsRequest buildRequest(String account, String secretKey) {
    OrderTransactionsRequest request = new OrderTransactionsRequest();
    OrderTransactionsModel model = new OrderTransactionsModel();
    model.setAccount(account);
    model.setSecretKey(secretKey);
    request.setApiModel(model);
    return request;
  }

  public OrderTransactionsRequest account(String account) {
    getModel().setAccount(account);
    return this;
  }

  public OrderTransactionsRequest secretKey(String secretKey) {
    getModel().setSecretKey(secretKey);
    return this;
  }

  public OrderTransactionsRequest orderId(Long orderId) {
    getModel().setOrderId(orderId);
    return this;
  }

  public OrderTransactionsRequest symbol(String symbol) {
    getModel().setSymbol(symbol);
    return this;
  }

  public OrderTransactionsRequest secType(String secType) {
    getModel().setSecType(secType);
    return this;
  }

  public OrderTransactionsRequest secType(SecType secType) {
    getModel().setSecType(secType == null ? null : secType.name());
    return this;
  }

  public OrderTransactionsRequest expiry(String expiry) {
    getModel().setExpiry(expiry);
    return this;
  }

  public OrderTransactionsRequest strike(Double strike) {
    getModel().setStrike(strike);
    return this;
  }

  public OrderTransactionsRequest right(String right) {
    getModel().setRight(right);
    return this;
  }

  public OrderTransactionsRequest sinceDate(String sinceDate) {
    getModel().setSinceDate(sinceDate);
    return this;
  }

  public OrderTransactionsRequest toDate(String toDate) {
    getModel().setToDate(toDate);
    return this;
  }

  public OrderTransactionsRequest limit(Integer limit) {
    getModel().setLimit(limit);
    return this;
  }

  public OrderTransactionsRequest pageToken(String pageToken) {
    getModel().setPageToken(pageToken);
    return this;
  }

  public OrderTransactionsRequest lang(Language lang) {
    getModel().setLang(lang);
    return this;
  }

  /**
   * @deprecated server no longer filters order_transactions by timestamp bounds; use sinceDate/toDate instead
   */
  @Deprecated
  public OrderTransactionsRequest startDate(Long timestamp) {
    getModel().setStartDate(timestamp);
    return this;
  }

  /**
   * @deprecated server no longer filters order_transactions by timestamp bounds; use sinceDate/toDate instead
   */
  @Deprecated
  public OrderTransactionsRequest endDate(Long timestamp) {
    getModel().setEndDate(timestamp);
    return this;
  }

  @Override
  public Class<OrderTransactionsResponse> getResponseClass() {
    return OrderTransactionsResponse.class;
  }

  private OrderTransactionsModel getModel() {
    return (OrderTransactionsModel) getApiModel();
  }
}

package com.tigerbrokers.stock.openapi.client.https.response.trade;

import com.alibaba.fastjson.annotation.JSONField;
import com.tigerbrokers.stock.openapi.client.https.domain.trade.item.OrderTransactionsPageItem;
import com.tigerbrokers.stock.openapi.client.https.response.TigerResponse;

public class OrderTransactionsResponse extends TigerResponse {

  @JSONField(name = "data")
  private OrderTransactionsPageItem item;

  public OrderTransactionsPageItem getItem() {
    return item;
  }

  public void setItem(OrderTransactionsPageItem item) {
    this.item = item;
  }
}

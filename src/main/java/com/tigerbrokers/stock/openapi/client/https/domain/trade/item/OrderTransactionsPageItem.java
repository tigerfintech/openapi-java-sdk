package com.tigerbrokers.stock.openapi.client.https.domain.trade.item;

import java.util.List;

public class OrderTransactionsPageItem {

  private List<OrderTransactionsItem> items;
  private String nextPageToken;

  public List<OrderTransactionsItem> getItems() {
    return items;
  }

  public void setItems(List<OrderTransactionsItem> items) {
    this.items = items;
  }

  public String getNextPageToken() {
    return nextPageToken;
  }

  public void setNextPageToken(String nextPageToken) {
    this.nextPageToken = nextPageToken;
  }
}

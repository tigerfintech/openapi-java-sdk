package com.tigerbrokers.stock.openapi.client.https.response.option;

import com.alibaba.fastjson.annotation.JSONField;
import com.tigerbrokers.stock.openapi.client.https.domain.option.item.OptionGexItem;
import com.tigerbrokers.stock.openapi.client.https.response.TigerResponse;
import java.util.List;

public class OptionGexResponse extends TigerResponse {

  @JSONField(name = "data")
  private List<OptionGexItem> items;

  public List<OptionGexItem> getItems() {
    return items;
  }

  public void setItems(List<OptionGexItem> items) {
    this.items = items;
  }
}

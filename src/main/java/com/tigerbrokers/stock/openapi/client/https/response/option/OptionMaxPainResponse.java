package com.tigerbrokers.stock.openapi.client.https.response.option;

import com.alibaba.fastjson.annotation.JSONField;
import com.tigerbrokers.stock.openapi.client.https.domain.option.item.OptionMaxPainItem;
import com.tigerbrokers.stock.openapi.client.https.response.TigerResponse;
import java.util.List;

public class OptionMaxPainResponse extends TigerResponse {

  @JSONField(name = "data")
  private List<OptionMaxPainItem> items;

  public List<OptionMaxPainItem> getItems() {
    return items;
  }

  public void setItems(List<OptionMaxPainItem> items) {
    this.items = items;
  }
}

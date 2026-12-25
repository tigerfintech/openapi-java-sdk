package com.tigerbrokers.stock.openapi.client.https.response.option;

import com.alibaba.fastjson.annotation.JSONField;
import com.tigerbrokers.stock.openapi.client.https.domain.option.item.OptionVolumeDistributionItem;
import com.tigerbrokers.stock.openapi.client.https.response.TigerResponse;
import java.util.List;

public class OptionVolumeDistributionResponse extends TigerResponse {

  @JSONField(name = "data")
  private List<OptionVolumeDistributionItem> items;

  public List<OptionVolumeDistributionItem> getItems() {
    return items;
  }

  public void setItems(List<OptionVolumeDistributionItem> items) {
    this.items = items;
  }
}

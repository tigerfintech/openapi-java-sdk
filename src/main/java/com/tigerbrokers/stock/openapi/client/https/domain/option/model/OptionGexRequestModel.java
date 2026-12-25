package com.tigerbrokers.stock.openapi.client.https.domain.option.model;

import java.util.List;

public class OptionGexRequestModel extends OptionModel {

  private final List<OptionGexQuery> items;

  public OptionGexRequestModel(List<OptionGexQuery> items) {
    this.items = items;
  }

  public List<OptionGexQuery> getItems() {
    return items;
  }
}

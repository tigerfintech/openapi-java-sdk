package com.tigerbrokers.stock.openapi.client.https.domain.option.model;

import java.util.List;

public class OptionExpiryAnalysisRequestModel extends OptionModel {

  private final List<OptionExpiryAnalysisQuery> items;
  private Boolean delay;

  public OptionExpiryAnalysisRequestModel(List<OptionExpiryAnalysisQuery> items) {
    this.items = items;
  }

  public List<OptionExpiryAnalysisQuery> getItems() {
    return items;
  }

  public Boolean getDelay() {
    return delay;
  }

  public void setDelay(Boolean delay) {
    this.delay = delay;
  }
}

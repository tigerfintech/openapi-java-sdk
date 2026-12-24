package com.tigerbrokers.stock.openapi.client.https.request.option;

import com.tigerbrokers.stock.openapi.client.https.domain.option.model.OptionGexQuery;
import com.tigerbrokers.stock.openapi.client.https.domain.option.model.OptionGexRequestModel;
import com.tigerbrokers.stock.openapi.client.https.request.TigerCommonRequest;
import com.tigerbrokers.stock.openapi.client.https.request.TigerRequest;
import com.tigerbrokers.stock.openapi.client.https.response.option.OptionGexResponse;
import com.tigerbrokers.stock.openapi.client.struct.enums.Market;
import com.tigerbrokers.stock.openapi.client.struct.enums.MethodName;
import java.util.List;

public class OptionGexRequest extends TigerCommonRequest implements TigerRequest<OptionGexResponse> {

  private OptionGexRequest() {
    setApiMethodName(MethodName.OPTION_GEX);
  }

  public static OptionGexRequest newRequest(List<OptionGexQuery> items) {
    OptionGexRequest request = new OptionGexRequest();
    request.setApiModel(new OptionGexRequestModel(items));
    return request;
  }

  public OptionGexRequest withMarket(Market market) {
    ((OptionGexRequestModel) getApiModel()).setMarket(market);
    return this;
  }

  @Override
  public Class<OptionGexResponse> getResponseClass() {
    return OptionGexResponse.class;
  }
}

package com.tigerbrokers.stock.openapi.client.https.request.option;

import com.tigerbrokers.stock.openapi.client.https.domain.option.model.OptionExpiryAnalysisQuery;
import com.tigerbrokers.stock.openapi.client.https.domain.option.model.OptionExpiryAnalysisRequestModel;
import com.tigerbrokers.stock.openapi.client.https.request.TigerCommonRequest;
import com.tigerbrokers.stock.openapi.client.https.request.TigerRequest;
import com.tigerbrokers.stock.openapi.client.https.response.option.OptionMaxPainResponse;
import com.tigerbrokers.stock.openapi.client.struct.enums.Market;
import com.tigerbrokers.stock.openapi.client.struct.enums.MethodName;
import java.util.List;

public class OptionMaxPainRequest extends TigerCommonRequest implements TigerRequest<OptionMaxPainResponse> {

  private OptionMaxPainRequest() {
    setApiMethodName(MethodName.OPTION_MAX_PAIN);
  }

  public static OptionMaxPainRequest newRequest(List<OptionExpiryAnalysisQuery> items) {
    OptionMaxPainRequest request = new OptionMaxPainRequest();
    request.setApiModel(new OptionExpiryAnalysisRequestModel(items));
    return request;
  }

  public OptionMaxPainRequest withMarket(Market market) {
    ((OptionExpiryAnalysisRequestModel) getApiModel()).setMarket(market);
    return this;
  }

  public OptionMaxPainRequest withDelay(Boolean delay) {
    ((OptionExpiryAnalysisRequestModel) getApiModel()).setDelay(delay);
    return this;
  }

  @Override
  public Class<OptionMaxPainResponse> getResponseClass() {
    return OptionMaxPainResponse.class;
  }
}

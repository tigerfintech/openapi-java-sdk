package com.tigerbrokers.stock.openapi.client.https.request.option;

import com.tigerbrokers.stock.openapi.client.https.domain.option.model.OptionExpiryAnalysisQuery;
import com.tigerbrokers.stock.openapi.client.https.domain.option.model.OptionExpiryAnalysisRequestModel;
import com.tigerbrokers.stock.openapi.client.https.request.TigerCommonRequest;
import com.tigerbrokers.stock.openapi.client.https.request.TigerRequest;
import com.tigerbrokers.stock.openapi.client.https.response.option.OptionVolumeDistributionResponse;
import com.tigerbrokers.stock.openapi.client.struct.enums.Market;
import com.tigerbrokers.stock.openapi.client.struct.enums.MethodName;
import java.util.List;

public class OptionVolumeDistributionRequest extends TigerCommonRequest implements TigerRequest<OptionVolumeDistributionResponse> {

  private OptionVolumeDistributionRequest() {
    setApiMethodName(MethodName.OPTION_VOLUME_DISTRIBUTION);
  }

  public static OptionVolumeDistributionRequest newRequest(List<OptionExpiryAnalysisQuery> items) {
    OptionVolumeDistributionRequest request = new OptionVolumeDistributionRequest();
    request.setApiModel(new OptionExpiryAnalysisRequestModel(items));
    return request;
  }

  public OptionVolumeDistributionRequest withMarket(Market market) {
    ((OptionExpiryAnalysisRequestModel) getApiModel()).setMarket(market);
    return this;
  }

  public OptionVolumeDistributionRequest withDelay(Boolean delay) {
    ((OptionExpiryAnalysisRequestModel) getApiModel()).setDelay(delay);
    return this;
  }

  @Override
  public Class<OptionVolumeDistributionResponse> getResponseClass() {
    return OptionVolumeDistributionResponse.class;
  }
}

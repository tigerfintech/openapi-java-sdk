package com.tigerbrokers.stock.openapi.client.examples;

import com.tigerbrokers.stock.openapi.client.config.ClientConfig;
import com.tigerbrokers.stock.openapi.client.https.client.TigerHttpClient;
import com.tigerbrokers.stock.openapi.client.https.domain.option.model.OptionExpiryAnalysisQuery;
import com.tigerbrokers.stock.openapi.client.https.domain.option.model.OptionGexQuery;
import com.tigerbrokers.stock.openapi.client.https.request.option.OptionGexRequest;
import com.tigerbrokers.stock.openapi.client.https.request.option.OptionMaxPainRequest;
import com.tigerbrokers.stock.openapi.client.https.request.option.OptionVolumeDistributionRequest;
import com.tigerbrokers.stock.openapi.client.https.response.TigerResponse;
import com.tigerbrokers.stock.openapi.client.https.response.option.OptionGexResponse;
import com.tigerbrokers.stock.openapi.client.https.response.option.OptionMaxPainResponse;
import com.tigerbrokers.stock.openapi.client.https.response.option.OptionVolumeDistributionResponse;
import java.util.Collections;
import java.util.List;

/** Run with a directory containing tiger_openapi_config.properties. */
public class OptionAnalyticsExample {

  public static void main(String[] args) {
    if (args.length != 1) {
      throw new IllegalArgumentException("Usage: OptionAnalyticsExample <config-directory>");
    }
    ClientConfig config = new ClientConfig();
    config.configFilePath = args[0];
    TigerHttpClient client = TigerHttpClient.getInstance().clientConfig(config);
    try {
      OptionGexQuery gexQuery = new OptionGexQuery("AAPL");
      gexQuery.setIncludeExpiryDates(true);
      OptionGexResponse gex = client.execute(OptionGexRequest.newRequest(Collections.singletonList(gexQuery)));
      checkSuccess(gex);
      System.out.println(gex.getItems());

      OptionExpiryAnalysisQuery query = new OptionExpiryAnalysisQuery("AAPL");
      query.setDefaultExpiryOrder(1);
      query.setIncludeExpiryDates(true);
      List<OptionExpiryAnalysisQuery> items = Collections.singletonList(query);

      OptionVolumeDistributionResponse distribution = client.execute(OptionVolumeDistributionRequest.newRequest(items));
      checkSuccess(distribution);
      System.out.println(distribution.getItems());

      OptionMaxPainResponse maxPain = client.execute(OptionMaxPainRequest.newRequest(items));
      checkSuccess(maxPain);
      System.out.println(maxPain.getItems());
    } finally {
      client.destroy();
    }
  }

  private static void checkSuccess(TigerResponse response) {
    if (!response.isSuccess()) {
      throw new IllegalStateException(response.getCode() + ": " + response.getMessage());
    }
  }
}

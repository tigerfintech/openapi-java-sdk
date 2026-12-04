package com.tigerbrokers.stock.openapi.client.https.request.quote;

import com.tigerbrokers.stock.openapi.client.config.ClientConfig;
import com.tigerbrokers.stock.openapi.client.https.domain.quote.model.QuoteSymbolModel;
import com.tigerbrokers.stock.openapi.client.https.request.TigerCommonRequest;
import com.tigerbrokers.stock.openapi.client.https.request.TigerRequest;
import com.tigerbrokers.stock.openapi.client.https.response.quote.QuoteRealTimeQuoteResponse;
import com.tigerbrokers.stock.openapi.client.struct.enums.Language;
import com.tigerbrokers.stock.openapi.client.struct.enums.MethodName;
import com.tigerbrokers.stock.openapi.client.struct.enums.SecType;
import java.util.List;

/**
 * Description:
 * Created by lijiawen on 2018/12/25.
 */
public class QuoteRealTimeQuoteRequest extends TigerCommonRequest implements TigerRequest<QuoteRealTimeQuoteResponse> {

  public QuoteRealTimeQuoteRequest() {
    setApiVersion(V2_0);
    setApiMethodName(MethodName.QUOTE_REAL_TIME);
  }

  public static QuoteRealTimeQuoteRequest newRequest(List<String> symbols) {
    return newRequest(symbols, false);
  }

  public static QuoteRealTimeQuoteRequest newCcRequest(List<String> symbols) {
    return newRequest(symbols, false).withSecType(SecType.CC);
  }

  public static QuoteRealTimeQuoteRequest newRequest(List<String> symbols, boolean includeHourTrading) {
    return newRequest(symbols, includeHourTrading, ClientConfig.DEFAULT_CONFIG.getDefaultLanguage());
  }

  public static QuoteRealTimeQuoteRequest newRequest(List<String> symbols, boolean includeHourTrading, Language lang) {
    QuoteRealTimeQuoteRequest request = new QuoteRealTimeQuoteRequest();
    QuoteSymbolModel model = new QuoteSymbolModel(symbols, includeHourTrading, lang);
    request.setApiModel(model);
    return request;
  }

  public QuoteRealTimeQuoteRequest withIncludeOvernight(Boolean includeOvernight) {
    if (getApiModel() == null) {
      setApiModel(new QuoteSymbolModel());
    }
    ((QuoteSymbolModel) getApiModel()).setIncludeOvernight(includeOvernight);
    return this;
  }

  public QuoteRealTimeQuoteRequest withSecType(SecType secType) {
    if (secType != null) {
      ((QuoteSymbolModel)getApiModel()).setSecType(secType.name());
    }
    return this;
  }

  @Override
  public Class<QuoteRealTimeQuoteResponse> getResponseClass() {
    return QuoteRealTimeQuoteResponse.class;
  }
}

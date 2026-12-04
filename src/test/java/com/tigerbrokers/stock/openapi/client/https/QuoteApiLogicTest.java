package com.tigerbrokers.stock.openapi.client.https;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.fastjson.serializer.SerializerFeature;
import com.tigerbrokers.stock.openapi.client.https.client.TigerHttpClient;
import com.tigerbrokers.stock.openapi.client.https.domain.quote.item.OvernightTrading;
import com.tigerbrokers.stock.openapi.client.https.domain.quote.item.QuoteOvernight;
import com.tigerbrokers.stock.openapi.client.https.domain.quote.item.RealTimeQuoteItem;
import com.tigerbrokers.stock.openapi.client.https.request.quote.QuoteKlineRequest;
import com.tigerbrokers.stock.openapi.client.https.request.quote.QuoteMarketRequest;
import com.tigerbrokers.stock.openapi.client.https.request.quote.QuoteOvernightRequest;
import com.tigerbrokers.stock.openapi.client.https.request.quote.QuoteRealTimeQuoteRequest;
import com.tigerbrokers.stock.openapi.client.https.request.quote.QuoteStockTradeRequest;
import com.tigerbrokers.stock.openapi.client.https.request.quote.QuoteSymbolNameRequest;
import com.tigerbrokers.stock.openapi.client.https.request.quote.QuoteSymbolRequest;
import com.tigerbrokers.stock.openapi.client.https.response.quote.QuoteKlineResponse;
import com.tigerbrokers.stock.openapi.client.https.response.quote.QuoteMarketResponse;
import com.tigerbrokers.stock.openapi.client.https.response.quote.QuoteOvernightResponse;
import com.tigerbrokers.stock.openapi.client.https.response.quote.QuoteRealTimeQuoteResponse;
import com.tigerbrokers.stock.openapi.client.https.response.quote.QuoteStockTradeResponse;
import com.tigerbrokers.stock.openapi.client.https.response.quote.QuoteSymbolNameResponse;
import com.tigerbrokers.stock.openapi.client.https.response.quote.QuoteSymbolResponse;
import com.tigerbrokers.stock.openapi.client.struct.enums.KType;
import com.tigerbrokers.stock.openapi.client.struct.enums.Market;
import com.tigerbrokers.stock.openapi.client.testsupport.TestClientFactory;
import com.tigerbrokers.stock.openapi.client.testsupport.WireResponse;
import com.tigerbrokers.stock.openapi.client.util.HttpResult;
import com.tigerbrokers.stock.openapi.client.util.HttpUtils;
import java.util.Arrays;
import java.util.Collections;
import org.junit.AfterClass;
import org.junit.Assert;
import org.junit.BeforeClass;
import org.junit.Test;
import org.mockito.MockedStatic;
import org.mockito.Mockito;

import static org.mockito.ArgumentMatchers.*;

/** 行情接口逻辑覆盖测试。 */
public class QuoteApiLogicTest {

  private static MockedStatic<HttpUtils> httpUtilsMock;
  private static TigerHttpClient client;

  @BeforeClass
  public static void setUpClass() {
    httpUtilsMock = Mockito.mockStatic(HttpUtils.class);
    // HttpUtils.get 用于域名花园，返回空让它走 fallback
    httpUtilsMock.when(() -> HttpUtils.get(anyString(), nullable(String.class)))
        .thenReturn("{}");
    client = TestClientFactory.createOfflineClient();
  }

  @AfterClass
  public static void tearDownClass() {
    if (httpUtilsMock != null) {
      httpUtilsMock.close();
    }
  }

  private void mockResponse(Object data) {
    String wire = JSON.toJSONString(new WireResponse(0, "success", data));
    httpUtilsMock.when(() -> HttpUtils.postForResult(anyString(), anyString(), nullable(String.class), anyInt()))
        .thenReturn(new HttpResult(200, wire));
  }

  // ---------- 行情接口逐个覆盖 ----------

  @Test
  public void testRealTimeQuoteWithOvernightTrading() {
    String rawData = "[{\"symbol\":\"AAPL\",\"latestPrice\":150.0,"
        + "\"askPrice\":152.6,\"askSize\":20,\"bidPrice\":152.4,\"bidSize\":30,"
        + "\"hourTrading\":{\"tag\":\"after hours\",\"latestPrice\":151.0},"
        + "\"overnightTrading\":{\"symbol\":\"AAPL\",\"latestPrice\":152.5,"
        + "\"preClose\":150.0,\"volume\":1000,\"amount\":152500.5,"
        + "\"change\":2.5,\"changeRate\":0.0167,\"amplitude\":0.02,"
        + "\"timestamp\":1700000000000,\"tradingStatus\":0}}]";
    mockResponse(JSON.parse(rawData));

    QuoteRealTimeQuoteResponse response = client.execute(
        QuoteRealTimeQuoteRequest.newRequest(Collections.singletonList("AAPL"), true).withIncludeOvernight(true));
    Assert.assertEquals(0, response.getCode());
    Assert.assertEquals(1, response.getRealTimeQuoteItems().size());
    RealTimeQuoteItem quote = response.getRealTimeQuoteItems().get(0);
    Assert.assertEquals(150.0, quote.getLatestPrice(), 0.001);
    Assert.assertEquals(151.0, quote.getHourTrading().getLatestPrice(), 0.001);
    Assert.assertEquals(152.6, quote.getAskPrice(), 0.001);
    Assert.assertEquals(Long.valueOf(20), quote.getAskSize());
    Assert.assertEquals(152.4, quote.getBidPrice(), 0.001);
    Assert.assertEquals(Long.valueOf(30), quote.getBidSize());

    OvernightTrading overnight = quote.getOvernightTrading();
    Assert.assertNotNull(overnight);
    Assert.assertEquals("AAPL", quote.getSymbol());
    Assert.assertEquals(152.5, overnight.getLatestPrice(), 0.001);
    Assert.assertEquals(150.0, overnight.getPreClose(), 0.001);
    Assert.assertEquals(Long.valueOf(1000), overnight.getVolume());
    Assert.assertEquals(152500.5, overnight.getAmount(), 0.001);
    Assert.assertEquals(2.5, overnight.getChange(), 0.001);
    Assert.assertEquals(0.0167, overnight.getChangeRate(), 0.0001);
    Assert.assertEquals(0.02, overnight.getAmplitude(), 0.0001);
    Assert.assertEquals(Long.valueOf(1700000000000L), overnight.getTimestamp());
    Assert.assertEquals(Integer.valueOf(0), overnight.getTradingStatus());

    JSONObject serialized = JSON.parseObject(JSON.toJSONString(quote, SerializerFeature.WriteMapNullValue));
    JSONObject overnightSnapshot = serialized.getJSONObject("overnightTrading");
    for (String field : Arrays.asList("symbol", "askPrice", "askSize", "bidPrice", "bidSize")) {
      Assert.assertTrue(serialized.containsKey(field));
      Assert.assertFalse(overnightSnapshot.containsKey(field));
    }
  }

  @Test
  public void testQuoteOvernightStillIncludesBidAskFields() {
    String rawData = "[{\"symbol\":\"AAPL\",\"latestPrice\":152.5,"
        + "\"askPrice\":152.6,\"askSize\":20,\"bidPrice\":152.4,\"bidSize\":30}]";
    mockResponse(JSON.parse(rawData));

    QuoteOvernightResponse response = client.execute(
        QuoteOvernightRequest.newRequest(Collections.singletonList("AAPL")));
    Assert.assertEquals(0, response.getCode());
    QuoteOvernight quote = response.getData().get(0);
    Assert.assertEquals("AAPL", quote.getSymbol());
    Assert.assertEquals(152.5, quote.getLatestPrice(), 0.001);
    Assert.assertEquals(152.6, quote.getAskPrice(), 0.001);
    Assert.assertEquals(Long.valueOf(20), quote.getAskSize());
    Assert.assertEquals(152.4, quote.getBidPrice(), 0.001);
    Assert.assertEquals(Long.valueOf(30), quote.getBidSize());
  }

  @Test
  public void testRealTimeQuoteOvernightParameterSerialization() {
    QuoteRealTimeQuoteRequest request = QuoteRealTimeQuoteRequest.newRequest(Collections.singletonList("AAPL"), true);
    JSONObject defaultParams = JSON.parseObject(JSON.toJSONString(request.getApiModel()));
    Assert.assertFalse(defaultParams.containsKey("include_overnight"));
    Assert.assertTrue(defaultParams.getBooleanValue("include_hour_trading"));

    for (Boolean includeOvernight : Arrays.asList(true, false, null)) {
      Assert.assertSame(request, request.withIncludeOvernight(includeOvernight));
      JSONObject params = JSON.parseObject(JSON.toJSONString(request.getApiModel()));
      Assert.assertFalse(params.containsKey("includeOvernight"));
      Assert.assertEquals(includeOvernight, params.getBoolean("include_overnight"));
      Assert.assertEquals(includeOvernight != null, params.containsKey("include_overnight"));
      Assert.assertTrue(params.getBooleanValue("include_hour_trading"));
    }

    QuoteRealTimeQuoteRequest direct = new QuoteRealTimeQuoteRequest().withIncludeOvernight(true);
    JSONObject directParams = JSON.parseObject(JSON.toJSONString(direct.getApiModel()));
    Assert.assertTrue(directParams.getBooleanValue("include_overnight"));
  }

  @Test
  public void testRealTimeQuoteWithoutOvernightTrading() {
    for (String overnightField : Arrays.asList("", ",\"overnightTrading\":null")) {
      String rawData = "[{\"symbol\":\"AAPL\",\"latestPrice\":150.0,"
          + "\"hourTrading\":{\"tag\":\"after hours\",\"latestPrice\":151.0}"
          + overnightField + "}]";
      mockResponse(JSON.parse(rawData));

      QuoteRealTimeQuoteResponse response = client.execute(
          QuoteRealTimeQuoteRequest.newRequest(Collections.singletonList("AAPL"), true));
      Assert.assertEquals(0, response.getCode());
      RealTimeQuoteItem quote = response.getRealTimeQuoteItems().get(0);
      Assert.assertEquals("AAPL", quote.getSymbol());
      Assert.assertEquals(150.0, quote.getLatestPrice(), 0.001);
      Assert.assertEquals(151.0, quote.getHourTrading().getLatestPrice(), 0.001);
      Assert.assertNull(quote.getOvernightTrading());
    }
  }

  @Test
  public void testGetMarketState() {
    mockResponse(Arrays.asList(
        new MarketItem("US", "Trading", "TRADING", "09:30:00 EDT", "09:30:00 EDT")
    ));
    QuoteMarketRequest request = QuoteMarketRequest.newRequest(Market.US);
    QuoteMarketResponse response = client.execute(request);
    Assert.assertNotNull(response);
    Assert.assertEquals(0, response.getCode());
    Assert.assertNotNull(response.getMarketItems());
    Assert.assertFalse(response.getMarketItems().isEmpty());
    Assert.assertEquals("US", response.getMarketItems().get(0).getMarket());
  }

  @Test
  public void testGetSymbols() {
    mockResponse(Arrays.asList("AAPL", "TSLA", "NVDA"));
    QuoteSymbolRequest request = QuoteSymbolRequest.newRequest(Market.US);
    QuoteSymbolResponse response = client.execute(request);
    Assert.assertNotNull(response);
    Assert.assertEquals(0, response.getCode());
    Assert.assertNotNull(response.getSymbols());
    Assert.assertTrue(response.getSymbols().contains("AAPL"));
  }

  @Test
  public void testGetSymbolNames() {
    mockResponse(Arrays.asList(
        new SymbolNameEntry("AAPL", "Apple Inc"),
        new SymbolNameEntry("TSLA", "Tesla Inc")
    ));
    QuoteSymbolNameRequest request = QuoteSymbolNameRequest.newRequest(Market.US);
    QuoteSymbolNameResponse response = client.execute(request);
    Assert.assertNotNull(response);
    Assert.assertEquals(0, response.getCode());
    Assert.assertNotNull(response.getSymbolNameItems());
  }

  @Test
  public void testGetStockTrade() {
    String rawData = "[{\"symbol\":\"AAPL\",\"items\":[{\"volume\":1000,\"time\":\"09:30\",\"price\":150.5}]}]";
    Object data = JSON.parse(rawData);
    mockResponse(data);
    QuoteStockTradeRequest request = QuoteStockTradeRequest.newRequest(Collections.singletonList("AAPL"));
    QuoteStockTradeResponse response = client.execute(request);
    Assert.assertNotNull(response);
    Assert.assertEquals(0, response.getCode());
    Assert.assertNotNull("stockTradeItems should not be null", response.getStockTradeItems());
    Assert.assertFalse("stockTradeItems should not be empty", response.getStockTradeItems().isEmpty());
    Assert.assertEquals("AAPL", response.getStockTradeItems().get(0).getSymbol());
  }

  @Test
  public void testGetKline() {
    String rawData = "[{\"symbol\":\"AAPL\",\"period\":\"day\",\"items\":[{\"time\":1700000000000,\"open\":150.0,\"high\":155.0,\"low\":149.0,\"close\":153.0,\"volume\":1000000}]}]";
    Object data = JSON.parse(rawData);
    mockResponse(data);
    QuoteKlineRequest request = QuoteKlineRequest.newRequest(Collections.singletonList("AAPL"), KType.day);
    QuoteKlineResponse response = client.execute(request);
    Assert.assertNotNull(response);
    Assert.assertEquals(0, response.getCode());
    Assert.assertNotNull("klineItems should not be null", response.getKlineItems());
    Assert.assertFalse("klineItems should not be empty", response.getKlineItems().isEmpty());
    Assert.assertEquals("AAPL", response.getKlineItems().get(0).getSymbol());
    Assert.assertFalse("AAPL kline points should not be empty",
        response.getKlineItems().get(0).getItems().isEmpty());
    Assert.assertEquals(150.0, response.getKlineItems().get(0).getItems().get(0).getOpen(), 0.001);
  }

  // ---------- 辅助类 ----------

  /** 简化的 MarketItem，只含必要字段用于 mock */
  static class MarketItem {
    public String market;
    public String marketStatus;
    public String status;
    public String openTime;
    public String closeTime;

    MarketItem(String market, String marketStatus, String status, String openTime, String closeTime) {
      this.market = market;
      this.marketStatus = marketStatus;
      this.status = status;
      this.openTime = openTime;
      this.closeTime = closeTime;
    }
  }

  static class SymbolNameEntry {
    public String symbol;
    public String name;

    SymbolNameEntry(String symbol, String name) {
      this.symbol = symbol;
      this.name = name;
    }
  }
}

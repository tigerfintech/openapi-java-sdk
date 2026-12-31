package com.tigerbrokers.stock.openapi.client.https.response.contract;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertNotNull;
import static org.junit.Assert.assertNull;
import static org.junit.Assert.assertTrue;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.tigerbrokers.stock.openapi.client.https.domain.contract.item.ContractItem;
import com.tigerbrokers.stock.openapi.client.https.domain.contract.item.OrderCapabilityItem;
import org.junit.Test;

public class ContractOrderCapabilitiesTest {

  private static final String CONDITIONAL_FIELDS =
      "\"contractId\":2030,\"conditionalOrderSupported\":true,"
          + "\"availableConditionalOrderTypes\":[\"LMT\",\"MKT\",\"FUTURE_ORDER_TYPE\"],";

  private static final String CAPABILITIES = "["
      + "{\"orderType\":\"LMT\",\"timeInForce\":\"DAY\",\"tradingSessionType\":\"PRE_RTH_POST\"},"
      + "{\"orderType\":\"LMT\",\"timeInForce\":\"GTC\",\"tradingSessionType\":\"PRE_RTH_POST\"},"
      + "{\"orderType\":\"LMT\",\"timeInForce\":\"GTD\",\"tradingSessionType\":\"PRE_RTH_POST\"},"
      + "{\"orderType\":\"LMT\",\"timeInForce\":\"DAY\",\"tradingSessionType\":\"RTH\"},"
      + "{\"orderType\":\"LMT\",\"timeInForce\":\"GTC\",\"tradingSessionType\":\"RTH\"},"
      + "{\"orderType\":\"LMT\",\"timeInForce\":\"GTD\",\"tradingSessionType\":\"RTH\"}]";

  @Test
  public void parsesSingleContractCapabilitiesWithCamelCaseFields() {
    ContractResponse response = parseSingle("{\"symbol\":\"AAPL\",\"secType\":\"OPT\","
        + CONDITIONAL_FIELDS + "\"orderCapabilities\":" + CAPABILITIES + "}");

    ContractItem item = response.getItem();
    assertEquals("AAPL", item.getSymbol());
    assertEquals(Integer.valueOf(2030), item.getContractId());
    assertEquals(Boolean.TRUE, item.getConditionalOrderSupported());
    assertEquals("FUTURE_ORDER_TYPE", item.getAvailableConditionalOrderTypes().get(2));
    JSONObject json = serialized(item);
    assertEquals(Boolean.TRUE, json.getBoolean("conditionalOrderSupported"));
    assertEquals(JSON.parseArray("[\"LMT\",\"MKT\",\"FUTURE_ORDER_TYPE\"]"),
        json.getJSONArray("availableConditionalOrderTypes"));
    assertNotNull(item.getOrderCapabilities());
    assertEquals(6, item.getOrderCapabilities().size());
    OrderCapabilityItem capability = item.getOrderCapabilities().get(0);
    assertEquals("LMT", capability.getOrderType());
    assertEquals("DAY", capability.getTimeInForce());
    assertEquals("PRE_RTH_POST", capability.getTradingSessionType());
    assertEquals(JSON.parseArray(CAPABILITIES), serialized(item).getJSONArray("orderCapabilities"));
    assertFalse(serialized(item).containsKey("order_capabilities"));
  }

  @Test
  public void parsesCapabilitiesInBatchContractResponses() {
    ContractsResponse response = parseBatch("{\"symbol\":\"AAPL\"," + CONDITIONAL_FIELDS + "\"orderCapabilities\":"
        + CAPABILITIES + "},{\"symbol\":\"MSFT\"}");

    assertEquals(2, response.getItems().size());
    assertEquals(Integer.valueOf(2030), response.getItems().get(0).getContractId());
    assertEquals(Boolean.TRUE, response.getItems().get(0).getConditionalOrderSupported());
    assertEquals(3, response.getItems().get(0).getAvailableConditionalOrderTypes().size());
    assertNull(response.getItems().get(1).getConditionalOrderSupported());
    assertNull(response.getItems().get(1).getAvailableConditionalOrderTypes());
    assertEquals(6, response.getItems().get(0).getOrderCapabilities().size());
    assertEquals("RTH", response.getItems().get(0).getOrderCapabilities().get(5).getTradingSessionType());
    assertNull(response.getItems().get(1).getOrderCapabilities());
  }

  @Test
  public void preservesExtendedTradingSession() {
    ContractItem item = parseSingle("{\"orderCapabilities\":[{\"orderType\":\"LMT\","
        + "\"timeInForce\":\"GTC\",\"tradingSessionType\":\"PRE_RTH_POST\"}]}").getItem();

    assertEquals("PRE_RTH_POST", item.getOrderCapabilities().get(0).getTradingSessionType());
    JSONObject capability = serialized(item).getJSONArray("orderCapabilities").getJSONObject(0);
    assertEquals(3, capability.size());
    assertEquals("PRE_RTH_POST", capability.getString("tradingSessionType"));
  }

  @Test
  public void absentOrNullCapabilitiesRemainNullForLegacyResponses() {
    for (String data : new String[]{"{\"symbol\":\"AAPL\"}",
        "{\"symbol\":\"AAPL\",\"orderCapabilities\":null,\"contractId\":null,"
            + "\"conditionalOrderSupported\":null,\"availableConditionalOrderTypes\":null}"}) {
      ContractItem single = parseSingle(data).getItem();
      ContractItem batch = parseBatch(data).getItems().get(0);

      assertEquals("AAPL", single.getSymbol());
      for (ContractItem item : new ContractItem[]{single, batch}) {
        assertNull(item.getContractId());
        assertNull(item.getOrderCapabilities());
        assertNull(item.getConditionalOrderSupported());
        assertNull(item.getAvailableConditionalOrderTypes());
        JSONObject json = serialized(item);
        assertFalse(json.containsKey("orderCapabilities"));
        assertFalse(json.containsKey("conditionalOrderSupported"));
        assertFalse(json.containsKey("availableConditionalOrderTypes"));
      }
    }
  }

  @Test
  public void preservesEmptyCapabilities() {
    String data = "{\"symbol\":\"AAPL\",\"orderCapabilities\":[],"
        + "\"conditionalOrderSupported\":false,\"availableConditionalOrderTypes\":[]}";
    ContractItem single = parseSingle(data).getItem();
    ContractItem batch = parseBatch(data).getItems().get(0);

    for (ContractItem item : new ContractItem[]{single, batch}) {
      assertNotNull(item.getOrderCapabilities());
      assertTrue(item.getOrderCapabilities().isEmpty());
      assertEquals(Boolean.FALSE, item.getConditionalOrderSupported());
      assertNotNull(item.getAvailableConditionalOrderTypes());
      assertTrue(item.getAvailableConditionalOrderTypes().isEmpty());
      JSONObject json = serialized(item);
      assertEquals(JSON.parseArray("[]"), json.getJSONArray("orderCapabilities"));
      assertEquals(Boolean.FALSE, json.getBoolean("conditionalOrderSupported"));
      assertEquals(JSON.parseArray("[]"), json.getJSONArray("availableConditionalOrderTypes"));
    }
  }

  private ContractResponse parseSingle(String data) {
    return JSON.parseObject("{\"code\":0,\"message\":\"success\",\"data\":" + data + "}",
        ContractResponse.class);
  }

  private ContractsResponse parseBatch(String items) {
    return JSON.parseObject("{\"code\":0,\"message\":\"success\",\"data\":{\"items\":[" + items + "]}}",
        ContractsResponse.class);
  }

  private JSONObject serialized(ContractItem item) {
    return JSON.parseObject(JSON.toJSONString(item));
  }
}

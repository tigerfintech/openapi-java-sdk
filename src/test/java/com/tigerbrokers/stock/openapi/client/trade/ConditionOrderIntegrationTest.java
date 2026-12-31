package com.tigerbrokers.stock.openapi.client.trade;

import com.tigerbrokers.stock.openapi.client.https.client.TigerHttpClient;
import com.tigerbrokers.stock.openapi.client.https.domain.contract.item.ContractItem;
import com.tigerbrokers.stock.openapi.client.https.domain.trade.item.ContractLeg;
import com.tigerbrokers.stock.openapi.client.https.domain.trade.item.OrderConditionItem;
import com.tigerbrokers.stock.openapi.client.https.domain.trade.item.TradeOrder;
import com.tigerbrokers.stock.openapi.client.https.domain.trade.item.TradeOrderItem;
import com.tigerbrokers.stock.openapi.client.https.domain.trade.model.OrderConditionModel;
import com.tigerbrokers.stock.openapi.client.https.domain.trade.model.TradeOrderModel;
import com.tigerbrokers.stock.openapi.client.https.request.TigerRequest;
import com.tigerbrokers.stock.openapi.client.https.request.trade.QuerySingleOrderRequest;
import com.tigerbrokers.stock.openapi.client.https.request.trade.TradeOrderPreviewRequest;
import com.tigerbrokers.stock.openapi.client.https.request.trade.TradeOrderRequest;
import com.tigerbrokers.stock.openapi.client.https.response.TigerResponse;
import com.tigerbrokers.stock.openapi.client.https.response.trade.SingleOrderResponse;
import com.tigerbrokers.stock.openapi.client.https.response.trade.TradeOrderPreviewResponse;
import com.tigerbrokers.stock.openapi.client.https.response.trade.TradeOrderResponse;
import com.tigerbrokers.stock.openapi.client.struct.enums.ActionType;
import com.tigerbrokers.stock.openapi.client.struct.enums.ComboType;
import com.tigerbrokers.stock.openapi.client.struct.enums.MethodName;
import com.tigerbrokers.stock.openapi.client.struct.enums.OrderConditionConjunction;
import com.tigerbrokers.stock.openapi.client.struct.enums.OrderConditionOperator;
import com.tigerbrokers.stock.openapi.client.struct.enums.OrderConditionType;
import com.tigerbrokers.stock.openapi.client.struct.enums.OrderStatus;
import com.tigerbrokers.stock.openapi.client.struct.enums.OrderType;
import com.tigerbrokers.stock.openapi.client.struct.enums.Right;
import com.tigerbrokers.stock.openapi.client.struct.enums.SecType;
import com.tigerbrokers.stock.openapi.client.struct.enums.TimeInForce;
import com.tigerbrokers.stock.openapi.client.struct.enums.TradingSessionType;
import com.tigerbrokers.stock.openapi.client.testsupport.IntegTestConfig;
import com.tigerbrokers.stock.openapi.client.testsupport.RateLimitRetry;
import com.tigerbrokers.stock.openapi.client.testsupport.ReadOnlyApi;
import com.tigerbrokers.stock.openapi.client.testsupport.WriteApi;
import com.tigerbrokers.stock.openapi.client.util.HttpUtils;
import com.tigerbrokers.stock.openapi.client.util.builder.AccountParamBuilder;
import java.math.BigDecimal;
import java.util.Arrays;
import java.util.Collections;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import java.util.concurrent.TimeUnit;
import okhttp3.OkHttpClient;
import org.junit.AfterClass;
import org.junit.Assert;
import org.junit.Assume;
import org.junit.BeforeClass;
import org.junit.Test;
import org.junit.experimental.categories.Category;

/** Integration tests for conditional orders through the public SDK APIs. */
@Category(ReadOnlyApi.class)
public class ConditionOrderIntegrationTest {
  private static final double LIMIT_PRICE = 0.01;
  // The BUY OCA rule compares the two limit prices, not the stop trigger.
  private static final double OCA_STOP_LIMIT_PRICE = 1.00;
  private static final double INITIAL_OCA_STOP_PRICE = 999_999.0;
  private static final String COMPLEX_WRITE_PROPERTY = "test.trade.conditions.WriteApi";
  private static final String HTTP_TIMEOUT_PROPERTY = "test.trade.conditions.http.timeout.seconds";
  private static TigerHttpClient client;
  private static String account;
  private static OkHttpClient originalHttpClient;

  @BeforeClass
  public static void setUpClass() {
    Assume.assumeTrue("integration test; enable with -Dtest.integ=true",
        Boolean.getBoolean("test.integ"));
    String timeoutValue = System.getProperty(HTTP_TIMEOUT_PROPERTY);
    if (timeoutValue != null) {
      int timeoutSeconds = Integer.parseInt(timeoutValue);
      Assert.assertTrue(HTTP_TIMEOUT_PROPERTY + " must be positive", timeoutSeconds > 0);
      originalHttpClient = HttpUtils.client;
      HttpUtils.client = originalHttpClient.newBuilder()
          .connectTimeout(timeoutSeconds, TimeUnit.SECONDS)
          .readTimeout(timeoutSeconds, TimeUnit.SECONDS)
          .build();
    }
    client = IntegTestConfig.createClient();
    account = IntegTestConfig.getAccount();
    Assert.assertNotNull("TIGEROPEN_ACCOUNT required", account);
  }

  @AfterClass
  public static void restoreHttpClient() {
    if (originalHttpClient != null) {
      HttpUtils.client = originalHttpClient;
      originalHttpClient = null;
    }
  }

  // Preview scenarios

  @Test
  public void previewConditionalOrder() {
    preview(limitOrder(conditions(false, "999999.0000")), "conditional LMT preview");
  }

  @Test
  public void previewMultipleConditions() {
    preview(limitOrder(conditions(true, "999999.0000")), "multiple conditions preview");
  }

  @Test
  public void previewMultilegConditions() {
    preview(multilegOrder(optionLegs(), conditions(false, "999999.0000")), "conditional MLEG preview");
  }

  // Place, query, modify, query and cancel scenarios

  @Test
  @Category(WriteApi.class)
  public void createQueryModifyAndCancelConditionalOrder() {
    requireComplexWrites();
    roundTrip(
        limitOrder(conditions(false, "999999.0000")).setTriggerCount(1),
        limitOrder(conditions(false, "888888.0000")),
        "conditional LMT"
    );
  }

  @Test
  @Category(WriteApi.class)
  public void createQueryAndCancelMultipleConditions() {
    requireComplexWrites();
    roundTrip(
        limitOrder(conditions(true, "999999.0000")).setTriggerCount(1),
        null,
        "multiple conditions"
    );
  }

  @Test
  @Category(WriteApi.class)
  public void createQueryAndCancelOcaConditions() {
    requireComplexWrites();
    TradeOrderRequest request = ocaOrder("999999.0000");
    TradeOrderResponse response = execute(request, "conditional OCA place");
    Assume.assumeTrue("conditional OCA place not accepted", accepted(response, "conditional OCA place"));
    Set<Long> ids = orderIds(response.getItem(), "conditional OCA");
    try {
      Assert.assertNotNull("OCA member orders must be returned", response.getItem().getOrders());
      Assert.assertEquals(2, response.getItem().getOrders().size());
      Set<String> memberTypes = new LinkedHashSet<>();
      for (TradeOrder receipt : response.getItem().getOrders()) {
        Assert.assertNotNull("OCA member id must be returned", receipt.getId());
        TradeOrder current = query(receipt.getId());
        assertNotInvalid(current, "conditional OCA");
        Assert.assertEquals(ActionType.BUY.name(), current.getAction());
        Assert.assertTrue("OCA must contain different order types", memberTypes.add(current.getOrderType()));
        if (OrderType.LMT.name().equals(current.getOrderType())) {
          Assert.assertEquals(Double.valueOf(LIMIT_PRICE), current.getLimitPrice());
          assertConditions(current, conditions(false, "999999.0000"));
        } else {
          Assert.assertEquals(OrderType.STP_LMT.name(), current.getOrderType());
          Assert.assertEquals(Double.valueOf(OCA_STOP_LIMIT_PRICE), current.getLimitPrice());
          Assert.assertEquals(Double.valueOf(INITIAL_OCA_STOP_PRICE), current.getAuxPrice());
          Assert.assertTrue("stop-limit member must not carry conditions",
              current.getConditions() == null || current.getConditions().isEmpty());
        }
      }
    } finally {
      cancelAll(ids, "conditional OCA");
    }
    System.out.println("[conditional OCA] completed");
  }

  @Test
  @Category(WriteApi.class)
  public void createQueryAndCancelAttachedConditions() {
    requireComplexWrites();
    // Conditions belong to the parent; attached legs use the existing profit/loss parameters.
    roundTrip(attachedOrder(), null, "conditional Attached");
  }

  @Test
  @Category(WriteApi.class)
  public void createQueryAndCancelMultilegConditions() {
    requireComplexWrites();
    List<ContractLeg> legs = optionLegs();
    roundTrip(
        multilegOrder(legs, conditions(false, "999999.0000")).setTriggerCount(1),
        null,
        "conditional MLEG"
    );
  }

  private static void requireComplexWrites() {
    Assume.assumeTrue("manual QA only: enable with -D" + COMPLEX_WRITE_PROPERTY + "=true",
        Boolean.getBoolean(COMPLEX_WRITE_PROPERTY));
    Assert.assertTrue("complex conditional writes require -Dtest.env=TEST",
        "TEST".equalsIgnoreCase(System.getProperty("test.env")));
    Assert.assertTrue("complex conditional writes require an explicit QA Gateway",
        !System.getProperty("test.server.url", "").trim().isEmpty()
            || !System.getenv().getOrDefault("TIGEROPEN_SERVER_URL", "").trim().isEmpty());
  }

  // Request builders

  private OrderConditionModel condition(int id, OrderConditionType type, String value) {
    OrderConditionModel condition = new OrderConditionModel();
    condition.setId(id);
    condition.setType(type);
    condition.setValue(value);
    condition.setOperator(OrderConditionOperator.GT);
    condition.setConjunction(OrderConditionConjunction.AND);
    condition.setTradingSessionType(TradingSessionType.RTH);
    return condition;
  }

  private List<OrderConditionModel> conditions(boolean multiple, String value) {
    OrderConditionModel first = condition(1, OrderConditionType.PRICE, value);
    if (!multiple) {
      return Collections.singletonList(first);
    }
    return Arrays.asList(
        first,
        condition(2, OrderConditionType.ASK_PRICE, value),
        condition(3, OrderConditionType.BID_PRICE, value)
    );
  }

  private TradeOrderRequest limitOrder(List<OrderConditionModel> conditions) {
    ContractItem contract = ContractItem.buildStockContract("AAPL", "USD");
    return TradeOrderRequest.buildLimitOrder(
        account,
        contract,
        ActionType.BUY,
        1,
        LIMIT_PRICE
    ).setConditions(conditions);
  }

  private TradeOrderRequest ocaOrder(String value) {
    // OCA uses a conditional limit order and an unconditional stop-limit order.
    TradeOrderModel first = (TradeOrderModel) limitOrder(
        Collections.singletonList(condition(1, OrderConditionType.PRICE, value))
    ).setTriggerCount(1).getApiModel();
    TradeOrderModel second = (TradeOrderModel) buyStopLimitOrder(INITIAL_OCA_STOP_PRICE).getApiModel();
    TradeOrderModel model = new TradeOrderModel();
    model.setAccount(account);
    model.setOcaOrders(Arrays.asList(first, second));
    return TradeOrderRequest.newRequest(model);
  }

  private TradeOrderRequest buyStopLimitOrder(double stopPrice) {
    return TradeOrderRequest.buildStopLimitOrder(
        account,
        ContractItem.buildStockContract("AAPL", "USD"),
        ActionType.BUY,
        1,
        OCA_STOP_LIMIT_PRICE,
        stopPrice
    );
  }

  private TradeOrderRequest attachedOrder() {
    TradeOrderRequest request = limitOrder(conditions(false, "999999.0000")).setTriggerCount(1);
    TradeOrderRequest.addProfitTakerOrder(request, 999999.0, TimeInForce.DAY, false);
    return request;
  }

  private List<ContractLeg> optionLegs() {
    return Arrays.asList(
        new ContractLeg(SecType.OPT, "INTC", "30", "20271217", Right.CALL, ActionType.BUY, 1),
        new ContractLeg(SecType.OPT, "INTC", "30", "20271217", Right.PUT, ActionType.BUY, 1));
  }

  private TradeOrderRequest multilegOrder(List<ContractLeg> legs, List<OrderConditionModel> conditions) {
    return TradeOrderRequest.buildMultiLegOrder(
        account,
        legs,
        ComboType.CUSTOM,
        ActionType.BUY,
        1,
        OrderType.LMT,
        LIMIT_PRICE,
        null,
        null
    ).setConditions(conditions);
  }

  // Shared execution helpers

  private <T extends TigerResponse> T execute(TigerRequest<T> request, String context) {
    System.out.println("[" + context + "] sending " + request.getApiMethodName());
    T response = RateLimitRetry.execute(client, request, context);
    System.out.println("[" + context + "] response code=" + (response == null ? "null" : response.getCode()));
    return response;
  }

  private boolean accepted(TigerResponse response, String context) {
    Assert.assertNotNull(context + ": response is null", response);
    if (!response.isSuccess()) {
      String reason = OrderMatrixIntegrationTest.classifyFailure(response.getMessage(), "US", context, client);
      if (reason != null) {
        System.out.println(context + ": " + reason);
        return false;
      }
      Assert.fail(context + ": " + response.getMessage());
    }
    return true;
  }

  private void preview(TradeOrderRequest request, String context) {
    TradeOrderPreviewRequest preview = new TradeOrderPreviewRequest();
    preview.setApiModel(request.getApiModel());
    preview.setTriggerCount(1);
    TradeOrderPreviewResponse response = execute(preview, context);
    Assume.assumeTrue(context + ": preview not accepted for this account", accepted(response, context));
  }

  private void roundTrip(TradeOrderRequest request, TradeOrderRequest modify, String context) {
    TradeOrderResponse response = execute(request, context + " place");
    Assume.assumeTrue(context + ": place not accepted", accepted(response, context + " place"));
    Set<Long> ids = orderIds(response.getItem(), context);
    try {
      long id = response.getItem().getId();
      Assert.assertTrue(context + ": parent order id must be returned", id > 0);
      TradeOrder current = query(id);
      assertNotInvalid(current, context);
      assertConditions(current, ((TradeOrderModel) request.getApiModel()).getConditions());
      System.out.println("[" + context + "] original conditions verified; orderId=" + id);
      if (modify != null) {
        modifyAndCheck(id, modify, context);
      }
    } finally {
      cancelAll(ids, context);
    }
    System.out.println("[" + context + "] completed");
  }

  private void modifyAndCheck(long id, TradeOrderRequest request, String context) {
    request.setApiMethodName(MethodName.MODIFY_ORDER);
    TradeOrderModel model = (TradeOrderModel) request.getApiModel();
    model.setId(id);
    TradeOrderResponse response = execute(request, context + " modify");
    Assert.assertNotNull(context + ": modify response is null", response);
    Assume.assumeFalse(context + ": order already terminal: " + response.getMessage(),
        !response.isSuccess() && OrderMatrixIntegrationTest.isTerminalOrderError(response.getMessage()));
    Assert.assertTrue(context + ": modify failed: " + response.getMessage(), response.isSuccess());
    Assert.assertNotNull(response.getItem());
    Assert.assertEquals(id, response.getItem().getId());
    TradeOrder current = query(id);
    assertNotInvalid(current, context);
    assertConditions(current, model.getConditions());
    System.out.println("[" + context + "] modified conditions verified; orderId=" + id);
  }

  private static void assertNotInvalid(TradeOrder order, String context) {
    Assert.assertFalse(context + ": order " + order.getId() + " is Invalid",
        OrderStatus.Invalid == order.getStatus());
  }

  private TradeOrder query(long id) {
    QuerySingleOrderRequest request = new QuerySingleOrderRequest();
    request.setBizContent(AccountParamBuilder.instance().account(account).id(id).buildJson());
    SingleOrderResponse response = execute(request, "query order " + id);
    Assert.assertNotNull(response);
    Assert.assertTrue("query failed: " + response.getMessage(), response.isSuccess());
    Assert.assertNotNull(response.getItem());
    Assert.assertEquals(Long.valueOf(id), response.getItem().getId());
    System.out.println("[query order " + id + "] status=" + response.getItem().getStatus()
        + ", conditions=" + response.getItem().getConditions()
        + ", triggerCount=" + response.getItem().getTriggerCount());
    return response.getItem();
  }

  private void assertConditions(TradeOrder order, List<OrderConditionModel> expected) {
    Assert.assertNotNull(order.getConditions());
    Assert.assertEquals(expected.size(), order.getConditions().size());
    for (int i = 0; i < expected.size(); i++) {
      OrderConditionModel condition = expected.get(i);
      OrderConditionItem actual = order.getConditions().get(i);
      Assert.assertEquals(condition.getId(), actual.getId());
      Assert.assertEquals(condition.getType().name(), actual.getType());
      Assert.assertEquals(condition.getOperator().name(), actual.getOperator());
      Assert.assertEquals(condition.getConjunction().name(), actual.getConjunction());
      Assert.assertEquals(condition.getTradingSessionType().name(), actual.getTradingSessionType());
      Assert.assertNotNull(actual.getValue());
      Assert.assertEquals(
          0,
          new BigDecimal(condition.getValue()).compareTo(new BigDecimal(actual.getValue()))
      );
    }
    if (order.getTriggerCount() != null) {
      Assert.assertEquals(Integer.valueOf(1), order.getTriggerCount());
    }
  }

  private Set<Long> orderIds(TradeOrderItem receipt, String context) {
    Assert.assertNotNull("order receipt is null", receipt);
    Set<Long> ids = new LinkedHashSet<>();
    if (receipt.getId() > 0) {
      ids.add(receipt.getId());
    }
    if (receipt.getSubIds() != null) {
      ids.addAll(receipt.getSubIds());
    }
    if (receipt.getOrders() != null) {
      for (TradeOrder order : receipt.getOrders()) {
        if (order.getId() != null) {
          ids.add(order.getId());
        }
      }
    }
    ids.remove(null);
    ids.removeIf(id -> id <= 0);
    System.out.println("[" + context + "] created order ids=" + ids);
    return ids;
  }

  private void cancelAll(Set<Long> ids, String context) {
    AssertionError failure = null;
    for (Long id : ids) {
      try {
        TradeOrderRequest request = new TradeOrderRequest();
        request.setApiMethodName(MethodName.CANCEL_ORDER);
        request.setBizContent(AccountParamBuilder.instance().account(account).id(id).buildJson());
        TradeOrderResponse response = execute(request, context + " cancel " + id);
        Assert.assertNotNull(response);
        Assert.assertTrue(
            context + ": cancel " + id + " failed: " + response.getMessage(),
            response.isSuccess() || OrderMatrixIntegrationTest.isTerminalOrderError(response.getMessage())
        );
        System.out.println("[" + context + "] cancel " + id + ": "
            + (response.isSuccess() ? "accepted" : "order already terminal"));
      } catch (AssertionError | RuntimeException error) {
        System.out.println("[" + context + "] cancel " + id + " failed: " + error.getMessage());
        if (failure == null) {
          failure = new AssertionError(context + ": cleanup failed; order ids=" + ids);
        }
        failure.addSuppressed(error);
      }
    }
    if (failure != null) {
      throw failure;
    }
  }
}

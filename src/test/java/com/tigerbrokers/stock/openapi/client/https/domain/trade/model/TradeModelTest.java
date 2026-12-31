package com.tigerbrokers.stock.openapi.client.https.domain.trade.model;

import com.tigerbrokers.stock.openapi.client.testsupport.PojoTester;
import com.tigerbrokers.stock.openapi.client.struct.enums.OrderConditionType;
import java.util.Collections;
import org.junit.Assert;
import org.junit.Test;

public class TradeModelTest {
  @Test
  public void pojoSurface() {
    PojoTester.testPackage(getClass().getPackage().getName());
  }

  @Test
  public void orderToStringIncludesConditionsAndTriggerCount() {
    OrderConditionModel condition = new OrderConditionModel();
    condition.setType(OrderConditionType.PRICE);
    TradeOrderModel order = new TradeOrderModel();
    order.setConditions(Collections.singletonList(condition));
    order.setTriggerCount(1);
    String text = order.toString();
    Assert.assertTrue(text.startsWith("TradeOrderModel{"));
    Assert.assertTrue(text.contains("conditions=[" + condition + "]"));
    Assert.assertTrue(text.contains("triggerCount=1"));

    order.setOcaOrders(Collections.singletonList(new TradeOrderModel()));
    text = order.toString();
    Assert.assertTrue(text.startsWith("TradeOrderModel{"));
    Assert.assertTrue(text.contains("conditions=[" + condition + "]"));
    Assert.assertTrue(text.contains("triggerCount=1"));
    Assert.assertTrue(text.contains("ocaOrders=[{"));
    Assert.assertTrue(text.endsWith("}"));
  }
}

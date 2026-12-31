package com.tigerbrokers.stock.openapi.client.https.domain.trade.item;

import com.alibaba.fastjson.JSON;
import com.tigerbrokers.stock.openapi.client.testsupport.PojoTester;
import org.junit.Assert;
import org.junit.Test;

public class TradeItemTest {
  @Test
  public void pojoSurface() {
    PojoTester.testPackage(getClass().getPackage().getName());
  }

  @Test
  public void conditionalOrderResponseFields() {
    TradeOrder order = JSON.parseObject("{\"triggerCount\":1,\"conditions\":[{\"id\":1,\"type\":\"PRICE\","
        + "\"value\":\"100.0000\",\"operator\":\"GE\",\"conjunction\":\"AND\","
        + "\"contractId\":9007199254740993,\"tradingSessionType\":\"RTH\","
        + "\"contractInfo\":{\"symbol\":\"SPY\",\"secType\":\"STK\"}}]}", TradeOrder.class);
    Assert.assertEquals(Integer.valueOf(1), order.getTriggerCount());
    OrderConditionItem condition = order.getConditions().get(0);
    Assert.assertEquals(Integer.valueOf(1), condition.getId());
    Assert.assertEquals("PRICE", condition.getType());
    Assert.assertEquals("100.0000", condition.getValue());
    Assert.assertEquals("GE", condition.getOperator());
    Assert.assertEquals("AND", condition.getConjunction());
    Assert.assertEquals(Long.valueOf(9007199254740993L), condition.getContractId());
    Assert.assertEquals("RTH", condition.getTradingSessionType());
    Assert.assertEquals("SPY", condition.getContractInfo().getSymbol());
    Assert.assertNull(JSON.parseObject("{}", TradeOrder.class).getConditions());
    Assert.assertNull(JSON.parseObject("{}", TradeOrder.class).getTriggerCount());
  }
}

package com.tigerbrokers.stock.openapi.client.https.request.trade;

import com.alibaba.fastjson.JSONObject;
import com.alibaba.fastjson.serializer.SerializerFeature;
import com.tigerbrokers.stock.openapi.client.https.domain.ApiModel;
import com.tigerbrokers.stock.openapi.client.https.request.TigerCommonRequest;
import com.tigerbrokers.stock.openapi.client.https.request.TigerRequest;
import com.tigerbrokers.stock.openapi.client.https.response.trade.BatchOrderResponse;
import com.tigerbrokers.stock.openapi.client.struct.enums.MethodName;
import com.tigerbrokers.stock.openapi.client.struct.enums.TimeZoneId;
import com.tigerbrokers.stock.openapi.client.util.DateUtils;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;

public class QueryOrderRequest extends TigerCommonRequest implements TigerRequest<BatchOrderResponse> {

  private Boolean isConditionalOrder;

  /** Optional filter; null preserves the caller's original biz_content. */
  public QueryOrderRequest setIsConditionalOrder(Boolean isConditionalOrder) {
    this.isConditionalOrder = isConditionalOrder;
    return this;
  }

  public Boolean getIsConditionalOrder() {
    return isConditionalOrder;
  }

  @Override
  public String getBizContent() {
    if (isConditionalOrder == null) {
      return super.getBizContent();
    }
    String origin = super.getBizContent();
    JSONObject params = origin == null || origin.isEmpty()
        ? new JSONObject() : JSONObject.parseObject(origin);
    params.put("is_conditional_order", isConditionalOrder);
    return JSONObject.toJSONString(params, SerializerFeature.WriteEnumUsingToString);
  }

  public QueryOrderRequest() {
    this(MethodName.ORDERS);
  }

  public QueryOrderRequest(MethodName methodName) {
    super.apiMethodName = methodName;
    DateTimeFormatter dtf = DateUtils.DATETIME_FORMAT;
    timestamp = dtf.format(LocalDateTime.now(ZoneId.of(TimeZoneId.Shanghai.getZoneId())));
  }

  @Override
  public Class<BatchOrderResponse> getResponseClass() {
    return BatchOrderResponse.class;
  }

  @Override
  public void setApiModel(ApiModel apiModel) {
    throw new UnsupportedOperationException();
  }

  @Override
  public ApiModel getApiModel() {
    return null;
  }
}

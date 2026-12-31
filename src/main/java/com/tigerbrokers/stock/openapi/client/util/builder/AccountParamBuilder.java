package com.tigerbrokers.stock.openapi.client.util.builder;

import com.alibaba.fastjson.JSONObject;
import com.alibaba.fastjson.serializer.SerializerFeature;
import com.tigerbrokers.stock.openapi.client.config.ClientConfig;
import com.tigerbrokers.stock.openapi.client.struct.enums.AssetQuoteType;
import com.tigerbrokers.stock.openapi.client.struct.enums.Currency;
import com.tigerbrokers.stock.openapi.client.struct.enums.Language;
import com.tigerbrokers.stock.openapi.client.struct.enums.Market;
import com.tigerbrokers.stock.openapi.client.struct.enums.OrderSortBy;
import com.tigerbrokers.stock.openapi.client.struct.enums.SecType;
import com.tigerbrokers.stock.openapi.client.struct.enums.SegmentType;
import com.tigerbrokers.stock.openapi.client.struct.enums.TimeZoneId;
import com.tigerbrokers.stock.openapi.client.util.DateUtils;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Description:
 * Created by lijiawen on 2018/07/24.
 */
public class AccountParamBuilder {

  private Map<String, Object> paramMap = new HashMap<>();

  private AccountParamBuilder() {
  }

  public static AccountParamBuilder instance() {
    return new AccountParamBuilder();
  }

  public AccountParamBuilder lang(Language lang) {
    if (lang != null) {
      paramMap.put("lang", lang.name());
    }
    return this;
  }

  public AccountParamBuilder conid(String conid) {
    if (conid != null) {
      paramMap.put("conid", conid);
    }
    return this;
  }

  public AccountParamBuilder account(String account) {
    if (account != null) {
      paramMap.put("account", account);
    }
    return this;
  }

  public AccountParamBuilder subAccounts(List<String> subAccounts) {
    if (subAccounts != null) {
      paramMap.put("sub_accounts", subAccounts);
    }
    return this;
  }

  public AccountParamBuilder symbol(String symbol) {
    if (symbol != null) {
      paramMap.put("symbol", symbol);
    }
    return this;
  }

  public AccountParamBuilder symbols(List<String> symbols) {
    if (symbols != null) {
      paramMap.put("symbols", symbols);
    }
    return this;
  }

  public AccountParamBuilder continuous(Boolean continuous) {
    if (continuous != null) {
      paramMap.put("continuous", continuous);
    }
    return this;
  }

  public AccountParamBuilder currency(Currency currency) {
    if (currency != null) {
      paramMap.put("currency", currency.name());
    }
    return this;
  }

  public AccountParamBuilder exchange(String exchange) {
    if (exchange != null) {
      paramMap.put("exchange", exchange);
    }
    return this;
  }

  public AccountParamBuilder market(Market market) {
    if (market != null) {
      paramMap.put("market", market.name());
    }
    return this;
  }

  public AccountParamBuilder segment(Boolean segment) {
    if (segment != null) {
      paramMap.put("segment", segment);
    }
    return this;
  }

  public AccountParamBuilder marketValue(Boolean marketValue) {
    if (marketValue != null) {
      paramMap.put("market_value", marketValue);
    }
    return this;
  }

  public AccountParamBuilder strike(Double strike) {
    if (strike != null) {
      paramMap.put("strike", strike);
    }
    return this;
  }

  public AccountParamBuilder expiry(String expiry) {
    if (expiry != null) {
      paramMap.put("expiry", expiry);
    }
    return this;
  }

  public AccountParamBuilder right(String right) {
    if (right != null) {
      paramMap.put("right", right);
    }
    return this;
  }

  /** For order_transactions the server no longer filters by start_date; use sinceDate instead. Order list queries still support it. */
  public AccountParamBuilder startDate(Long timestamp) {
    if (timestamp != null && timestamp > 0) {
      paramMap.put("start_date", timestamp);
    }
    return this;
  }

  /** For order_transactions the server no longer filters by start_date; use sinceDate instead. Order list queries still support it. */
  public AccountParamBuilder startDate(String startDate) {
    return setTime("start_date", startDate, ClientConfig.DEFAULT_CONFIG.getDefaultTimeZone());
  }

  public AccountParamBuilder sinceDate(String sinceDate) {
    return setDate("since_date", sinceDate);
  }

  /** For order_transactions the server no longer filters by start_date; use sinceDate instead. Order list queries still support it. */
  public AccountParamBuilder startDate(String startDate, TimeZoneId zoneId) {
    return setTime("start_date", startDate, zoneId);
  }

  /** For order_transactions the server no longer filters by end_date; use toDate instead. Order list queries still support it. */
  public AccountParamBuilder endDate(Long timestamp) {
    if (timestamp != null && timestamp > 0) {
      paramMap.put("end_date", timestamp);
    }
    return this;
  }

  /** For order_transactions the server no longer filters by end_date; use toDate instead. Order list queries still support it. */
  public AccountParamBuilder endDate(String endDate) {
    return setTime("end_date", endDate, ClientConfig.DEFAULT_CONFIG.getDefaultTimeZone());
  }

  /** For order_transactions the server no longer filters by end_date; use toDate instead. Order list queries still support it. */
  public AccountParamBuilder endDate(String endDate, TimeZoneId zoneId) {
    return setTime("end_date", endDate, zoneId);
  }

  public AccountParamBuilder toDate(String toDate) {
    return setDate("to_date", toDate);
  }

  public AccountParamBuilder setTime(String key, String time, TimeZoneId zoneId) {
    Date date = DateUtils.getZoneDate(time, zoneId);
    if (date != null) {
      paramMap.put(key, date.getTime());
    }
    return this;
  }

  private AccountParamBuilder setDate(String key, String date) {
    if (date != null) {
      paramMap.put(key, date);
    }
    return this;
  }

  public AccountParamBuilder limit(Integer limit) {
    if (limit != null) {
      paramMap.put("limit", limit);
    }
    return this;
  }

  public AccountParamBuilder states(List<String> statusList) {
    if (statusList != null) {
      paramMap.put("states", statusList);
    }
    return this;
  }

  public AccountParamBuilder secType(SecType secType) {
    if (secType != null) {
      paramMap.put("sec_type", secType.name());
    }
    return this;
  }

  public AccountParamBuilder segType(SegmentType segType) {
    if (segType != null) {
      paramMap.put("seg_type", segType.name());
    }
    return this;
  }

  public AccountParamBuilder id(Long id) {
    if (id != null) {
      paramMap.put("id", id);
    }
    return this;
  }

  public AccountParamBuilder orderId(Integer orderId) {
    if (orderId != null) {
      paramMap.put("order_id", orderId);
    }
    return this;
  }

  public AccountParamBuilder orderId(Long orderId) {
    if (orderId != null) {
      paramMap.put("order_id", orderId);
    }
    return this;
  }

  public AccountParamBuilder isBrief(Boolean isBrief) {
    if (isBrief != null) {
      paramMap.put("is_brief", isBrief);
    }
    return this;
  }

  /** Optional order-query filter. Explicit false is retained. */
  public AccountParamBuilder isConditionalOrder(Boolean isConditionalOrder) {
    if (isConditionalOrder != null) {
      paramMap.put("is_conditional_order", isConditionalOrder);
    }
    return this;
  }

  /**
   * only for QuerySingleOrderRequest
   * @param isShowCharges
   * @return
   */
  public AccountParamBuilder isShowCharges(Boolean isShowCharges) {
    if (isShowCharges != null) {
      paramMap.put("show_charges", isShowCharges);
    }
    return this;
  }

  public AccountParamBuilder parentId(Integer parentId) {
    if (parentId != null) {
      paramMap.put("parent_id", parentId);
    }
    return this;
  }

  public AccountParamBuilder secretKey(String secretKey) {
    if (secretKey != null) {
      paramMap.put("secret_key", secretKey);
    }
    return this;
  }

  public AccountParamBuilder pageToken(String pageToken) {
    if (pageToken != null) {
      paramMap.put("page_token", pageToken);
    }
    return this;
  }

  public AccountParamBuilder sortBy(OrderSortBy orderSortBy) {
    if (orderSortBy != null) {
      paramMap.put("sort_by", orderSortBy.name());
    }
    return this;
  }

  /** only for position query and asset query (assets / prime_assets / aggregate_assets) */
  public AccountParamBuilder assetQuoteType(AssetQuoteType assetQuoteType) {
    if (assetQuoteType != null) {
      paramMap.put("asset_quote_type", assetQuoteType.name());
    }
    return this;
  }

  /**
   * get request json content(set defalut account)
   * @return
   */
  public String buildJson() {
    return buildJson(ClientConfig.DEFAULT_CONFIG);
  }
  public String buildJson(ClientConfig clientConfig) {
    if (paramMap.get("account") == null) {
      paramMap.put("account", clientConfig.defaultAccount);
    }
    return buildJsonWithoutDefaultAccount(clientConfig);
  }

  /**
   * get request json content
   * @return
   */
  public String buildJsonWithoutDefaultAccount() {
    return buildJsonWithoutDefaultAccount(ClientConfig.DEFAULT_CONFIG);
  }
  public String buildJsonWithoutDefaultAccount(ClientConfig clientConfig) {
    if (paramMap.get("lang") == null) {
      paramMap.put("lang", clientConfig.getDefaultLanguage().name());
    }
    if (paramMap.get("secret_key") == null) {
      paramMap.put("secret_key", clientConfig.secretKey);
    }
    return JSONObject.toJSONString(paramMap, SerializerFeature.WriteEnumUsingToString);
  }
}

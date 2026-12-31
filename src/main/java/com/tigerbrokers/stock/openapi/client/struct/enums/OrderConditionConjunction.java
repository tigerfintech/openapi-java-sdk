package com.tigerbrokers.stock.openapi.client.struct.enums;

/** Logical operator connecting order conditions. */
public enum OrderConditionConjunction {
  /** All connected conditions must be satisfied. */
  AND,
  /** At least one connected condition must be satisfied. */
  OR
}

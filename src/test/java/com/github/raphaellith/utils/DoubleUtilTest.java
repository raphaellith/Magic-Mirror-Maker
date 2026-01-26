package com.github.raphaellith.utils;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class DoubleUtilTest {
  @Test
  void zeroShouldBeConsideredCloseToZero() {
    double zero = 0d;
    assertTrue(DoubleUtil.isZero(zero));
    assertFalse(DoubleUtil.isNonzero(zero));
  }

  @Test
  void positiveValueWithMagnitudeSmallerThanEpsilonShouldBeConsideredCloseToZero() {
    double smallPositive = DoubleUtil.epsilon / 2;
    assertTrue(DoubleUtil.isZero(smallPositive));
    assertFalse(DoubleUtil.isNonzero(smallPositive));
  }

  @Test
  void negativeValueWithMagnitudeSmallerThanEpsilonShouldBeConsideredCloseToZero() {
    double smallNegative = -DoubleUtil.epsilon / 2;
    assertTrue(DoubleUtil.isZero(smallNegative));
    assertFalse(DoubleUtil.isNonzero(smallNegative));
  }

  @Test
  void positiveValueWithMagnitudeLargerThanEpsilonShouldBeConsideredNonZero() {
    double largePositive = DoubleUtil.epsilon * 2;
    assertFalse(DoubleUtil.isZero(largePositive));
    assertTrue(DoubleUtil.isNonzero(largePositive));
  }

  @Test
  void negativeValueWithMagnitudeLargerThanEpsilonShouldBeConsideredNonZero() {
    double largeNegative = -DoubleUtil.epsilon * 2;
    assertFalse(DoubleUtil.isZero(largeNegative));
    assertTrue(DoubleUtil.isNonzero(largeNegative));
  }
}

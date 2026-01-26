package com.github.raphaellith.maths;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class PairTest {
  @Test
  void pairValuesShouldBeRetrievedCorrectly() {
    Pair<Integer, Integer> pair = new Pair<>(1, 2);
    assertEquals(1, pair.first());
    assertEquals(2, pair.second());
  }

  @Test
  void pairWithDifferentTypesShouldWork() {
    Pair<String, Double> pair = new Pair<>("value", 3.14);
    assertEquals("value", pair.first());
    assertEquals(3.14, pair.second());
  }
}
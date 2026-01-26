package com.github.raphaellith.maths;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class Vector2DTest {
  private Vector2D u;
  private Vector2D v;

  @BeforeEach
  void setUp() {
    u = new Vector2D(3, 4);
    v = new Vector2D(1, 2);
  }

  @Test
  void vectorShouldBeProperlyConvertedToString() {
    assertEquals("(3.0, 4.0)", u.toString());
  }

  @Test
  void zeroVectorShouldBeCreatedProperly() {
    Vector2D zero = Vector2D.zeroVector();
    assertEquals(0.0, zero.getX());
    assertEquals(0.0, zero.getY());
  }

  @Test
  void vectorComponentsShouldBeRetrievedProperly() {
    assertEquals(3.0, u.getX());
    assertEquals(4.0, u.getY());
  }

  @Test
  void vectorComponentsShouldBeSetProperly() {
    u.setX(5);
    u.setY(6);
    assertEquals(5.0, u.getX());
    assertEquals(6.0, u.getY());
  }

  @Test
  void vectorsShouldBeAddedProperly() {
    Vector2D result = u.plus(v);
    assertEquals(4.0, result.getX());
    assertEquals(6.0, result.getY());
  }

  @Test
  void vectorsShouldBeSubtractedProperly() {
    Vector2D result = u.minus(v);
    assertEquals(2.0, result.getX());
    assertEquals(2.0, result.getY());
  }

  @Test
  void vectorShouldBeScaledProperly() {
    Vector2D result = u.scaled(2);
    assertEquals(6.0, result.getX());
    assertEquals(8.0, result.getY());
  }

  @Test
  void vectorShouldBeNegatedProperly() {
    Vector2D result = u.negated();
    assertEquals(-3.0, result.getX());
    assertEquals(-4.0, result.getY());
  }

  @Test
  void vectorComponentsShouldBeMappedProperly() {
    Vector2D result = u.getMapped(value -> value * value);
    assertEquals(9.0, result.getX());
    assertEquals(16.0, result.getY());
  }
}
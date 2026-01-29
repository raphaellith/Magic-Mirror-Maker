package com.github.raphaellith.maths;

import java.util.function.Function;

/**
 * A class representing a 2D vector with various vector operations.
 */
public class Vector2D {
  private final double x;
  private final double y;

  public Vector2D(double x, double y) {
    this.x = x;
    this.y = y;
  }

  @Override
  public String toString() {
    return "(" + x + ", " + y + ")";
  }

  public static Vector2D zeroVector() {
    return new Vector2D(0, 0);
  }

  public double getX() {
    return x;
  }

  public double getY() {
    return y;
  }

  public Vector2D withX(double x) {
    return new Vector2D(x, y);
  }

  public Vector2D withY(double y) {
    return new Vector2D(x, y);
  }

  public Vector2D plus(Vector2D otherVector) {
    return new Vector2D(x + otherVector.getX(), y + otherVector.getY());
  }

  public Vector2D minus(Vector2D otherVector) {
    return new Vector2D(x - otherVector.getX(), y - otherVector.getY());
  }

  public Vector2D scaled(double m) {
    return new Vector2D(x * m, y * m);
  }

  public Vector2D negated() {
    return new Vector2D(-x, -y);
  }

  public Vector2D getMapped(Function<Double, Double> func) {
    return new Vector2D(func.apply(getX()), func.apply(getY()));
  }
}

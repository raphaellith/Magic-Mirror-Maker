package com.github.raphaellith.maths.operations;

/**
 * Utility class for double precision operations.
 */
public class DoubleComparator {
  // Epsilon value for floating-point comparisons
  public static final double epsilon = 1e-10;

  /**
   * Checks if a double value is effectively zero, within a small epsilon range.
   *
   * @param d The double value to check.
   * @return True if the value is effectively zero, false otherwise.
   */
  public static boolean isZero(double d) {
    return Math.abs(d) < epsilon;
  }

  /**
   * Checks if a double value is effectively non-zero, outside a small epsilon range.
   *
   * @param d The double value to check.
   * @return True if the value is effectively non-zero, false otherwise.
   */
  public static boolean isNonzero(double d) {
    return !isZero(d);
  }
}

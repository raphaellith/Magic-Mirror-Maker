package com.github.raphaellith.utils;

/**
 * Utility class for double precision operations.
 */
public class DoubleUtil {
    // Epsilon value for floating-point comparisons
    public static final double epsilon = 1e-10;

    /**
     * Check if a double value is effectively zero, within a small epsilon range.
     *
     * @param d The double value to check.
     * @return True if the value is effectively zero, false otherwise.
     */
    public static boolean isZero(double d) {
        return Math.abs(d) < epsilon;
    }

    /**
     * Check if a double value is effectively non-zero, outside a small epsilon range.
     *
     * @param d The double value to check.
     * @return True if the value is effectively non-zero, false otherwise.
     */
    public static boolean isNonzero(double d) {
        return !isZero(d);
    }
}

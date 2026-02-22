package com.github.raphaellith.maths.operations;

import com.github.raphaellith.maths.ScalarField;

import java.util.List;

/**
 * A utility class that calculates partial derivatives of a discrete scalar field through numerical differentiation.
 */
public class PartialDerivativeCalculator {
  // REFERENCE:
  // https://math.libretexts.org/Bookshelves/Scientific_Computing_Simulations_and_Modeling/Scientific_Computing_(Chasnov)/I%3A_Numerical_Methods/6%3A_Finite_Difference_Approximation

  /**
   * Numerically differentiate a sequence of values at index i using finite difference approximations.
   *
   * @param seq The sequence of values.
   * @param i   The index to differentiate at.
   * @return The numerical derivative at index i.
   */
  private static double numericallyDifferentiateSequence(List<Double> seq, int i) {
    // On left boundary
    if (i == 0) {
      return (-3 * seq.get(i) + 4 * seq.get(i+1) - seq.get(i+2)) / 2.0;
    }

    // On right boundary
    if (i == seq.size() - 1) {
      return (3 * seq.get(i) - 4 * seq.get(i-1) + seq.get(i-2)) / 2.0;
    }

    return (seq.get(i+1) - seq.get(i-1)) / 2.0;
  }

  /**
   * Returns the partial derivative of a scalar field with respect to x at (x, y).
   *
   * @param field The scalar field.
   * @param x     The x coordinate.
   * @param y     The y coordinate.
   * @return The partial derivative with respect to x at (x, y).
   */
  public static double getPartialDerivativeWithRespectToX(ScalarField field, int x, int y) {
    List<Double> row = field.getNthRow(y);
    return numericallyDifferentiateSequence(row, x);
  }

  /**
   * Returns the partial derivative of a scalar field with respect to y at (x, y).
   *
   * @param field The scalar field.
   * @param x     The x coordinate.
   * @param y     The y coordinate.
   * @return The partial derivative with respect to y at (x, y).
   */
  public static double getPartialDerivativeWithRespectToY(ScalarField field, int x, int y) {
    List<Double> column = field.getNthColumn(x);
    return numericallyDifferentiateSequence(column, y);
  }
}

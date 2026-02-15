package com.github.raphaellith.maths.operations;

import com.github.raphaellith.maths.ScalarField;
import com.github.raphaellith.maths.Vector2D;
import com.github.raphaellith.maths.VectorField;

import java.util.List;

/**
 * A utility class that calculates the gradient of a scalar field and the divergence of a vector field.
 * Partial derivatives are computed using finite difference approximations.
 */
public class DivGradCalculator {
  // REFERENCE:
  // https://math.libretexts.org/Bookshelves/Scientific_Computing_Simulations_and_Modeling/Scientific_Computing_(Chasnov)/I%3A_Numerical_Methods/6%3A_Finite_Difference_Approximation

  /**
   * Returns the gradient of a scalar field.
   *
   * @param field The scalar field to calculate the gradient of.
   * @return The gradient vector field.
   */
  public static VectorField getGradient(ScalarField field) {
    int width = field.getWidth();
    int height = field.getHeight();
    VectorField gradient = new VectorField(width, height);

    for (int y = 0; y < height; y++) {
      for (int x = 0; x < width; x++) {
        gradient.setElement(x, y, new Vector2D(
                getPartialDerivativeWithRespectToX(field, x, y),
                getPartialDerivativeWithRespectToY(field, x, y)
        ));
      }
    }

    return gradient;
  }

  /**
   * Returns the divergence of a vector field.
   *
   * @param field The vector field to calculate the divergence of.
   * @return The divergence scalar field.
   */
  public static ScalarField getDivergence(VectorField field) {
    ScalarField xComponents = new ScalarField(field.map(Vector2D::getX));
    ScalarField yComponents = new ScalarField(field.map(Vector2D::getY));

    int width = field.getWidth();
    int height = field.getHeight();
    ScalarField divergence = new ScalarField(width, height);

    for (int y = 0; y < height; y++) {
      for (int x = 0; x < width; x++) {
        double divAtXY = getPartialDerivativeWithRespectToX(xComponents, x, y) +
                getPartialDerivativeWithRespectToY(yComponents, x, y);

        divergence.setElement(x, y, divAtXY);
      }
    }

    return divergence;
  }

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
  private static double getPartialDerivativeWithRespectToX(ScalarField field, int x, int y) {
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
  private static double getPartialDerivativeWithRespectToY(ScalarField field, int x, int y) {
    List<Double> column = field.getNthColumn(x);
    return numericallyDifferentiateSequence(column, y);
  }
}

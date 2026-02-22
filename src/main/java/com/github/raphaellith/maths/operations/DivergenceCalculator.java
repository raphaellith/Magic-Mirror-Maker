package com.github.raphaellith.maths.operations;

import com.github.raphaellith.maths.ScalarField;
import com.github.raphaellith.maths.Vector2D;
import com.github.raphaellith.maths.VectorField;

/**
 * A utility class that calculates the divergence of a vector field.
 */
public class DivergenceCalculator {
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
        double divAtXY = PartialDerivativeCalculator.getPartialDerivativeWithRespectToX(xComponents, x, y) +
                PartialDerivativeCalculator.getPartialDerivativeWithRespectToY(yComponents, x, y);

        divergence.setElement(x, y, divAtXY);
      }
    }

    return divergence;
  }
}

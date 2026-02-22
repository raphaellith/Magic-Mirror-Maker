package com.github.raphaellith.maths.operations;

import com.github.raphaellith.maths.ScalarField;
import com.github.raphaellith.maths.Vector2D;
import com.github.raphaellith.maths.VectorField;

/**
 * A utility class that calculates the gradient of a scalar field.
 */
public class GradientCalculator {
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
                PartialDerivativeCalculator.getPartialDerivativeWithRespectToX(field, x, y),
                PartialDerivativeCalculator.getPartialDerivativeWithRespectToY(field, x, y)
        ));
      }
    }

    return gradient;
  }
}

package com.github.raphaellith.maths;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class DivGradCalculatorTest {
  @Test
  void gradientShouldBeComputedCorrectly() {
    ScalarField scalarField = new ScalarField(3, 3);
    scalarField.setElement(0, 0, 1.0);
    scalarField.setElement(1, 0, 2.0);
    scalarField.setElement(2, 0, 3.0);
    scalarField.setElement(0, 1, 4.0);
    scalarField.setElement(1, 1, 5.0);
    scalarField.setElement(2, 1, 6.0);
    scalarField.setElement(0, 2, 7.0);
    scalarField.setElement(1, 2, 8.0);
    scalarField.setElement(2, 2, 9.0);

    VectorField gradient = DivGradCalculator.getGradient(scalarField);

    Vector2D gradientAtCentre = gradient.getElement(1, 1);

    assertEquals(1.0, gradientAtCentre.getX());
    assertEquals(3.0, gradientAtCentre.getY());
  }

  @Test
  void divergenceShouldBeComputedCorrectly() {
    VectorField vectorField = new VectorField(3, 3);
    vectorField.setElement(0, 0, new Vector2D(1.0, 2.0));
    vectorField.setElement(1, 0, new Vector2D(2.0, 3.0));
    vectorField.setElement(2, 0, new Vector2D(3.0, 4.0));
    vectorField.setElement(0, 1, new Vector2D(4.0, 5.0));
    vectorField.setElement(1, 1, new Vector2D(5.0, 6.0));
    vectorField.setElement(2, 1, new Vector2D(6.0, 7.0));
    vectorField.setElement(0, 2, new Vector2D(7.0, 8.0));
    vectorField.setElement(1, 2, new Vector2D(8.0, 9.0));
    vectorField.setElement(2, 2, new Vector2D(9.0, 10.0));

    ScalarField divergence = DivGradCalculator.getDivergence(vectorField);

    double divergenceAtCentre = divergence.getElement(1, 1);

    assertEquals(4.0, divergenceAtCentre);
  }
}
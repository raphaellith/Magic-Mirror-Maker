package com.github.raphaellith.maths;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class MatrixTest {
  private DiscreteField<Integer> matrix;

  @BeforeEach
  void setUp() {
    matrix = new DiscreteField<>(3, 3);
    for (int y = 0; y < matrix.getHeight(); y++) {
      for (int x = 0; x < matrix.getWidth(); x++) {
        matrix.setElement(x, y, y * matrix.getWidth() + x);
      }
    }
  }

  @Test
  void matrixShouldBeConvertedToStringProperly() {
    String expected = "[\n" +
                      "0\t1\t2\t\n" +
                      "3\t4\t5\t\n" +
                      "6\t7\t8\t\n" +
                      "]";
    assertEquals(expected, matrix.toString());
  }

  @Test
  void matrixDimensionsShouldBeRetrievedProperly() {
    assertEquals(3, matrix.getWidth());
    assertEquals(3, matrix.getHeight());
  }

  @Test
  void indicesShouldBeValidatedProperly() {
    assertTrue(matrix.validIndices(0, 0));
    assertTrue(matrix.validIndices(2, 2));
    assertFalse(matrix.validIndices(-1, 0));
    assertFalse(matrix.validIndices(0, -1));
    assertFalse(matrix.validIndices(3, 0));
    assertFalse(matrix.validIndices(0, 3));
  }

  @Test
  void sameShapeShouldBeDeterminedProperly() {
    DiscreteField<Integer> sameShapeMatrix = new DiscreteField<>(3, 3);
    DiscreteField<Integer> differentShapeMatrix = new DiscreteField<>(2, 3);

    assertTrue(matrix.hasSameShapeAs(sameShapeMatrix));
    assertFalse(matrix.hasSameShapeAs(differentShapeMatrix));
  }

  @Test
  void matrixShouldBeMappedProperly() {
    DiscreteField<Integer> mappedMatrix = matrix.getMapped(element -> element * 2);

    for (int y = 0; y < matrix.getHeight(); y++) {
      for (int x = 0; x < matrix.getWidth(); x++) {
        assertEquals(matrix.getElement(x, y) * 2, mappedMatrix.getElement(x, y));
      }
    }
  }

  @Test
  void matrixShouldBeZippedProperly() throws Exception {
    DiscreteField<Integer> otherMatrix = new DiscreteField<>(3, 3);
    for (int y = 0; y < otherMatrix.getHeight(); y++) {
      for (int x = 0; x < otherMatrix.getWidth(); x++) {
        otherMatrix.setElement(x, y, 1);
      }
    }

    DiscreteField<Integer> zippedMatrix = matrix.getZippedWith(otherMatrix, Integer::sum);

    for (int y = 0; y < matrix.getHeight(); y++) {
      for (int x = 0; x < matrix.getWidth(); x++) {
        assertEquals(matrix.getElement(x, y) + 1, zippedMatrix.getElement(x, y));
      }
    }
  }

  @Test
  void exceptionShouldBeThrownForZippingDifferentShapes() {
    DiscreteField<Integer> differentShapeMatrix = new DiscreteField<>(2, 2);
    assertThrows(Exception.class, () -> {
      matrix.getZippedWith(differentShapeMatrix, Integer::sum);
    });
  }

  @Test
  void elementsShouldBeSetAndRetrievedProperly() {
    matrix.setElement(1, 1, 42);
    assertEquals(42, matrix.getElement(1, 1));
  }

  // TODO: Complete tests for other methods

}
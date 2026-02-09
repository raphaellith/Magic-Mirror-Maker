package com.github.raphaellith.maths;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.function.BiFunction;
import java.util.function.Function;
import java.util.stream.Stream;

/**
 * Represents a discrete field as a 2D matrix of elements of type T.
 *
 * @param <T> The type of elements stored in the matrix.
 */
public class DiscreteField<T> implements Gridlike<T> {
  protected final int width;
  protected final int height;
  private final T[][] field;

  /**
   * Construct a new DiscreteField with the specified width and height.
   * @param width  The width of the matrix.
   * @param height The height of the matrix.
   */
  @SuppressWarnings("unchecked")
  public DiscreteField(int width, int height) {
    this.width = width;
    this.height = height;
    this.field = (T[][]) new Object[height][width];
  }

  /**
   * Construct a new DiscreteField by copying the elements of another DiscreteField.
   *
   * @param discreteField The DiscreteField to copy elements from.
   */
  public DiscreteField(DiscreteField<T> discreteField) {
    this(discreteField.width, discreteField.height);
    for (int row = 0; row < height; row++) {
      for (int col = 0; col < width; col++) {
        setElement(row, col, discreteField.getElement(row, col));
      }
    }
  }

  /**
   * Convert the matrix to a string representation for easy visualization.
   */
  @Override
  public String toString() {
    StringBuilder result = new StringBuilder("[\n");
    for (int row = 0; row < height; row++) {
      for (int col = 0; col < width; col++) {
        result.append(getElement(row, col));
        result.append('\t');
      }
      result.append('\n');
    }
    result.append("]");
    return result.toString();
  }

  public int getWidth() {
    return width;
  }

  public int getHeight() {
    return height;
  }

  /**
   * Apply a mapping function to each element of the field and return a new discrete field with the results.
   *
   * @param func The mapping function to apply.
   * @param <R>  The type of elements in the resultant field.
   * @return A new discrete field containing the mapped elements.
   */
  public <R> DiscreteField<R> map(Function<T, R> func) {
    DiscreteField<R> result = new DiscreteField<>(width, height);
    for (int row = 0; row < height; row++) {
      for (int col = 0; col < width; col++) {
        result.setElement(row, col, func.apply(getElement(row, col)));
      }
    }
    return result;
  }

  /**
   * Combine this discrete field with another discrete field using a binary function and return a new field with the results.
   *
   * @param otherDiscreteField The other discrete field to combine with.
   * @param func        The binary function to apply to corresponding elements.
   * @param <T2>        The type of elements in the other discrete field..
   * @param <R>         The type of elements in the resulting discrete field.
   * @return A new discrete field containing the results of the binary function.
   * @throws Exception If the matrices do not have the same shape.
   */
  public <T2, R> DiscreteField<R> zipWith(DiscreteField<T2> otherDiscreteField, BiFunction<T, T2, R> func) throws Exception {
    if (!hasSameShapeAs(otherDiscreteField)) {
      throw new Exception("Cannot perform zip operation on matrices of different sizes");
    }

    DiscreteField<R> result = new DiscreteField<>(width, height);

    for (int row = 0; row < height; row++) {
      for (int col = 0; col < width; col++) {
        R funcOutput = func.apply(getElement(row, col), otherDiscreteField.getElement(row, col));
        result.setElement(row, col, funcOutput);
      }
    }

    return result;
  }

  /**
   * Get the element at the specified coordinates.
   *
   * @param row The row coordinate.
   * @param col The column coordinate.
   * @return The element at the specified coordinates.
   */
  public T getElement(int row, int col) {
    return field[row][col];
  }

  /**
   * Set the element at the specified coordinates.
   *
   * @param row The row coordinate.
   * @param col The column coordinate.
   * @param val The value to set.
   */
  public void setElement(int row, int col, T val) {
    field[row][col] = val;
  }

  /**
   * Copy the elements of this discrete field into another discrete field.
   *
   * @param otherDiscreteField The discrete field to copy elements into.
   * @return A new discrete field with the elements copied from this discrete field.
   */
  public DiscreteField<T> copiedInto(DiscreteField<T> otherDiscreteField) {
    // TODO: Does this really need to be a method?
    // Copies elements into first copy of the otherDiscreteField, not necessarily of the same size.
    // If this matrix is smaller than the otherDiscreteField, the other elements in the otherDiscreteField are unbothered.
    // If this matrix is larger than the otherDiscreteField, the surplus elements are ignored.

    otherDiscreteField = new DiscreteField<>(otherDiscreteField);

    for (int row = 0; row < Math.min(height, otherDiscreteField.height); row++) {
      for (int col = 0; col < Math.min(width, otherDiscreteField.width); col++) {
        otherDiscreteField.setElement(row, col, getElement(row, col));
      }
    }
    return otherDiscreteField;
  }

  /**
   * Convert the discrete field to a stream of its elements.
   *
   * @return A stream containing all elements of the matrix.
   */
  public Stream<T> asStream() {
    return Arrays.stream(field).flatMap(Arrays::stream);
  }

  /**
   * Get all groups of coordinates that form 1x1 squares in the matrix.
   *
   * @return A list of arrays, each containing four coordinate pairs that form a square.
   */
  @SuppressWarnings("unchecked")
  private ArrayList<Pair<Integer, Integer>[]> getAllSquareCoordGroups() {
    // Returns a list of Pair<Integer, Integer> arrays, each containing four coordinates that in the matrix forms a
    // 1x1 square.
    // Each Pair<Integer, Integer> array describes squares in clockwise order, starting with the top left corner

    ArrayList<Pair<Integer, Integer>[]> result = new ArrayList<>();
    for (int row = 0; row < height - 1; row++) {
      for (int col = 0; col < width - 1; col++) {
        Pair<Integer, Integer>[] squareVertices = new Pair[]{
                new Pair<>(col, row),
                new Pair<>(col + 1, row),
                new Pair<>(col + 1, row + 1),
                new Pair<>(col, row + 1)
        };

        result.add(squareVertices);
      }
    }
    return result;
  }

  /**
   * Get all groups of coordinates that form triangles in the matrix.
   *
   * @return A list of arrays, each containing three coordinate pairs that form a triangle.
   */
  @SuppressWarnings("unchecked")
  public ArrayList<Pair<Integer, Integer>[]> getAllTriangleCoordGroups() {
        /*
        Returns a list of Pair<Integer, Integer> arrays, each containing three elements that in the matrix forms a
        triangle, laid out as follows:
        __________
        | /| /| /| ...
        |/_|/_|/_|
        | /| /| /| ...
        |/_|/_|/_|
            :
            :
         */

    ArrayList<Pair<Integer, Integer>[]> result = new ArrayList<>();

    ArrayList<Pair<Integer, Integer>[]> squareCoordGroups = getAllSquareCoordGroups();

    for (Pair<Integer, Integer>[] square : squareCoordGroups) {
      Pair<Integer, Integer>[] upperTriangleCoordGroup = new Pair[]{square[0], square[1], square[3]};
      Pair<Integer, Integer>[] lowerTriangleCoordGroup = new Pair[]{square[1], square[2], square[3]};
      result.add(upperTriangleCoordGroup);
      result.add(lowerTriangleCoordGroup);
    }

    return result;
  }
}

package com.github.raphaellith.maths;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Stream;

/**
 * An interface for rectangular grid-like homogenous data structures.
 * Each grid element holds a data value of the same type T.
 *
 * @param <T> the data type of grid elements.
 */
public interface Gridlike<T> {
  int getWidth();
  int getHeight();

  /**
   * Returns the element at the specified coordinates.
   *
   * @param row The row coordinate.
   * @param col The column coordinate.
   * @return The element at the specified coordinates.
   */
  T getElement(int row, int col);

  /**
   * Sets the element at the specified coordinates.
   *
   * @param row The row coordinate.
   * @param col The column coordinate.
   * @param val The value to set.
   */
  void setElement(int row, int col, T val);

  /**
   * Checks if the given indices form valid coordinates which are not out of bounds in this grid.
   *
   * @param row The row coordinate.
   * @param col The column coordinate.
   * @return True if the coordinates are not out of bounds, false otherwise.
   */
  default boolean isValidCoordinates(int row, int col) {
    return row >= 0 && row < getHeight() && col >= 0 && col < getWidth();
  }

  /**
   * Checks if this grid-like structure has the same dimensions as another grid-like structure.
   * This requires both structures to have the same width and height.
   *
   *  @param otherGridlike The other grid-like structure to compare with.
   * @return True if both grid-like structures have the same width and height, false otherwise.
   */
  default <T2> boolean hasSameDimensionsAs(Gridlike<T2> otherGridlike) {
    return getWidth() == otherGridlike.getWidth() && getHeight() == otherGridlike.getHeight();
  }

  /**
   * Returns the elements of the n-th row as a list.
   *
   * @param row The row index.
   * @return A list containing the elements of the n-th row.
   */
  default ArrayList<T> getNthRow(int row) {
    int rowLength = getWidth();
    ArrayList<T> rowArray = new ArrayList<>();

    for (int col = 0; col < rowLength; col++) {
      rowArray.add(getElement(row, col));
    }
    return rowArray;
  }

  /**
   * Returns the elements of the n-th column as a list.
   *
   * @param col The column index.
   * @return A list containing the elements of the n-th column.
   */
  default ArrayList<T> getNthColumn(int col) {
    int colLength = getHeight();
    ArrayList<T> colArray = new ArrayList<>();

    for (int row = 0; row < colLength; row++) {
      colArray.add(getElement(row, col));
    }
    return colArray;
  }

  /**
   * Returns the upward, downward, leftward and rightward neighbors of the element at the specified coordinates.
   *
   * @param row The row coordinate.
   * @param col The column coordinate.
   * @return A list of neighboring elements.
   */
  default List<T> getNeighboursOfElementAt(int row, int col) {
    return Stream.of(
                    new Pair<>(row + 1, col + 1),
                    new Pair<>(row - 1, col + 1),
                    new Pair<>(row + 1, col - 1),
                    new Pair<>(row - 1, col - 1)
            )
            .filter(pair -> isValidCoordinates(pair.first(), pair.second()))
            .map(pair -> getElement(pair.first(), pair.second()))
            .toList();
  }

  /**
   * Returns all groups of coordinates that form 1x1 squares in the matrix.
   *
   * @return A list of arrays, each containing four coordinate pairs that form a square.
   */
  @SuppressWarnings("unchecked")
  default ArrayList<Pair<Integer, Integer>[]> getAllSquareCoordGroups() {
    // Returns a list of Pair<Integer, Integer> arrays, each containing four coordinates that in the matrix forms a
    // 1x1 square.
    // Each Pair<Integer, Integer> array describes squares in clockwise order, starting with the top left corner
    
    int width = getWidth();
    int height = getHeight();
    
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
   * Returns all groups of coordinates that form triangles in the matrix.
   *
   * @return A list of arrays, each containing three coordinate pairs that form a triangle.
   */
  @SuppressWarnings("unchecked")
  default ArrayList<Pair<Integer, Integer>[]> getAllTriangleCoordGroups() {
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

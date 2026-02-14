package com.github.raphaellith.maths;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Stream;

/**
 * An interface representing a rectangular grid-like homogenous data structure,
 * where each grid element holds a data value of type T.
 *
 * @param <T> the data type of grid elements.
 */
public interface Gridlike<T> {
  int getWidth();
  int getHeight();

  /**
   * Get the element at the specified coordinates.
   *
   * @param row The row coordinate.
   * @param col The column coordinate.
   * @return The element at the specified coordinates.
   */
  T getElement(int row, int col);

  /**
   * Set the element at the specified coordinates.
   *
   * @param row The row coordinate.
   * @param col The column coordinate.
   * @param val The value to set.
   */
  void setElement(int row, int col, T val);

  /**
   * Check if the given indices form valid coordinates (i.e. not out of bounds) in the grid.
   *
   * @param row The row coordinate.
   * @param col The column coordinate.
   * @return True if the coordinates are not out of bounds, false otherwise.
   */
  default boolean isValidCoordinates(int row, int col) {
    return row >= 0 && row < getHeight() && col >= 0 && col < getWidth();
  }

  /**
   * Check if this grid-like structure has the same shape as another grid-like structure (i.e. same width and height).
   *
   *  @param otherGridlike The other grid-like structure to compare with.
   * @return True if both grid-like structures have the same width and height, false otherwise.
   */
  default <T2> boolean hasSameShapeAs(Gridlike<T2> otherGridlike) {
    return getWidth() == otherGridlike.getWidth() && getHeight() == otherGridlike.getHeight();
  }

  /**
   * Get the elements of the n-th row as a list.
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
   * Get the elements of the n-th column as a list.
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
   * Get the neighbors of the element at the specified coordinates (above, below, left, right).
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
   * Get all groups of coordinates that form 1x1 squares in the matrix.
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
   * Get all groups of coordinates that form triangles in the matrix.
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

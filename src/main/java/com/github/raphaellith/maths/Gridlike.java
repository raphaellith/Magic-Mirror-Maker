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
  default List<T> getNthRow(int row) {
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
  default List<T> getNthColumn(int col) {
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
}

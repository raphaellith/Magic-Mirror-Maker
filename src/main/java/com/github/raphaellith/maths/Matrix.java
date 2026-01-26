package com.github.raphaellith.maths;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.function.BiFunction;
import java.util.function.Function;
import java.util.stream.Stream;

/**
 * A generic matrix class that supports various operations such as mapping, zipping, and retrieving neighbors.
 *
 * @param <T> The type of elements stored in the matrix.
 */
public class Matrix<T> {
    protected final int width;
    protected final int height;
    protected final T[][] matrix;

    @SuppressWarnings("unchecked")
    public Matrix(int width, int height) {
        this.width = width;
        this.height = height;
        this.matrix = (T[][]) new Object[width][height];
    }

    public Matrix(Matrix<T> m) {
        this(m.width, m.height);
        for (int y = 0; y < height; y++) {
            for (int x = 0; x < width; x++) {
                matrix[y][x] = m.getElement(x, y);
            }
        }
    }

    @Override
    public String toString() {
        StringBuilder result = new StringBuilder("[\n");
        for (int y = 0; y < height; y++) {
            for (int x = 0; x < width; x++) {
                result.append(getElement(x, y));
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
     * Check if the given indices are valid for this matrix.
     *
     * @param x The x index.
     * @param y The y index.
     * @return True if the indices are valid, false otherwise.
     */
    public boolean validIndices(int x, int y) {
        return 0 <= x && x < width && 0 <= y && y < height;
    }

    /**
     * Check if this matrix has the same shape as another matrix.
     *
     * @param otherMatrix The other matrix to compare with.
     * @param <T2> The type of elements in the other matrix.
     * @return True if both matrices have the same width and height, false otherwise.
     */
    public <T2> boolean hasSameShapeAs(Matrix<T2> otherMatrix) {
        return width == otherMatrix.width && height == otherMatrix.height;
    }

    /**
     * Apply a mapping function to each element of the matrix and return a new matrix with the results.
     *
     * @param func The mapping function to apply.
     * @param <R> The type of elements in the resulting matrix.
     * @return A new matrix containing the mapped elements.
     */
    public <R> Matrix<R> getMapped(Function<T, R> func) {
        Matrix<R> result = new Matrix<>(width, height);
        for (int y = 0; y < height; y++) {
            for (int x = 0; x < width; x++) {
                result.setElement(x, y, func.apply(matrix[y][x]));
            }
        }
        return result;
    }

    /**
     * Combine this matrix with another matrix using a binary function and return a new matrix with the results.
     *
     * @param otherMatrix The other matrix to combine with.
     * @param func The binary function to apply to corresponding elements.
     * @param <T2> The type of elements in the other matrix.
     * @param <R> The type of elements in the resulting matrix.
     * @return A new matrix containing the results of the binary function.
     * @throws Exception If the matrices do not have the same shape.
     */
    public <T2, R> Matrix<R> getZippedWith(Matrix<T2> otherMatrix, BiFunction<T, T2, R> func) throws Exception {
        if (!hasSameShapeAs(otherMatrix)) {
            throw new Exception("Cannot perform zip operation on matrices of different sizes");
        }

        Matrix<R> result = new Matrix<>(width, height);

        for (int y = 0; y < height; y++) {
            for (int x = 0; x < width; x++) {
                R funcOutput = func.apply(getElement(x, y), otherMatrix.getElement(x, y));
                result.setElement(x, y, funcOutput);
            }
        }

        return result;
    }

    /**
     * Get the element at the specified coordinates.
     *
     * @param x The x coordinate.
     * @param y The y coordinate.
     * @return The element at the specified coordinates.
     */
    public T getElement(int x, int y) {
        return matrix[y][x];
    }

    /**
     * Set the element at the specified coordinates.
     *
     * @param x The x coordinate.
     * @param y The y coordinate.
     * @param val The value to set.
     */
    public void setElement(int x, int y, T val) {
        matrix[y][x] = val;
    }

    /**
     * Get the neighbors of the element at the specified coordinates (up, down, left, right).
     *
     * @param x The x coordinate.
     * @param y The y coordinate.
     * @return A list of neighboring elements.
     */
    public List<T> getNeighboursOfElementAt(int x, int y) {
        return Stream.of(
                new Pair<>(x + 1, y),
                new Pair<>(x, y + 1),
                new Pair<>(x - 1, y),
                new Pair<>(x, y - 1)
        )
                .filter(pair -> validIndices(pair.first(), pair.second()))
                .map(pair -> getElement(pair.first(), pair.second()))
                .toList();
    }

    /**
     * Copy the elements of this matrix into another matrix.
     *
     * @param otherMatrix The matrix to copy elements into.
     * @return A new matrix with the elements copied from this matrix.
     */
    public Matrix<T> copiedInto(Matrix<T> otherMatrix) {
        // Copies elements into first copy of the otherMatrix, not necessarily of the same size.
        // If this matrix is smaller than the otherMatrix, the other elements in the otherMatrix are unbothered.
        // If this matrix is larger than the otherMatrix, the surplus elements are ignored.

        otherMatrix = new Matrix<>(otherMatrix);

        for (int y = 0; y < Math.min(height, otherMatrix.height); y++) {
            for (int x = 0; x < Math.min(width, otherMatrix.width); x++) {
                otherMatrix.setElement(x, y, getElement(x, y));
            }
        }
        return otherMatrix;
    }

    /**
     * Convert the matrix to a stream of its elements.
     *
     * @return A stream containing all elements of the matrix.
     */
    public Stream<T> asStream() {
        return Arrays.stream(matrix).flatMap(Arrays::stream);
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
        for (int y = 0; y < height - 1; y++) {
            for (int x = 0; x < width - 1; x++) {
                Pair<Integer, Integer>[] squareVertices = new Pair[] {
                        new Pair<>(x, y),
                        new Pair<>(x+1, y),
                        new Pair<>(x+1, y+1),
                        new Pair<>(x, y+1)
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
            Pair<Integer, Integer>[] upperTriangleCoordGroup = new Pair[] {square[0], square[1], square[3]};
            Pair<Integer, Integer>[] lowerTriangleCoordGroup = new Pair[] {square[1], square[2], square[3]};
            result.add(upperTriangleCoordGroup);
            result.add(lowerTriangleCoordGroup);
        }

        return result;
    }
}

package com.github.raphaellith.maths;

import com.github.raphaellith.filehandlers.ExportableToCSV;
import com.github.raphaellith.filehandlers.ImageHandler;

import java.awt.image.BufferedImage;
import java.io.BufferedReader;
import java.io.FileReader;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.stream.DoubleStream;

/**
 * A class representing a scalar field as a matrix of Double values.
 * Provides methods for various operations such as addition, subtraction,
 * scaling, and exporting to CSV format.
 */
public class ScalarField extends DiscreteField<Double> implements ExportableToCSV {
  public ScalarField(int width, int height) {
    super(width, height);

    // Initialise all elements to the double 0.0
    for (int x = 0; x < width; x++) {
      for (int y = 0; y < height; y++) {
        setElement(x, y, 0d);
      }
    }
  }

  public ScalarField(DiscreteField<Double> matrix) {
    super(matrix.width, matrix.height);
    for (int row = 0; row < height; row++) {
      for (int col = 0; col < width; col++) {
        setElement(row, col, matrix.getElement(row, col));
      }
    }
  }

  public ScalarField(BufferedImage img) {  // Image file
    super(img.getWidth(), img.getHeight());

    for (int row = 0; row < height; row++) {
      for (int col = 0; col < width; col++) {
        int color = img.getRGB(col, row);
        setElement(row, col, (double) ImageHandler.toGreyscaleValue(color));
      }
    }
  }

  public ScalarField(String csvFileName) throws Exception {
    this(getMatrixOfDoublesFromCSVFile(csvFileName));
  }

  private static DiscreteField<Double> getMatrixOfDoublesFromCSVFile(String csvFileName) throws Exception {
    BufferedReader reader = new BufferedReader(new FileReader(csvFileName));

    // Create first tempMatrix (not of class Matrix) that is resizable; read elements from CSV file
    ArrayList<double[]> tempMatrix = new ArrayList<>();
    String line;
    while ((line = reader.readLine()) != null) {
      double[] newRow = Arrays.stream(line.split(",")).mapToDouble(Double::valueOf).toArray();
      if (!tempMatrix.isEmpty() && tempMatrix.getFirst().length != newRow.length) {
        throw new Exception("Scalar field cannot be read from CSV as the row lengths are inconsistent");
      }
      tempMatrix.add(newRow);
    }

    // Convert ArrayList to actual Matrix object
    DiscreteField<Double> matrix = new DiscreteField<>(tempMatrix.getFirst().length, tempMatrix.size());
    for (int row = 0; row < matrix.height; row++) {
      for (int col = 0; col < matrix.width; col++) {
        matrix.setElement(row, col, tempMatrix.get(row)[col]);
      }
    }
    return matrix;
  }

  public static ScalarField filledWith(int width, int height, double val) {
    ScalarField result = new ScalarField(width, height);
    for (int row = 0; row < height; row++) {
      for (int col = 0; col < width; col++) {
        result.setElement(col, row, val);
      }
    }
    return result;
  }

  public DoubleStream asDoubleStream() {
    return asStream().mapToDouble(Double::doubleValue);
  }

  public double getSum() {
    return asDoubleStream().sum();
  }

  public ScalarField plus(ScalarField s) throws Exception {
    return new ScalarField(zipWith(s, Double::sum));
  }

  public ScalarField minus(ScalarField s) throws Exception {
    return new ScalarField(zipWith(s, (a, b) -> a - b));
  }

  public ScalarField times(double factor) {
    return new ScalarField(map(x -> x * factor));
  }

  public ScalarField divideBy(double divisor) {
    return times(1 / divisor);
  }

  @Override
  public String toCSVString() {
    // Displays doubles row by row
    StringBuilder result = new StringBuilder();

    for (int row = 0; row < height; row++) {
      for (int col = 0; col < width; col++) {
        result.append(getElement(col, row));
        if (col != width - 1) {
          result.append(", ");
        }
      }
      result.append('\n');
    }

    return result.toString();
  }
}

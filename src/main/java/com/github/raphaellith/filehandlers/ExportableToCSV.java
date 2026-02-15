package com.github.raphaellith.filehandlers;

import java.io.*;

/**
 * Interface for classes that can be exported to CSV format.
 */
public interface ExportableToCSV {
  /**
   * Converts the object to a CSV string representation.
   *
   * @return A string in CSV format.
   */
  String toCSVString();

  /**
   * Exports the object to a CSV file.
   *
   * @param fileName The name of the file to export to.
   */
  default void exportToCSV(String fileName) {
    try (FileWriter writer = new FileWriter(fileName)) {
      writer.write(toCSVString());
    } catch (IOException e) {
      e.printStackTrace();
    }
  }
}

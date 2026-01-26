package com.github.raphaellith.filehandlers;

import java.io.FileWriter;
import java.io.IOException;

/**
 * Utility class to build and export 3D object files in .obj format.
 */
public class ObjectFileBuilder {
    private final StringBuilder fileContentBuilder;
//    private int numOfVertices;

    public ObjectFileBuilder() {
        fileContentBuilder = new StringBuilder();
//        numOfVertices = 0;
    }

    /**
     * Add a new line to the file content.
     */
    public void addNewLine() {
        fileContentBuilder.append('\n');
    }

    /**
     * Add multiple new lines to the file content.
     *
     * @param numOfNewLines The number of new lines to add.
     */
    public void addNewLines(int numOfNewLines) {
        fileContentBuilder.append("\n".repeat(Math.max(0, numOfNewLines)));
    }

    /**
     * Add a comment line to the file content.
     *
     * @param comment The comment text.
     */
    public void addCommentLine(String comment) {
        fileContentBuilder.append("# ");
        fileContentBuilder.append(comment);
        addNewLine();
    }

    /**
     * Add a vertex to the object file.
     *
     * @param x The x-coordinate of the vertex.
     * @param y The y-coordinate of the vertex.
     * @param z The z-coordinate of the vertex.
     */
    public void addVertex(double x, double y, double z) {
        fileContentBuilder.append("v ");
        fileContentBuilder.append(x);
        fileContentBuilder.append(" ");
        fileContentBuilder.append(y);
        fileContentBuilder.append(" ");
        fileContentBuilder.append(z);
        addNewLine();

//        return ++numOfVertices;
    }

    /**
     * Add a face to the object file.
     *
     * @param vertexIndices An array of vertex indices that make up the face.
     */
    public void addFace(int[] vertexIndices) {
        fileContentBuilder.append("f");
        for (int index: vertexIndices) {
            fileContentBuilder.append(" ");
            fileContentBuilder.append(index);
        }
        addNewLine();
    }

    /**
     * Export the built object file content to a .obj file.
     *
     * @param fileName The name of the output .obj file.
     */
    public void export(String fileName) {
        String fileContent = fileContentBuilder.toString();
        try (FileWriter writer = new FileWriter(fileName)) {
            writer.write(fileContent);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}

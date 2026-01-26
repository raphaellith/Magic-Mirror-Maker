package com.github.raphaellith;

import java.io.FileWriter;
import java.io.IOException;

public class ObjectFileBuilder {
    private final StringBuilder fileContentBuilder;
//    private int numOfVertices;

    public ObjectFileBuilder() {
        fileContentBuilder = new StringBuilder();
//        numOfVertices = 0;
    }

    public void addNewLine() {
        fileContentBuilder.append('\n');
    }
    
    public void addNewLines(int numOfNewLines) {
        fileContentBuilder.append("\n".repeat(Math.max(0, numOfNewLines)));
    }
    
    public void addCommentLine(String comment) {
        fileContentBuilder.append("# ");
        fileContentBuilder.append(comment);
        addNewLine();
    }
    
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

    public void addFace(int[] vertexIndices) {
        fileContentBuilder.append("f");
        for (int index: vertexIndices) {
            fileContentBuilder.append(" ");
            fileContentBuilder.append(index);
        }
        addNewLine();
    }

    public void export(String fileName) {
        String fileContent = fileContentBuilder.toString();
        try (FileWriter writer = new FileWriter(fileName)) {
            writer.write(fileContent);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}

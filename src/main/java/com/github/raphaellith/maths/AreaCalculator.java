package com.github.raphaellith.maths;

import java.util.ArrayList;

/**
 * Utility class to calculate the area of a polygon given its vertices.
 */
public class AreaCalculator {
    /**
     * Calculate the area of a polygon using the shoelace formula.
     *
     * @param vertices An ArrayList of Vector2D objects representing the vertices of the polygon in clockwise or anticlockwise order.
     * @return The area of the polygon.
     */
    public static double getPolygonArea(ArrayList<Vector2D> vertices) {
        // Shoelace formula
        int numOfVertices = vertices.size();

        double area = 0;

        for (int i = 0; i < numOfVertices; i++) {
            int j = (i + 1) % numOfVertices;

            Vector2D currVertex = vertices.get(i);
            Vector2D nextVertex = vertices.get(j);

            area += currVertex.getX() * nextVertex.getY() - currVertex.getY() * nextVertex.getX();
        }

        area /= 2;

        return Math.abs(area);
    }
}

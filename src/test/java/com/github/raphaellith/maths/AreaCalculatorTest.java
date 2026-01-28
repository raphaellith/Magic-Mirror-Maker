package com.github.raphaellith.maths;

import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.Collections;

import static org.junit.jupiter.api.Assertions.*;

class AreaCalculatorTest {
  @Test
  void areaShouldBeCorrectlyCalculatedForRectangleWithVerticesListedInEitherDirection() {
    ArrayList<Vector2D> vertices = new ArrayList<>();
    vertices.add(new Vector2D(0, 0));
    vertices.add(new Vector2D(4, 0));
    vertices.add(new Vector2D(4, 3));
    vertices.add(new Vector2D(0, 3));

    double areaForAnticlockwiseVertices = AreaCalculator.getPolygonArea(vertices);
    Collections.reverse(vertices);
    double areaForClockwiseVertices = AreaCalculator.getPolygonArea(vertices);
    assertEquals(12.0, areaForClockwiseVertices);
    assertEquals(12.0, areaForAnticlockwiseVertices);
  }

  @Test
  void areaShouldBeCorrectlyCalculatedForTriangleWithVerticesListedInEitherDirection() {
    ArrayList<Vector2D> vertices = new ArrayList<>();
    vertices.add(new Vector2D(0, 0));
    vertices.add(new Vector2D(4, 0));
    vertices.add(new Vector2D(2, 3));

    double areaForAnticlockwiseVertices = AreaCalculator.getPolygonArea(vertices);
    Collections.reverse(vertices);
    double areaForClockwiseVertices = AreaCalculator.getPolygonArea(vertices);
    assertEquals(6.0, areaForClockwiseVertices);
    assertEquals(6.0, areaForAnticlockwiseVertices);
  }

  @Test
  void areaShouldBeZeroForDegeneratePolygon() {
    ArrayList<Vector2D> vertices = new ArrayList<>();
    vertices.add(new Vector2D(0, 0));
    vertices.add(new Vector2D(4, 0));
    vertices.add(new Vector2D(2, 0));

    double area = AreaCalculator.getPolygonArea(vertices);
    assertEquals(0.0, area);
  }

  @Test
  void areaShouldBeCorrectlyCalculatedForConcavePolygon() {
    ArrayList<Vector2D> vertices = new ArrayList<>();
    vertices.add(new Vector2D(0, 0));
    vertices.add(new Vector2D(4, 0));
    vertices.add(new Vector2D(4, 4));
    vertices.add(new Vector2D(2, 2));
    vertices.add(new Vector2D(0, 4));

    double area = AreaCalculator.getPolygonArea(vertices);
    assertEquals(12.0, area);
  }

  @Test
  void areaShouldBeZeroForEmptyPolygon() {
    ArrayList<Vector2D> vertices = new ArrayList<>();

    double area = AreaCalculator.getPolygonArea(vertices);
    assertEquals(0.0, area);
  }
}
package edu.tric.danielyoo.Shared;

import javafx.scene.paint.Color;

//Using enum for shapes so it can be shared across both model + view, simple to get where it should be + the color
public enum Shape {
    O(new Vector2[]{new Vector2(0, 0), new Vector2(-1, 0), new Vector2(0, -1), new Vector2(-1, -1)}, Color.GOLD, "O"),
    L(new Vector2[]{new Vector2(0, 0), new Vector2(-1, 0), new Vector2(1, 0), new Vector2(1, -1)}, Color.RED, "L"),
    J(new Vector2[]{new Vector2(0, 0), new Vector2(-1, 0), new Vector2(1, 0), new Vector2(-1, -1)}, Color.BLUE, "J"),
    I(new Vector2[]{new Vector2(-1, 0), new Vector2(0, 0), new Vector2(1, 0), new Vector2(-2, 0)}, Color.CYAN, "I"),
    T(new Vector2[]{new Vector2(0, 0), new Vector2(-1, 0), new Vector2(1, 0), new Vector2(0, -1)}, Color.MAGENTA, "T"),
    S(new Vector2[]{new Vector2(0, 0), new Vector2(-1, 0), new Vector2(0, -1), new Vector2(1, -1)}, Color.ORANGE, "S"),
    Z(new Vector2[]{new Vector2(0, 0), new Vector2(0, -1), new Vector2(-1, -1), new Vector2(1, 0)}, Color.GREEN, "Z");

    private Vector2[] coordinates;
    private Color color;
    private String name;

    Shape(Vector2[] coordinates, Color color, String name) {
        this.coordinates = coordinates;
        this.color = color;
        this.name = name;
    }

    public Vector2[] getCoordinates() {
        return coordinates;
    }

    public Color getColor() {
        return color;
    }

    public String getName() {
        return name;
    }
}

package edu.tric.danielyoo.Shared;

import javafx.scene.paint.Color;

//Using enum for shapes so it can be shared across both model + view, simple to get where it should be + the color
public enum Shape {
    O(new Vector2[]{new Vector2(0, 0), new Vector2(-1, 0), new Vector2(0, 1), new Vector2(-1, 1)}, Color.GOLD),
    L(new Vector2[]{new Vector2(0, 0), new Vector2(-1, 0), new Vector2(1, 0), new Vector2(1, -1)}, Color.RED),
    J(new Vector2[]{new Vector2(0, 0), new Vector2(-1, 0), new Vector2(1, 0), new Vector2(-1, -1)}, Color.BLUE),
    I(new Vector2[]{new Vector2(-1, 0), new Vector2(0, 0), new Vector2(1, 0), new Vector2(-2, 0)}, Color.CYAN),
    T(new Vector2[]{new Vector2(0, 0), new Vector2(-1, 0), new Vector2(1, 0), new Vector2(0, -1)}, Color.MAGENTA),
    S(new Vector2[]{new Vector2(0, 0), new Vector2(-1, 0), new Vector2(0, -1), new Vector2(1, -1)}, Color.ORANGE),
    Z(new Vector2[]{new Vector2(0, 0), new Vector2(0, -1), new Vector2(-1, -1), new Vector2(1, 0)}, Color.GREEN);

    private Vector2[] coordinates;
    private Color color;

    Shape(Vector2[] coordinates, Color color) {
        this.coordinates = coordinates;
        this.color = color;
    }

public Vector2[] getCoordinates() {
        return coordinates;
    }

    public Color getColor() {
        return color;
    }
}

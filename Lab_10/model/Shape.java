package model;

import util.Localization;
import java.util.Locale;

public abstract class Shape implements Drawable {

    private String shapeColor;

    public Shape(String shapeColor) {
        this.shapeColor = shapeColor;
    }

    public String getShapeColor() {
        return shapeColor;
    }

    public abstract double calcArea();

    @Override
    public String toString() {
        String colorKey = "color."
                + shapeColor.toLowerCase(Locale.ROOT);

        return Localization.get("shape.color") + ": "
                + Localization.get(colorKey);
    }
}
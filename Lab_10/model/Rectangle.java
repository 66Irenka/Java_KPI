package model;

import util.Localization;

public class Rectangle extends Shape {

    private double width;
    private double height;

    public Rectangle(String shapeColor, double width, double height) {
        super(shapeColor);
        this.width = width;
        this.height = height;
    }

    @Override
    public double calcArea() {
        return width * height;
    }

    @Override
    public void draw() {
        System.out.println(this);
    }

    @Override
    public String toString() {
        return String.format(
                Localization.getLocale(),
                "%s: %s, %s = %.2f, %s = %.2f, %s = %.2f",
                Localization.get("shape.rectangle"),
                super.toString(),
                Localization.get("shape.width"), width,
                Localization.get("shape.height"), height,
                Localization.get("shape.area"), calcArea()
        );
    }
}
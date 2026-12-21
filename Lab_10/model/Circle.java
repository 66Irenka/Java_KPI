package model;

import util.Localization;

public class Circle extends Shape {

    private double radius;

    public Circle(String shapeColor, double radius) {
        super(shapeColor);
        this.radius = radius;
    }

    @Override
    public double calcArea() {
        return Math.PI * radius * radius;
    }

    @Override
    public void draw() {
        System.out.println(this);
    }

    @Override
    public String toString() {
        return String.format(
                Localization.getLocale(),
                "%s: %s, %s = %.2f, %s = %.2f",
                Localization.get("shape.circle"),
                super.toString(),
                Localization.get("shape.radius"), radius,
                Localization.get("shape.area"), calcArea()
        );
    }
}
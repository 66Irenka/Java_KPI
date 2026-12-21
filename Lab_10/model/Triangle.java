package model;

import util.Localization;

public class Triangle extends Shape {

    private double base;
    private double height;

    public Triangle(String shapeColor, double base, double height) {
        super(shapeColor);
        this.base = base;
        this.height = height;
    }

    @Override
    public double calcArea() {
        return 0.5 * base * height;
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
                Localization.get("shape.triangle"),
                super.toString(),
                Localization.get("shape.base"), base,
                Localization.get("shape.height"), height,
                Localization.get("shape.area"), calcArea()
        );
    }
}
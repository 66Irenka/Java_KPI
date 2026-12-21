package view;

import model.Shape;
import util.Localization;

public class ShapeView {

    public void printTitle(String title) {
        System.out.println("\n=== " + title + " ===");
    }

    public void printShapes(Shape[] shapes) {
        for (Shape shape : shapes) {
            shape.draw();
        }
    }

    public void printArea(String message, double area) {

        System.out.printf(
                Localization.getLocale(),
                "%s: %.2f%n",
                message,
                area
        );
    }
}
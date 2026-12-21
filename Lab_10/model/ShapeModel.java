package model;

import java.util.Arrays;
import java.util.Comparator;

public class ShapeModel {

    private Shape[] shapes = {
        new Rectangle("Red", 4, 5),
        new Rectangle("Blue", 3, 7),
        new Rectangle("Green", 6, 8),
        new Rectangle("Yellow", 2, 4),
        new Triangle("Red", 6, 4),
        new Triangle("Blue", 8, 5),
        new Triangle("Green", 10, 6),
        new Circle("Yellow", 3),
        new Circle("Red", 5),
        new Circle("Blue", 2)
    };

    public Shape[] getShapes() {
        return shapes;
    }

    
    public double getTotalArea() {
        double sum = 0;

        for (Shape shape : shapes) {
            sum += shape.calcArea();
        }

        return sum;
    }

    public double getAreaByType(Class<? extends Shape> type) {
        double sum = 0;

        for (Shape shape : shapes) {
            if (type.isInstance(shape)) {
                sum += shape.calcArea();
            }
        }

        return sum;
    }

    public void sortByArea() {
        Arrays.sort(shapes,
                Comparator.comparingDouble(Shape::calcArea));
    }

    public void sortByColor() {
        Arrays.sort(shapes,
                Comparator.comparing(Shape::getShapeColor));
    }
}
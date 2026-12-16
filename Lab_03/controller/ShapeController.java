package controller;

import model.ShapeModel;
import model.Rectangle;
import model.Triangle;
import model.Circle;
import view.ShapeView;

public class ShapeController {

    private ShapeModel model;
    private ShapeView view;

    public ShapeController(ShapeModel model, ShapeView view) {
        this.model = model;
        this.view = view;
    }

    public void run() {

        view.printTitle("Initial shapes");
        view.printShapes(model.getShapes());

        view.printTitle("Total area");
        view.printArea("All shapes", model.getTotalArea());

        view.printTitle("Area by shape type");
        view.printArea("Rectangles", 
                model.getAreaByType(Rectangle.class));
        view.printArea("Triangles", 
                model.getAreaByType(Triangle.class));
        view.printArea("Circles", 
                model.getAreaByType(Circle.class));

        model.sortByArea();
        view.printTitle("Sorted by area");
        view.printShapes(model.getShapes());

        model.sortByColor();
        view.printTitle("Sorted by color");
        view.printShapes(model.getShapes());
    }
}
package controller;

import model.ShapeModel;
import model.Rectangle;
import model.Triangle;
import model.Circle;
import view.ShapeView;
import util.LoggingConfig;
import util.Localization;

import java.util.logging.Logger;

public class ShapeController {

    private final ShapeModel model;
    private final ShapeView view;

    private static final Logger LOGGER =
            LoggingConfig.getLogger();

    public ShapeController(ShapeModel model, ShapeView view) {
        this.model = model;
        this.view = view;

        LOGGER.info("ShapeController initialized");
    }

    public void run() {

        LOGGER.info("Shape processing started");
        LOGGER.finest("Detailed diagnostic message");

        LOGGER.fine("Getting initial shapes");

        view.printTitle(Localization.get("shapes.initial"));
        view.printShapes(model.getShapes());

        LOGGER.info("Calculating total area");

        view.printTitle(Localization.get("shapes.total"));

        double totalArea = model.getTotalArea();

        view.printArea(
                Localization.get("shapes.all"), totalArea);

        LOGGER.info("Total area: " + totalArea);

        LOGGER.info("Calculating area by shape type");

        view.printTitle(Localization.get("shapes.by.type"));

        view.printArea(
                Localization.get("shapes.rectangles"),
                model.getAreaByType(Rectangle.class));

        view.printArea(
                Localization.get("shapes.triangles"),
                model.getAreaByType(Triangle.class));

        view.printArea(
                Localization.get("shapes.circles"),
                model.getAreaByType(Circle.class));

        LOGGER.fine("Sorting shapes by area");

        model.sortByArea();

        view.printTitle(
                Localization.get("shapes.sorted.area"));

        view.printShapes(model.getShapes());

        LOGGER.fine("Sorting shapes by color");

        model.sortByColor();

        view.printTitle(
                Localization.get("shapes.sorted.color"));

        view.printShapes(model.getShapes());

        LOGGER.info("Shape processing completed");
    }
}
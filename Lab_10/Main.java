import model.ShapeModel;
import view.ShapeView;
import controller.ShapeController;
import util.LoggingConfig;
import util.Localization;

import java.util.Scanner;
import java.util.logging.Logger;
import java.util.logging.Level;

public class Main {

    private static final Logger LOGGER =
            LoggingConfig.getLogger();

    public static void main(String[] args) {

        try (Scanner scanner = new Scanner(System.in)) {

            LoggingConfig.configure();
            LOGGER.info("Application started");

            while (true) {

                printMenu();

                String choice = scanner.nextLine().trim();

                switch (choice) {

                    case "1":
                        try {
                            LOGGER.info("Reflection started");
                            ReflectionDemo.run(scanner);
                            LOGGER.info("Reflection completed");
                        } catch (Exception e) {
                            LOGGER.log(Level.SEVERE,
                                    "Reflection error", e);
                            System.out.println(
                                    Localization.get("reflection.error"));
                        }
                        break;

                    case "2":
                        runShapes();
                        break;

                    case "3":
                        changeLanguage(scanner);
                        break;

                    case "0":
                        System.out.println(
                                Localization.get("app.finished"));
                        return;

                    default:
                        LOGGER.warning("Invalid menu option");
                        System.out.println(
                                Localization.get("menu.invalid"));
                }
            }

        } catch (Exception e) {

            LOGGER.log(Level.SEVERE,
                    "Application execution error", e);

        } finally {

            LOGGER.info("Application finished");
            LoggingConfig.close();
        }
    }

    private static void printMenu() {

        System.out.println("\n===== "
                + Localization.get("menu.title")
                + " =====");

        System.out.println("1. "
                + Localization.get("menu.reflection"));

        System.out.println("2. "
                + Localization.get("menu.shapes"));

        System.out.println("3. "
                + Localization.get("menu.language"));

        System.out.println("0. "
                + Localization.get("menu.exit"));

        System.out.print(
                Localization.get("menu.choice") + " ");
    }

    private static void runShapes() {

        try {

            LOGGER.info("MVC components initialization");

            ShapeModel model = new ShapeModel();
            ShapeView view = new ShapeView();

            ShapeController controller =
                    new ShapeController(model, view);

            controller.run();

            LOGGER.finest("FINEST demonstration");
            LOGGER.finer("FINER demonstration");
            LOGGER.fine("FINE demonstration");
            LOGGER.info("INFO demonstration");
            LOGGER.warning("WARNING demonstration");
            LOGGER.severe("SEVERE demonstration");

        } catch (Exception e) {

            LOGGER.log(Level.SEVERE,
                    "Shape processing error", e);

            System.out.println(
                    Localization.get("app.error"));
        }
    }

    private static void changeLanguage(Scanner scanner) {

        System.out.println("\n"
                + Localization.get("language.title"));

        System.out.println("1. "
                + Localization.get("language.english"));

        System.out.println("2. "
                + Localization.get("language.ukrainian"));

        System.out.print(
                Localization.get("menu.choice") + " ");

        String choice = scanner.nextLine().trim();

        switch (choice) {

            case "1":
                Localization.setLanguage("en");
                LOGGER.info("Language changed to English");
                break;

            case "2":
                Localization.setLanguage("uk");
                LOGGER.info("Language changed to Ukrainian");
                break;

            default:
                LOGGER.warning("Invalid language selection");
                System.out.println(
                        Localization.get("language.invalid"));
                return;
        }

        System.out.println(
                Localization.get("language.changed"));
    }
}
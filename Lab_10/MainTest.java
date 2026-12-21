import model.*;
import util.Localization;
import util.LoggingConfig;

import java.nio.file.Files;
import java.nio.file.Paths;
import java.nio.charset.StandardCharsets;
import java.util.logging.Logger;

public class MainTest {

    private static int passed = 0;
    private static int failed = 0;

    private static void check(String name, boolean condition) {

        if (condition) {
            passed++;
            System.out.println("[PASSED] " + name);
        } else {
            failed++;
            System.out.println("[FAILED] " + name);
        }
    }

    public static void main(String[] args) throws Exception {

        System.out.println("===== LAB 10 TESTS =====");

        testReflection();
        testLocalization();
        testShapes();
        testLogging();

        System.out.println("\n===== TEST SUMMARY =====");
        System.out.println("Total tests: " + (passed + failed));
        System.out.println("Passed: " + passed);
        System.out.println("Failed: " + failed);

        System.out.println("Test result: "
                + (failed == 0 ? "PASSED" : "FAILED"));

        if (failed > 0) {
            System.exit(1);
        }
    }

    private static void testReflection() throws Exception {

        System.out.println("\n--- Reflection tests ---");

        String literal = "Test literal";
        String backup = new String(literal.toCharArray());

        try {
            ReflectionDemo.changeString(literal, "Changed literal");

            check("String literal modification",
                    literal.equals("Changed literal"));
        } finally {
            ReflectionDemo.changeString(literal, backup);
        }

        check("String literal restoration",
                literal.equals("Test literal"));

        String input = new String("Hello Java");

        ReflectionDemo.changeString(input, "Reflection works");

        check("String object modification",
                input.equals("Reflection works"));

        String shortString = new String("A");

        ReflectionDemo.changeString(shortString, "Longer string");

        check("Replacement with longer string",
                shortString.equals("Longer string"));

        String longString = new String("Long original string");

        ReflectionDemo.changeString(longString, "OK");

        check("Replacement with shorter string",
                longString.equals("OK"));

        String unicode = new String("Hello");

        ReflectionDemo.changeString(unicode, "Привіт");

        check("Unicode string modification",
                unicode.equals("Привіт"));

        ReflectionDemo.changeString(unicode, "Java");

        check("Unicode to Latin replacement",
                unicode.equals("Java"));

        String empty = new String("Original");

        ReflectionDemo.changeString(empty, "");

        check("Replacement with empty string",
                empty.isEmpty());
    }

    private static void testLocalization() {

        System.out.println("\n--- Localization tests ---");

        Localization.setLanguage("en");

        check("English resource loading",
                Localization.get("menu.title")
                        .equals("MAIN MENU"));

        check("English locale",
                Localization.getLocale()
                        .getLanguage().equals("en"));

        check("English number formatting",
                String.format(Localization.getLocale(),
                        "%.2f", 28.27).equals("28.27"));

        Localization.setLanguage("uk");

        check("Ukrainian resource loading",
                Localization.get("menu.title")
                        .equals("ГОЛОВНЕ МЕНЮ"));

        check("Ukrainian locale",
                Localization.getLocale()
                        .getLanguage().equals("uk"));

        check("Ukrainian number formatting",
                String.format(Localization.getLocale(),
                        "%.2f", 28.27).equals("28,27"));

        check("Ukrainian color translation",
                Localization.get("color.red")
                        .equals("Червоний"));

        Localization.setLanguage("en");

        check("Language switching back to English",
                Localization.get("menu.title")
                        .equals("MAIN MENU"));
    }

    private static void testShapes() {

        System.out.println("\n--- MVC tests ---");

        ShapeModel model = new ShapeModel();

        check("Initial shape count",
                model.getShapes().length == 10);

        check("Rectangle area",
                new Rectangle("Red", 4, 5).calcArea() == 20.0);

        check("Triangle area",
                new Triangle("Blue", 8, 5).calcArea() == 20.0);

        check("Circle area",
                Math.abs(new Circle("Red", 2).calcArea()
                        - 4 * Math.PI) < 0.000001);

        check("Total shape area",
                Math.abs(model.getTotalArea()
                        - 278.38052083641213) < 0.000001);

        check("Total rectangle area",
                model.getAreaByType(Rectangle.class) == 97.0);

        check("Total triangle area",
                model.getAreaByType(Triangle.class) == 62.0);

        check("Total circle area",
                Math.abs(model.getAreaByType(Circle.class)
                        - 38 * Math.PI) < 0.000001);

        model.sortByArea();

        Shape[] shapes = model.getShapes();
        boolean sortedByArea = true;

        for (int i = 1; i < shapes.length; i++) {
            if (shapes[i - 1].calcArea() > shapes[i].calcArea()) {
                sortedByArea = false;
            }
        }

        check("Sorting by area", sortedByArea);

        model.sortByColor();

        shapes = model.getShapes();
        boolean sortedByColor = true;

        for (int i = 1; i < shapes.length; i++) {
            if (shapes[i - 1].getShapeColor()
                    .compareTo(shapes[i].getShapeColor()) > 0) {

                sortedByColor = false;
            }
        }

        check("Sorting by color", sortedByColor);

        Localization.setLanguage("en");

        Rectangle rectangle = new Rectangle("Red", 4, 5);

        check("English shape localization",
                rectangle.toString().contains("Rectangle")
                        && rectangle.toString().contains("Red"));

        Localization.setLanguage("uk");

        check("Ukrainian shape localization",
                rectangle.toString().contains("Прямокутник")
                        && rectangle.toString().contains("Червоний"));

        Localization.setLanguage("en");
    }

    private static void testLogging() throws Exception {

        System.out.println("\n--- Logging tests ---");

        String marker = "TEST_" + System.nanoTime();

        try {

            LoggingConfig.configure();

            Logger logger = LoggingConfig.getLogger();

            logger.finest(marker + "_FINEST");
            logger.finer(marker + "_FINER");
            logger.fine(marker + "_FINE");
            logger.info(marker + "_INFO");
            logger.warning(marker + "_WARNING");
            logger.severe(marker + "_SEVERE");

        } finally {
            LoggingConfig.close();
        }

        check("Log file exists",
                Files.exists(Paths.get("logs/application.log")));

        String content = new String(
                Files.readAllBytes(Paths.get("logs/application.log")),
                StandardCharsets.UTF_8);

        check("FINEST level filtered",
                !content.contains(marker + "_FINEST"));

        check("FINER level filtered",
                !content.contains(marker + "_FINER"));

        check("FINE level recorded",
                content.contains(marker + "_FINE"));

        check("INFO level recorded",
                content.contains(marker + "_INFO"));

        check("WARNING level recorded",
                content.contains(marker + "_WARNING"));

        check("SEVERE level recorded",
                content.contains(marker + "_SEVERE"));
    }
}
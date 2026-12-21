package util;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.logging.*;

public class LoggingConfig {

    private static final Logger LOGGER =
            Logger.getLogger("Lab10");

    public static Logger configure() throws IOException {

        LOGGER.setUseParentHandlers(false);
        LOGGER.setLevel(Level.FINE);

        for (Handler handler : LOGGER.getHandlers()) {
            LOGGER.removeHandler(handler);
            handler.close();
        }

        ConsoleHandler consoleHandler = new ConsoleHandler();
        consoleHandler.setLevel(Level.WARNING);
        consoleHandler.setFormatter(new SimpleFormatter());
        consoleHandler.setEncoding("UTF-8");

         Files.createDirectories(Paths.get("logs"));

        FileHandler fileHandler =
                new FileHandler("logs/application.log", true);

        fileHandler.setLevel(Level.FINE);
        fileHandler.setFormatter(new SimpleFormatter());
        fileHandler.setEncoding("UTF-8");

        LOGGER.addHandler(consoleHandler);
        LOGGER.addHandler(fileHandler);

        return LOGGER;
    }

    public static Logger getLogger() {
        return LOGGER;
    }

    public static void close() {
        for (Handler handler : LOGGER.getHandlers()) {
            handler.flush();
            handler.close();
            LOGGER.removeHandler(handler);
        }
    }
}
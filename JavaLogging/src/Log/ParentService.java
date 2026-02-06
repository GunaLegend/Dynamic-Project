package Log;

import java.io.IOException;
import java.util.logging.ConsoleHandler;
import java.util.logging.FileHandler;
import java.util.logging.Level;
import java.util.logging.Logger;
import java.util.logging.SimpleFormatter;

public class ParentService {

    protected static final Logger logger =
            Logger.getLogger("com.app");

    static {
        try {
            // Log level
            logger.setLevel(Level.INFO);

            // ---- Console Handler ----
            ConsoleHandler consoleHandler = new ConsoleHandler();
            consoleHandler.setLevel(Level.INFO);

            // ---- File Handler ----
            FileHandler fileHandler =
                    new FileHandler("app.log", true); // append=true
            fileHandler.setLevel(Level.INFO);

            // Formatter
            SimpleFormatter formatter = new SimpleFormatter();
            consoleHandler.setFormatter(formatter);
            fileHandler.setFormatter(formatter);

            // Attach handlers
            logger.addHandler(consoleHandler);
            logger.addHandler(fileHandler);

            // Disable root logger handlers
            logger.setUseParentHandlers(false);

        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public void parentMethod() {
        logger.info("ParentService: INFO log");
        logger.warning("ParentService: WARNING log");
    }
}

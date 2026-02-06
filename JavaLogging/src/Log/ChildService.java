package Log;

import java.util.logging.Logger;

public class ChildService extends ParentService {

    private static final Logger logger =
            Logger.getLogger("com.app.service");

    public void childMethod() {
        logger.info("ChildService: INFO log");
        logger.severe("ChildService: SEVERE log");
    }
}


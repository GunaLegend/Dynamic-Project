package JAVAEXTERNAL;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class ChildService extends ParentService {

    // Child logger (hierarchy by NAME)
    private static final Logger logger =
            LoggerFactory.getLogger("com.app.service");

    public void childMethod() {
        logger.info("ChildService INFO log");
        logger.error("ChildService ERROR log");
    }
}


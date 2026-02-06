package JAVAEXTERNAL;
//
//import org.slf4j.Logger;
//import org.slf4j.LoggerFactory;
//
//public class ParentService {
//
//    // Parent logger
//    protected static final Logger logger =
//            LoggerFactory.getLogger("com.app");
//
//    public void parentMethod() {
//        logger.info("ParentService INFO log");
//        logger.warn("ParentService WARN log");
//        logger.error("ParentService ERROR log");
//    }
//}

import ch.qos.logback.classic.Level;
import ch.qos.logback.classic.Logger;
import ch.qos.logback.classic.LoggerContext;
import ch.qos.logback.classic.encoder.PatternLayoutEncoder;
import ch.qos.logback.core.ConsoleAppender;
import ch.qos.logback.core.FileAppender;
import org.slf4j.LoggerFactory;

public class ParentService {

    protected static final Logger logger;

    static {
        LoggerContext context =
                (LoggerContext) LoggerFactory.getILoggerFactory();

        // Encoder
        PatternLayoutEncoder encoder = new PatternLayoutEncoder();
        encoder.setContext(context);
        encoder.setPattern("%d %-5level %logger - %msg%n");
        encoder.start();

        // Console Appender
        ConsoleAppender consoleAppender = new ConsoleAppender();
        consoleAppender.setContext(context);
        consoleAppender.setEncoder(encoder);
        consoleAppender.start();

        // File Appender
        FileAppender fileAppender = new FileAppender();
        fileAppender.setContext(context);
        fileAppender.setFile("logs/app.log");
        fileAppender.setEncoder(encoder);
        fileAppender.start();

        // Parent Logger
        logger = context.getLogger("com.app");
        logger.setLevel(Level.INFO);
        logger.addAppender(consoleAppender);
        logger.addAppender(fileAppender);
        logger.setAdditive(false); // IMPORTANT
    }

    public void parentMethod() {
        logger.info("ParentService log");
    }
}

package chiyt;

import java.util.HashMap;
import java.util.Map;

public class LogManager {
    private static final Map<String, Logger> REGISTRY = new HashMap<>();

    public static void declareLoggers(Logger... loggers) {
        for (Logger logger : loggers) {
            REGISTRY.put(logger.getName(), logger);
        }
    }

    public static Logger getLogger(String name) {
        Logger logger = REGISTRY.get(name);
        if (logger == null) {
            throw new IllegalArgumentException("Logger not found: " + name);
        }
        return logger;
    }
}



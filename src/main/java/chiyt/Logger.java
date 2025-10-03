package chiyt;

public class Logger {
    private final String name;
    private final Level levelThreshold;
    private final Logger parent;
    private final Exporter exporter;
    private final Layout layout;

    public Logger(String name, Level levelThreshold, Logger parent, Exporter exporter, Layout layout) {
        this.name = name;
        this.levelThreshold = levelThreshold;
        this.parent = parent;
        this.exporter = exporter;
        this.layout = layout;
    }

    public String getName() {
        return name;
    }

    public void trace(String message) { log(Level.TRACE, message); }
    public void info(String message) { log(Level.INFO, message); }
    public void debug(String message) { log(Level.DEBUG, message); }
    public void warn(String message) { log(Level.WARN, message); }
    public void error(String message) { log(Level.ERROR, message); }

    public void log(Level level, String message) {
        Level effectiveLevel = getEffectiveLevel();
        if (!level.isAtLeast(effectiveLevel)) {
            return;
        }
        Layout effectiveLayout = getEffectiveLayout();
        Exporter effectiveExporter = getEffectiveExporter();
        String formatted = effectiveLayout.format(System.currentTimeMillis(), level, getEffectiveName(), message);
        effectiveExporter.export(formatted);
    }

    private String getEffectiveName() {
        return name != null ? name : (parent != null ? parent.getEffectiveName() : "Root");
    }

    public Level getEffectiveLevel() {
        if (levelThreshold != null) return levelThreshold;
        if (parent != null) return parent.getEffectiveLevel();
        return Level.INFO; // default if root not set properly
    }

    public Exporter getEffectiveExporter() {
        if (exporter != null) return exporter;
        if (parent != null) return parent.getEffectiveExporter();
        return new ConsoleExporter();
    }

    public Layout getEffectiveLayout() {
        if (layout != null) return layout;
        if (parent != null) return parent.getEffectiveLayout();
        return new StandardLayout();
    }
}

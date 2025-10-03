package chiyt;

public enum Level {
    TRACE,
    INFO,
    DEBUG,
    WARN,
    ERROR;

    public boolean isAtLeast(Level threshold) {
        return this.ordinal() >= threshold.ordinal();
    }
}



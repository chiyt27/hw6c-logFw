package chiyt;

public interface Layout {
    String format(long timestampMillis, Level level, String loggerName, String message);
}

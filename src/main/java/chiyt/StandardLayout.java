package chiyt;

import java.text.SimpleDateFormat;
import java.util.Date;

public class StandardLayout implements Layout {
    private static final ThreadLocal<SimpleDateFormat> FORMATTER = ThreadLocal.withInitial(
            () -> new SimpleDateFormat("yyyy-MM-dd HH:mm:ss.SSS")
    );

    @Override
    public String format(long timestampMillis, Level level, String loggerName, String message) {
        String ts = FORMATTER.get().format(new Date(timestampMillis));
        return ts + " |-" + level.name() + " " + loggerName + " - " + message;
    }
}



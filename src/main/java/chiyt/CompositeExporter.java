package chiyt;

import java.util.Arrays;
import java.util.List;

public class CompositeExporter implements Exporter {
    private final List<Exporter> children;

    public CompositeExporter(Exporter... children) {
        this.children = Arrays.asList(children);
    }

    @Override
    public void export(String formattedMessage) {
        for (Exporter child : children) {
            child.export(formattedMessage);
        }
    }
}


